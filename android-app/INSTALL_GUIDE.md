# 📱 Installation Guide for SPARK Jarvis on Vivo Y51A

## 🚀 Quick Installation (Easiest Method)

### Option 1: Direct APK Installation

**Step 1: Download Android Studio**
- Go to: https://developer.android.com/studio
- Download and install Android Studio
- This will give you all the tools needed

**Step 2: Open the Project**
1. Open Android Studio
2. Click "Open" and navigate to: `C:\Users\2414342\Downloads\Spark\android-app`
3. Wait for Gradle sync (may take 10-15 minutes first time)

**Step 3: Prepare Your Vivo Y51A**
1. Go to Settings → About Phone
2. Tap "Build Number" 7 times to enable Developer Options
3. Go back to Settings → Developer Options
4. Enable "USB Debugging"
5. Connect phone to PC with USB cable

**Step 4: Install the App**
1. In Android Studio, click the green "Run" button (▶️)
2. Select your Vivo Y51A from the device list
3. Click "OK" - the app will build and install automatically!

## 🔧 Alternative: Manual APK Build

If you prefer to build the APK file manually:

**Requirements:**
- Java 8+ installed
- Android SDK installed

**Steps:**
1. Open Command Prompt in the android-app folder
2. Run: `gradlew.bat assembleDebug`
3. Find APK at: `app\build\outputs\apk\debug\app-debug.apk`
4. Copy this APK file to your phone
5. On your phone, go to Settings → Security → Enable "Unknown Sources"
6. Tap the APK file to install

## 📱 Using the App

**First Launch:**
1. Enter passkey: `SPARK@02`
2. Grant microphone permission when asked
3. Start chatting with Jarvis!

**Features:**
- 💬 Type messages or use 🎤 voice button
- 🗣️ Switch between male/female voices
- 🌐 Works offline with basic responses
- 🇮🇳 Supports English and Telugu

**Example Commands:**
- "Hello Jarvis, how are you?"
- "What time is it?"
- "హలో జార్విస్" (Telugu)

## 🛠️ Troubleshooting

**If installation fails:**
- Make sure USB Debugging is enabled
- Try different USB cable or port
- Restart Android Studio and try again

**If app crashes:**
- Your phone meets requirements (Android 5.0+)
- Has at least 2GB RAM
- Restart the app

**Passkey reminder:** `SPARK@02`

## ✅ System Requirements
- Android 5.0 or higher ✅ (Vivo Y51A has Android 11)
- 2GB RAM minimum ✅ (Vivo Y51A has 4GB)
- 50MB storage space ✅
- Microphone for voice features ✅

Your Vivo Y51A is fully compatible! 🎉 