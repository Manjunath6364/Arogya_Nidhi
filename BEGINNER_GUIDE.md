# Beginner Guide - Arogya Nidhi Android App

## 1. Install Required Software

Install Android Studio:

https://developer.android.com/studio

During installation, keep these options selected:

- Android SDK
- Android SDK Platform
- Android Virtual Device

## 2. Open the Project

1. Open Android Studio.
2. Click `Open`.
3. Select the `ArogyaNidhi` folder.
4. Wait for Gradle Sync to complete.

If Android Studio asks to download SDK/build tools, click `Download` or `Install`.

## 3. Run the App

Option A: Emulator

1. Click `Device Manager`.
2. Create a phone emulator.
3. Click the green Run button.

Option B: Real Phone

1. Enable Developer Options on your phone.
2. Enable USB Debugging.
3. Connect phone with USB.
4. Click Run in Android Studio.

## 4. What To Show in Demo

1. Open the app.
2. Enter income as below Rs. 1,00,000.
3. Select BPL as Yes.
4. Select labour card or senior citizen based on your test case.
5. Enter district as Bengaluru or Mysuru.
6. Show the eligible schemes.
7. Open hospital search and search by district.

## 5. Push to GitHub

Create a new empty GitHub repository named `ArogyaNidhi`.

Then open Terminal inside the `ArogyaNidhi` folder and run:

```bash
git init
git add .
git commit -m "Initial Arogya Nidhi Android app"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/ArogyaNidhi.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

## 6. Important Files

- Main code: `app/src/main/java/com/example/arogyanidhi/MainActivity.kt`
- Scheme data: `app/src/main/assets/schemes.json`
- Hospital data: `app/src/main/assets/hospitals.json`
- Report content: `REPORT_NOTES.md`
