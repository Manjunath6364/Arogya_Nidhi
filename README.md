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



