# SachVault

SachVault is a native Android personal finance application for recording income and expenses, organizing accounts and categories, setting budgets, and reviewing spending trends.

## Features

- Track income, expenses, and transfers
- Organize transactions into customizable categories
- Manage multiple accounts
- Create and monitor budgets
- View dashboard summaries and monthly trends
- Analyze income and expenses with chart-based reports
- Store financial data locally with Room

## Tech Stack

- Java and Kotlin
- Android SDK
- AndroidX ViewBinding and DataBinding
- Room, LiveData, ViewModel, and Coroutines
- Android Navigation Component
- MPAndroidChart
- Gradle Kotlin DSL
- Material Design components

## Requirements

- Android Studio with Android SDK
- JDK 11 or newer
- Android device or emulator running Android 7.0 (API 24) or newer

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/Sanjeev2498/SACH-.git
   cd SACH-
   ```

2. Open the project in Android Studio.

3. Ensure the Android SDK path is configured locally in `local.properties`.

4. Sync the Gradle project.

5. Run the `app` configuration on an emulator or Android device.

## Build from the Command Line

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

On macOS or Linux:

```bash
./gradlew assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Run Tests

```bash
./gradlew test
```

On Windows, use `.\gradlew.bat test`.

## Project Structure

```text
app/src/main/java/com/example/sachvault/
├── database/       Room entities and data access objects
├── repository/     Application data repositories
├── ui/             Activities, fragments, and view models
├── adapter/        RecyclerView adapters
└── utils/          Shared date, currency, and constant helpers

app/src/main/res/
├── layout/         Activity and fragment layouts
├── drawable/       Icons and UI backgrounds
├── menu/           Navigation menus
└── values/         Strings, colors, dimensions, and themes
```

## Data Storage

SachVault stores account, budget, category, and transaction data locally in an SQLite database managed by Room. Data is therefore kept on the device and no external account or cloud API is required.
