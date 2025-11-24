# Kotlin SDK Foundation

## Overview
This repository contains a foundational SDK template for Android mobile applications. The SDK is designed to be integrated into mobile applications with all necessary dependencies and configurations pre-configured.

## Description
A code template SDK with all the dependencies taken care of, ready for mobile app development.

## Acceptance Criteria

### SDK Foundation Requirements
- ✅ Fully configured development environment (Android Studio & all dependencies)
- ✅ The foundation of the SDK includes:
  - Create a base project
  - Network connectivity available (able to do GET & POST) - API Calls
  - SDK initialization method that apps can call `init()`

### Integration Example
Example of integrating the SDK into another application:
- Apps can load the base SDK
- Apps can call the initialization method `init()`

## Features
- 📦 Base project structure for Kotlin SDK
- 🌐 Network connectivity support (GET & POST API calls)
- 🚀 SDK initialization method (`init()`)
- 🔧 Pre-configured Android Studio environment
- 📱 Ready-to-integrate architecture for mobile applications

## Prerequisites
- Android Studio (latest version recommended)
- Kotlin configured
- Gradle build system
- JDK 8 or higher

## Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/anisqwertyu/Kotlin-Foundation.git
cd Kotlin-Foundation
```

### 2. Open in Android Studio
- Open Android Studio
- Select "Open an Existing Project"
- Navigate to the cloned repository folder
- Wait for Gradle sync to complete

### 3. Build the Project
```bash
./gradlew build
```

### 4. Integrating the SDK
To integrate this SDK into your mobile application:

```kotlin
// Initialize the SDK in your Application class or MainActivity
SDK.init(context)
```

## Project Structure
```
BASFsdk/
├── app/                    # Main application module
├── gradle/                 # Gradle wrapper files
├── settings.gradle.kts     # Project settings
└── build.gradle.kts        # Build configuration
```

## API Connectivity
The SDK includes built-in support for:
- GET requests
- POST requests
- Network connectivity checks


---
*Last Updated: November 2024*
