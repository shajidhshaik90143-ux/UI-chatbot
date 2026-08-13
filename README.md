# UIChatbot

A simple Android Chatbot application with a Python Flask backend.

## Structure

- `app/`: Android application source code.
- `python_server/`: Flask backend server for the chatbot logic.

## Setup

1. **Backend**:
   - Navigate to `python_server/`.
   - Install dependencies: `pip install -r requirements.txt`.
   - Run the server: `python app.py`.

2. **Android**:
   - Open the project in Android Studio.
   - Sync Gradle.
   - Run the app on an emulator or device.
   - Note: If using a real device, update `Constants.BASE_URL` to your machine's IP address.
