# How to Build APK using GitHub Actions

I have set up the project to automatically build the APK when you upload it to GitHub.

## Steps to Build

1.  **Create a GitHub Repository**:
    - Go to [github.com/new](https://github.com/new).
    - Name it `QuizApp`.
    - Do **NOT** initialize with README, .gitignore, or License (we already have them).
    - Click **Create repository**.

2.  **Push Code to GitHub**:
    - Open a terminal in this folder (`d:\Android_Pkg`).
    - Run the following commands (replace `YOUR_USERNAME` with your actual GitHub username):
      ```bash
      git init
      git add .
      git commit -m "Initial commit"
      git branch -M main
      git remote add origin https://github.com/alaminsociety20-droid/QuizApp.git
      git push -u origin main
      ```

3.  **Download the APK**:
    - Go to your repository page on GitHub.
    - Click on the **Actions** tab at the top.
    - You will see a workflow named "Android Build" running (yellow circle) or completed (green checkmark).
    - Click on the workflow run (e.g., "Initial commit").
    - Scroll down to the **Artifacts** section.
    - Click on **app-debug** to download the zip file.
    - Extract the zip to get your `.apk` file!

## Note
- The APK generated is a "Debug" APK. It is safe to install on your phone, but you might get a warning that it's from an unknown source.
