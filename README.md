# Study Notes Upload & Sharing App

A complete Android Studio project for a college-level study notes sharing platform.

## Architecture & Technologies
- Language: Java
- Minimum SDK: 24 (Target SDK: 34)
- IDE: Android Studio
- Database: Firebase Firestore
- Authentication: Firebase Authentication (Email/Password)
- Storage: Firebase Storage (for PDF files)
- UI: Material Components, RecyclerView, CardView

## Project Structure
- `app/src/main/java/com/example/studynotesapp`: Contains all Java source code (Activities, Models, Adapters).
- `app/src/main/res`: Contains all layouts, colors, themes, and menus for the app.
- `app/build.gradle`: Module-level Gradle file with Firebase dependencies.
- `build.gradle`, `settings.gradle`: Project-level build configurations.

## How to Open in Android Studio
1. Open Android Studio.
2. Select **File > Open** or click **Open** on the welcome screen.
3. Browse to the folder containing this project (`myProject` folder) and click OK.
4. Android Studio will automatically download the necessary Gradle wrapper and sync the project dependencies.

## Firebase Setup Instructions (Mandatory)
Before you run the project, you must connect it to a Firebase project:

1. **Create a Firebase Project:**
   - Go to the [Firebase Console](https://console.firebase.google.com/).
   - Click "Add project" and name it "StudyNotesApp".

2. **Add Android App to Firebase:**
   - Click the Android icon to add an app.
   - Enter the package name: `com.example.studynotesapp`
   - Register the app and download the `google-services.json` file.

3. **Add google-services.json:**
   - Place the downloaded `google-services.json` file inside the `app/` folder of this project (`c:\Users\jethv\AndroidStudioProjects\myProject\app\`).

4. **Enable Firebase Authentication:**
   - In the Firebase Console, go to **Build > Authentication**.
   - Click **Get Started**, go to the **Sign-in method** tab.
   - Enable the **Email/Password** provider and save.

5. **Enable Firebase Firestore:**
   - Go to **Build > Firestore Database** and click **Create database**.
   - Start in **Test Mode** (or update security rules to allow read/write).
   - Click Enable.

6. **Enable Firebase Storage:**
   - Go to **Build > Storage** and click **Get Started**.
   - Start in **Test Mode** (or configure rules to allow reads and writes).
   - Click Enable.

## How to Run & Test
1. Connect an Android device via USB or start an Android Emulator from the AVD Manager.
2. Click the **Run 'app'** button (green play button) in Android Studio toolbar.
3. **Register/Login:**
   - Open the app, click "Register Here" if you don't have an account.
   - Create a new account with a dummy email (e.g., student1@university.edu).
4. **Upload Notes:**
   - On the Home screen, click the "Upload New Notes" button.
   - Enter Subject and Title.
   - Click "Choose PDF" and select any sample PDF file on your device/emulator.
   - Click Upload. Wait for the success message.
5. **View Notes:**
   - Return to the Home screen (list auto-refreshes).
   - You should see the note you uploaded. Click "View".
   - It will start an intent to open the PDF in the device's native browser or PDF viewer.
6. **Profile Menu:**
   - Click the top-right menu icon (Profile) to see your user details.
   - Click Logout to securely sign out.

This completes the basic setup for the academic mini-project!
