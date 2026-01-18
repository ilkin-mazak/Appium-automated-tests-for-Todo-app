# Appium Automated Tests for Todo Android App

This repository contains an Appium + Java + JUnit 5 automated test suite for the **Todo** Android application (task management app).  
It covers **task creation** and **task management** features (edit, complete, filter, clear completed, and validation).

## Tech Stack
- Java 17
- Maven
- JUnit 5
- Appium (UiAutomator2)
- Android Emulator (AVD)

## Project Structure
- `src/test/java/core`
  - `DriverFactory` – Appium driver setup (AndroidDriver + capabilities)
  - `BaseTest` – JUnit lifecycle (driver setup/teardown per test)
- `src/test/java/pages`
  - Page Object Model classes (`TasksPage`, `AddEditTaskPage`, `TaskDetailsPage`)
- `src/test/java/tests`
  - JUnit test classes (7 classes / 8 total test cases)

## Test Scenarios Covered
- Create task → task appears in list
- Edit task → updated title appears (old title not visible)
- Complete task → appears in Completed filter and not in Active filter
- Filter tasks (All / Active / Completed) with mixed state tasks
- Clear completed → completed tasks removed from list
- Validation:
  - Save prevented when title is missing
  - Save prevented when description is missing
- Smoke navigation: open Add Task screen and go back to Tasks screen

## Prerequisites
1. **Java 17** installed and available in PATH
2. **Maven** installed (`mvn -v` works)
3. **Android SDK** installed (Android Studio recommended)
4. **Android Emulator** (AVD) created and running
5. **Appium Server** installed and running

Recommended versions:
- Appium 2.x
- UiAutomator2 driver installed for Appium 2.x

## How to Run Tests

### 1) Start an Android Emulator
Start your emulator from Android Studio (Device Manager) or via command line.

Ensure the device is visible:
```bash
adb devices
```

## 2) Start Appium Server

Start the Appium server on the default host and port.
```bash
appium
```

This project expects the Appium server to be running at:
http://127.0.0.1:4723/

## 3) Run the Test Suite

Run the test suite from the project root directory where the pom.xml file is located.
```bash
mvn test
```

## Configuration Notes

The driver capabilities are defined in the core/DriverFactory.java class, including:
- automationName: UiAutomator2
- deviceName / udid: emulator-5554
- appPackage / appActivity: Todo app launch configuration

If your emulator or device ID differs, update the following capabilities:
- appium:deviceName
- appium:udid

## Troubleshooting

### Appium session starts but app won’t launch
- Verify that the appPackage and appActivity values are correct for the installed app.
- Ensure the app is installed on the emulator or device.

### Element not found or flaky behavior
- Ensure the emulator is running and the app is in the expected state.
- UI animations or emulator slowness can cause timing-related issues.

### Tests are slow on negative assertions
- Some checks intentionally wait briefly for elements to be not visible.
- Internal wait durations can be tuned if necessary.

## Bonus Items (Not Implemented)

The assignment mentions optional bonus tasks such as:
- Cucumber-based test cases
- CI pipeline running tests on an emulator

This repository focuses on the core requirements and a clean Page Object Model test suite.
