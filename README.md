# BMI Calculator

### Description

This is a simple Android application developed using Kotlin and Jetpack Compose. The application calculates the user's Body Mass Index (BMI) based on their height and weight.

The BMI is calculated automatically when the user enters or updates their height and weight.


### Features

- Enter height in centimeters.
- Enter weight in kilograms.
- Automatically calculate BMI when input values change.
- Display the calculated BMI.
- Use ViewModel to manage application state and calculation logic.


### BMI Formula

BMI is calculated using the following formula:

**BMI = weight (kg) / height (m)²**

Height is converted from centimeters to meters before calculating the result.


### Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Android ViewModel


### Project Structure

- `MainActivity.kt` – Main entry point of the application.
- `BmiViewModel.kt` – Handles application state and BMI calculations.
- `Bmi.kt` – Contains the user interface built with Jetpack Compose.


### How to Run

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Run the application on an Android emulator or a physical Android device.


###Purpose

This application was created as an exercise to practice Android development with Kotlin and Jetpack Compose, particularly using ViewModel to separate UI components from application logic.
