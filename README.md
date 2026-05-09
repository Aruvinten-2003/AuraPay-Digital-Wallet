# AuraPay AI

AuraPay AI is a prototype Android digital payment app built with Kotlin and Jetpack Compose.

This project is a UI and product-flow prototype. It does not process real payments, store real card details, perform real KYC, or call a production AI service.

## Features

- Wallet home screen with mock balance
- Send-money simulation
- Recipient selection
- QR receive and scan simulation
- AI money assistant mock chat
- Fraud and payment risk labels
- Transaction history with search
- Custom adaptive launcher icon

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Gradle Kotlin DSL
- Android min SDK 26
- Android target SDK 36

## Project Structure

```text
app/src/main/java/com/example/aurapayai/
  MainActivity.kt
  data/
    model/
    repository/
  viewmodel/
  ui/
    components/
    screens/
    theme/
```

## Build Requirement

Use JDK 21 for Gradle.

This machine has JDK 21 installed at:

```text
C:\Program Files\Eclipse Adoptium\jdk-21.0.7.6-hotspot
```

If Android Studio sync fails, set:

```text
File > Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK
```

Choose the JDK 21 path above.

## Build Commands

From the project root:

```powershell
.\gradlew.bat :app:compileDebugKotlin
.\gradlew.bat :app:assembleDebug
```

## Important Prototype Notes

- All transactions are mock data.
- The wallet balance is simulated in local app state.
- AI assistant replies are preset mock responses.
- QR payment behavior is simulated.
- This app is not production-ready for real money movement.

## Production Next Steps

To turn this into a real payment app, add:

- Secure backend API
- Server-side wallet ledger
- Licensed payment gateway integration
- KYC and AML checks
- Authentication and session management
- Android Keystore token storage
- Biometric confirmation for sensitive payments
- Audit logs and reconciliation
- Real AI service through the backend
- Security testing and compliance review
