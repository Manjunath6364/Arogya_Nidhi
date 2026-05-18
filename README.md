# Arogya Nidhi - Android App Development using GenAI

Arogya Nidhi is a simple Android mobile app that helps rural families check eligibility for government health schemes. The user answers five questions, and the app shows eligible schemes, required documents, and empaneled hospitals searchable by district.

## Features

- Eligibility quiz with 5 simple questions
- Kotlin decision-tree logic based on income, BPL status, labour card, and senior citizen status
- Scheme result screen with benefit and document checklist
- Local JSON storage for schemes and hospitals
- Hospital search by district
- Simple, empathetic UI for first-time users

## Tools Used

- Android Studio
- Kotlin
- Android SDK
- JSON assets for local data storage

## How To Run

1. Install Android Studio from https://developer.android.com/studio
2. Open Android Studio.
3. Click `Open`.
4. Select this folder: `ArogyaNidhi`.
5. Wait for Gradle sync to finish.
6. Click `Run`.
7. Select an emulator or connect an Android phone with USB debugging enabled.

## Project Flow

1. User opens Arogya Nidhi.
2. User answers income, BPL, labour card, senior citizen, and district questions.
3. App applies decision-tree rules.
4. App displays eligible health schemes and required documents.
5. User searches empaneled hospitals by district.

## Decision Rules

- BPL or income below Rs. 1,00,000: eligible for Ayushman Bharat PM-JAY
- BPL or income below Rs. 2,50,000: eligible for State Health Assurance Scheme
- Labour card holder: eligible for Labour Welfare Medical Support
- Senior citizen with income below Rs. 2,50,000: eligible for Senior Citizen Health Support

## GitHub Push Commands

Run these commands inside the `ArogyaNidhi` folder:

```bash
git init
git add .
git commit -m "Initial Arogya Nidhi Android app"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/ArogyaNidhi.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.
