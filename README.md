# 📱 Multi-Activity Android Application

A simple multi-activity Android application built using Kotlin/Java and Android Studio.  
This project includes three core modules:

- ➕ Calculator
- 🔢 Even / Odd Number Identifier
- 🔢 Factorial Calculator

It helps demonstrate **multi-activity navigation, user input handling, and basic logic implementation in Android.**

---

# ✨ Features

## 🧮 Calculator Activity
- Addition
- Subtraction
- Multiplication
- Division
- Clean and simple UI

## 🔢 Even / Odd Activity
- Takes user input number
- Checks whether number is Even or Odd
- Instant result display

## 🔁 Factorial Activity
- Accepts a number input
- Calculates factorial of the number
- Displays result instantly

---

# 🛠️ Technologies Used

- Kotlin / Java
- Android Studio
- XML for UI Design
- Intents (for Activity Navigation)
- Android SDK

---

# 📂 Project Structure

```bash
MultiActivityApp/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/multiactivityapp/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── CalculatorActivity.kt
│   │   │   │   ├── EvenOddActivity.kt
│   │   │   │   ├── FactorialActivity.kt
│   │   │   │   └── Utils.kt (optional)
│   │   │   │
│   │   │   ├── res/layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── activity_calculator.xml
│   │   │   │   ├── activity_even_odd.xml
│   │   │   │   └── activity_factorial.xml
│   │   │   │
│   │   │   └── AndroidManifest.xml
│
├── build.gradle
└── README.md
