# 🏆 CAN 2025 - Match Manager (Morocco Edition)

An Android application developed in **Java** to manage football matches for the **Africa Cup of Nations (CAF) Morocco 2025**. This app allows users to create, view, update, and delete match schedules using a local SQLite database.
<img width="181" height="416" alt="Screenshot 2026-01-07 170925" src="https://github.com/user-attachments/assets/f4c10292-7ee6-4dcc-b0c1-34f6f4e4ccca" />

## 📱 Features

- **Full CRUD Operations**: Create, Read, Update, and Delete matches.
- **Smart Data Entry (UX/UI)**:
    - **Spinners**: Used for Team and Stadium selection to prevent typos and ensure data integrity.
    - **DatePickerDialog**: A graphical calendar for selecting match dates, ensuring consistent formatting.
- **Persistent Storage**: Uses **SQLite** to store data locally on the device.
- **Modern UI**: Features a `CardView` based layout, custom CAF-themed headers, and a responsive action bar (Hidden for full-screen experience).

## 🛠️ Tech Stack

- **Language**: Java
- **UI Layout**: XML (LinearLayout, CardView, ListView)
- **Database**: SQLite (via `SQLiteOpenHelper`)
- **IDE**: Android Studio

## 🏗️ Project Structure

- `MainActivity.java`: Handles the UI logic, event listeners (Buttons, List clicks), and UI updates.
- `DatabaseHelper.java`: Manages SQL database creation, table structure, and CRUD queries.
- `Match.java`: The model class representing a Match object.
- `activity_main.xml`: The layout definition including the CAF header, input form, and match list.

## 🚀 How to Run

1. Clone this repository.
2. Open the project in **Android Studio**.
3. Sync the project with Gradle files.
4. Run the app on an **Emulator** (API 24 or higher recommended) or a physical Android device.

## 📸 Interface Preview
*(You can add your screenshot here later)*
- Header: CAF Africa Cup of Nations Morocco 25.
- Form: Team Selection, Date Picker, Stadium Selection.
- Actions: Add (Red), Update (Green), Delete (Black).

## 👨‍💻 Author
**Imane** 
