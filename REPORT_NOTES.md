# Report Notes for Arogya Nidhi

Use these points in your internship report, following the style of the reference report.

## Project Title

Android App Development using GenAI - Arogya Nidhi Healthcare Scheme Eligibility Checker

## Problem Statement

Many rural families are unaware of government healthcare schemes for which they are eligible. Due to lack of information, they often pay out of pocket for surgeries and hospitalization even when free or subsidized treatment may be available. Arogya Nidhi solves this by acting as a digital health scheme counselor.

## Objective

The objective of this project is to build an Android application that checks eligibility for healthcare schemes, displays required documents, and helps users find empaneled hospitals.

## Tools and Technologies

- Android Studio
- Kotlin
- Android SDK
- JSON local storage
- Git and GitHub
- GenAI support for planning, code assistance, and documentation

## Modules

- Eligibility Quiz Module
- Scheme Result Module
- Document Checklist Module
- Hospital Search Module
- Local JSON Data Module

## Implementation

The app collects basic family details such as annual income, BPL status, labour card availability, senior citizen availability, and district. Kotlin decision-tree logic is used to find matching schemes. Scheme details and hospital data are stored locally as JSON files inside the Android assets folder.

## Outcome

The application successfully displays different results based on user input. It helps families understand which schemes they may apply for, what documents they should keep ready, and which nearby hospitals support these schemes.

## Future Enhancements

- Add real government scheme API integration
- Add Kannada and Hindi language support
- Add GPS-based nearby hospital detection
- Add chatbot guidance using Gemini API
- Add Room database for offline data management
