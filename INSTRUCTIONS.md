# Android Quiz App Setup Instructions

## 1. Google Sheets Backend Setup
1. Create a new Google Sheet.
2. Create 4 tabs named exactly: `users`, `admin`, `questions`, `attempts`.
3. **Setup Columns**:
   - **users**: `id`, `name`, `email`, `phone`, `password`, `status`
   - **admin**: `admin_id`, `email`, `password` (Manually add an admin row, e.g., `1`, `admin@test.com`, `admin123`)
   - **questions**: `q_id`, `question`, `opt1`, `opt2`, `opt3`, `opt4`, `correct_option`, `active`
   - **attempts**: `attempt_id`, `user_id`, `q_id`, `selected_option`, `correct`, `timestamp`

## 2. Google Apps Script Deployment
1. Open the Google Sheet.
2. Go to **Extensions > Apps Script**.
3. Delete any code in `Code.gs` and paste the content of the provided `Code.gs` file.
4. Click **Deploy > New deployment**.
5. Select type: **Web app**.
6. Description: "Quiz App API".
7. Execute as: **Me**.
8. Who has access: **Anyone** (Important for the app to access it without OAuth complexity).
9. Click **Deploy**.
10. Copy the **Web App URL**.

## 3. Android App Configuration
1. Open the project in **Android Studio**.
2. Open `app/src/main/java/com/example/quizapp/Constants.kt`.
3. Replace the `BASE_URL` value with your **Web App URL**.
   - Ensure it ends with `/exec` if that's how the script URL is formatted (usually it is `.../exec`).

## 4. Build and Run
1. Build the project in Android Studio.
2. Run on an emulator or physical device.
3. **Login**:
   - Use the Admin credentials you added to the Sheet to log in as Admin.
   - Register a new user in the app to log in as a User.

## Folder Structure
- `d:/Android_Pkg/Code.gs`: Backend script.
- `d:/Android_Pkg/app/src/main/java/com/example/quizapp/`: Kotlin source code.
- `d:/Android_Pkg/app/src/main/res/layout/`: XML Layouts.
