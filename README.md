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

### Clone the Repository

#### Option A: Using Command Line
```bash
# Navigate to your desired directory
cd C:\Users\YourUsername\Documents

# Clone the repository
git clone https://github.com/anisqwertyu/Kotlin-Foundation.git

# Navigate into the project
cd Kotlin-Foundation
```

#### Option B: Using Android Studio
1. Open Android Studio
2. Click **"Get from VCS"** on the welcome screen
   - Or go to: **File → New → Project from Version Control**
3. Enter the repository URL:
   ```
   https://github.com/anisqwertyu/Kotlin-Foundation.git
   ```
4. Choose where to save it and click **Clone**
5. Wait for Gradle sync to complete

#### Option C: Using VS Code
1. Open VS Code
2. Press `Ctrl+Shift+P` (Command Palette)
3. Type: `Git: Clone`
4. Paste the URL:
   ```
   https://github.com/anisqwertyu/Kotlin-Foundation.git
   ```
5. Select the folder where you want to save it

## Build the Project
```bash
./gradlew build
```

## Integrating the SDK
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
