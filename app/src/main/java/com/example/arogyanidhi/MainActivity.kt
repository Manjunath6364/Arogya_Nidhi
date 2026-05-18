package com.example.arogyanidhi

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import org.json.JSONArray

data class FamilyProfile(
    val income: Int,
    val isBpl: Boolean,
    val hasLabourCard: Boolean,
    val hasSeniorCitizen: Boolean,
    val district: String
)

data class Scheme(
    val id: String,
    val name: String,
    val shortDescription: String,
    val documents: List<String>,
    val benefit: String
)

data class Hospital(
    val name: String,
    val district: String,
    val schemes: List<String>,
    val phone: String
)

class MainActivity : Activity() {
    private lateinit var root: LinearLayout
    private lateinit var schemes: List<Scheme>
    private lateinit var hospitals: List<Hospital>

    private var step = 0
    private var income = 120000
    private var isBpl = false
    private var hasLabourCard = false
    private var hasSeniorCitizen = false
    private var district = "Bengaluru"
    private var eligibleSchemes: List<Scheme> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        schemes = loadSchemes()
        hospitals = loadHospitals()
        showQuizStep()
    }

    private fun showQuizStep() {
        root = baseScreen()
        addHeader("Arogya Nidhi", "Health scheme eligibility checker")
        addProgress()

        when (step) {
            0 -> addIncomeStep()
            1 -> addBplStep()
            2 -> addLabourStep()
            3 -> addSeniorStep()
            4 -> addDistrictStep()
        }
    }

    private fun addIncomeStep() {
        addQuestion("What is your family's yearly income?")
        val options = listOf(
            "Below Rs. 1,00,000" to 80000,
            "Rs. 1,00,000 - Rs. 2,50,000" to 180000,
            "Above Rs. 2,50,000" to 300000
        )
        addRadioOptions(options.map { it.first }) { index -> income = options[index].second }
        addNextButton()
    }

    private fun addBplStep() {
        addQuestion("Does your family have a BPL card?")
        addYesNo { isBpl = it }
        addBackNextButtons()
    }

    private fun addLabourStep() {
        addQuestion("Does anyone in your family have a labour card?")
        addYesNo { hasLabourCard = it }
        addBackNextButtons()
    }

    private fun addSeniorStep() {
        addQuestion("Is there a senior citizen in your family?")
        addYesNo { hasSeniorCitizen = it }
        addBackNextButtons()
    }

    private fun addDistrictStep() {
        addQuestion("Select your district")
        val districtInput = EditText(this)
        districtInput.hint = "Example: Bengaluru, Mysuru, Tumakuru"
        districtInput.setText(district)
        root.addView(districtInput, matchWrap())
        addSpacer(18)
        val row = horizontalRow()
        row.addView(button("Back") { step--; showQuizStep() }, weightParams())
        row.addView(button("Show Result") {
            district = districtInput.text.toString().ifBlank { "Bengaluru" }
            val profile = FamilyProfile(income, isBpl, hasLabourCard, hasSeniorCitizen, district)
            eligibleSchemes = findEligibleSchemes(profile)
            showResults(profile)
        }, weightParams())
        root.addView(row)
    }

    private fun showResults(profile: FamilyProfile) {
        root = baseScreen()
        addHeader("Your Eligible Schemes", "Based on your family details")

        if (eligibleSchemes.isEmpty()) {
            addCard("No exact scheme found", "Please visit your nearest government hospital help desk for manual verification.")
        } else {
            eligibleSchemes.forEach { scheme ->
                addCard(
                    scheme.name,
                    "${scheme.shortDescription}\n\nBenefit: ${scheme.benefit}\n\nDocuments:\n${scheme.documents.joinToString("\n") { "• $it" }}"
                )
            }
        }

        addSpacer(14)
        root.addView(button("Find Empaneled Hospitals") { showHospitals(profile.district) }, matchWrap())
        root.addView(button("Start Again") {
            step = 0
            showQuizStep()
        }, matchWrap())
    }

    private fun showHospitals(searchDistrict: String) {
        root = baseScreen()
        addHeader("Hospital List", "Search by district")

        val input = EditText(this)
        input.hint = "District name"
        input.setText(searchDistrict)
        root.addView(input, matchWrap())

        val resultBox = LinearLayout(this)
        resultBox.orientation = LinearLayout.VERTICAL
        root.addView(resultBox, matchWrap())

        fun render() {
            resultBox.removeAllViews()
            val query = input.text.toString().trim()
            val filtered = hospitals.filter { it.district.contains(query, ignoreCase = true) }
            if (filtered.isEmpty()) {
                resultBox.addView(text("No hospitals found for this district.", 15, "#555555"))
            } else {
                filtered.forEach {
                    resultBox.addView(cardView(it.name, "${it.district}\nSchemes: ${it.schemes.joinToString(", ")}\nPhone: ${it.phone}"))
                }
            }
        }

        root.addView(button("Search") { render() }, matchWrap())
        root.addView(button("Back to Result") { showResults(FamilyProfile(income, isBpl, hasLabourCard, hasSeniorCitizen, district)) }, matchWrap())
        render()
    }

    private fun findEligibleSchemes(profile: FamilyProfile): List<Scheme> {
        val ids = mutableSetOf<String>()
        if (profile.isBpl || profile.income <= 100000) ids.add("ab-pmjay")
        if (profile.isBpl || profile.income <= 250000) ids.add("state-bpl")
        if (profile.hasLabourCard) ids.add("labour-card")
        if (profile.hasSeniorCitizen && profile.income <= 250000) ids.add("senior-care")
        return schemes.filter { it.id in ids }
    }

    private fun loadSchemes(): List<Scheme> {
        val json = assets.open("schemes.json").bufferedReader().use { it.readText() }
        val array = JSONArray(json)
        return (0 until array.length()).map { index ->
            val item = array.getJSONObject(index)
            Scheme(
                item.getString("id"),
                item.getString("name"),
                item.getString("shortDescription"),
                item.getJSONArray("documents").toList(),
                item.getString("benefit")
            )
        }
    }

    private fun loadHospitals(): List<Hospital> {
        val json = assets.open("hospitals.json").bufferedReader().use { it.readText() }
        val array = JSONArray(json)
        return (0 until array.length()).map { index ->
            val item = array.getJSONObject(index)
            Hospital(
                item.getString("name"),
                item.getString("district"),
                item.getJSONArray("schemes").toList(),
                item.getString("phone")
            )
        }
    }

    private fun JSONArray.toList(): List<String> = (0 until length()).map { getString(it) }

    private fun baseScreen(): LinearLayout {
        val scroll = ScrollView(this)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(28, 34, 28, 34)
        layout.setBackgroundColor(Color.parseColor("#F7FBFA"))
        scroll.addView(layout)
        setContentView(scroll)
        return layout
    }

    private fun addHeader(title: String, subtitle: String) {
        root.addView(text(title, 28, "#004D55", true))
        root.addView(text(subtitle, 16, "#456467"))
        addSpacer(18)
    }

    private fun addProgress() {
        root.addView(text("Step ${step + 1} of 5", 14, "#006D77", true))
        addSpacer(12)
    }

    private fun addQuestion(question: String) {
        root.addView(text(question, 21, "#1F2D2E", true))
        addSpacer(12)
    }

    private fun addRadioOptions(labels: List<String>, onSelected: (Int) -> Unit) {
        val group = RadioGroup(this)
        labels.forEachIndexed { index, label ->
            val option = RadioButton(this)
            option.text = label
            option.textSize = 17f
            option.setPadding(0, 8, 0, 8)
            group.addView(option)
            if (index == 0) option.isChecked = true
        }
        group.setOnCheckedChangeListener { _, checkedId ->
            onSelected(group.indexOfChild(group.findViewById(checkedId)))
        }
        onSelected(0)
        root.addView(group, matchWrap())
    }

    private fun addYesNo(onSelected: (Boolean) -> Unit) {
        val options = listOf("Yes", "No")
        addRadioOptions(options) { index -> onSelected(index == 0) }
    }

    private fun addNextButton() {
        addSpacer(20)
        root.addView(button("Next") {
            step++
            showQuizStep()
        }, matchWrap())
    }

    private fun addBackNextButtons() {
        addSpacer(20)
        val row = horizontalRow()
        row.addView(button("Back") { step--; showQuizStep() }, weightParams())
        row.addView(button("Next") { step++; showQuizStep() }, weightParams())
        root.addView(row)
    }

    private fun addCard(title: String, body: String) {
        root.addView(cardView(title, body))
    }

    private fun cardView(title: String, body: String): LinearLayout {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(22, 20, 22, 20)
        card.setBackgroundColor(Color.WHITE)
        val params = matchWrap()
        params.setMargins(0, 10, 0, 10)
        card.layoutParams = params
        card.addView(text(title, 18, "#004D55", true))
        card.addView(text(body, 15, "#344547"))
        return card
    }

    private fun button(label: String, action: () -> Unit): Button {
        val btn = Button(this)
        btn.text = label
        btn.setTextColor(Color.WHITE)
        btn.setBackgroundColor(Color.parseColor("#006D77"))
        btn.setOnClickListener { action() }
        return btn
    }

    private fun text(value: String, size: Int, color: String, bold: Boolean = false): TextView {
        val tv = TextView(this)
        tv.text = value
        tv.textSize = size.toFloat()
        tv.setTextColor(Color.parseColor(color))
        tv.setPadding(0, 5, 0, 5)
        if (bold) tv.setTypeface(null, android.graphics.Typeface.BOLD)
        return tv
    }

    private fun horizontalRow(): LinearLayout {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.gravity = Gravity.CENTER
        return row
    }

    private fun addSpacer(height: Int) {
        val spacer = View(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, height))
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun weightParams(): LinearLayout.LayoutParams {
        val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        params.setMargins(4, 0, 4, 0)
        return params
    }
}
