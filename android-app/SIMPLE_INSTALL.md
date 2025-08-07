# 📱 Simple APK Installation for Vivo Y51A (No Android Studio!)

## 🚀 Quick APK Build Method

### **What You Need:**
- ✅ Java 8+ (probably already installed)
- ✅ Internet connection (to download Gradle)
- ✅ Your Vivo Y51A phone

### **Step 1: Check Java Installation**
1. Open Command Prompt (Press Win+R, type `cmd`)
2. Type: `java -version`
3. If you see Java version, you're good! ✅
4. If not, download Java from: https://www.oracle.com/java/technologies/downloads/

### **Step 2: Build the APK**
1. Open Command Prompt
2. Navigate to: `cd C:\Users\2414342\Downloads\Spark\android-app`
3. Run: `gradlew.bat assembleDebug`
4. Wait 5-10 minutes (first time downloads tools automatically)
5. APK will be created at: `app\build\outputs\apk\debug\app-debug.apk`

### **Step 3: Install on Your Vivo Y51A**
1. **Copy APK to phone:**
   - USB cable method: Copy `app-debug.apk` to phone storage
   - OR Email method: Email the APK to yourself and download on phone

2. **Enable Unknown Sources:**
   - Settings → Security → Unknown Sources → Enable
   - OR Settings → Apps → Special Access → Install Unknown Apps

3. **Install the APK:**
   - Find the APK file on your phone
   - Tap it → Install → Done! 🎉

### **Step 4: Launch the App**
1. Find "SPARK Jarvis" in your app drawer
2. Enter passkey: `SPARK@02`
3. Grant microphone permission
4. Start chatting with Jarvis!

## 📋 Quick Commands Summary

```bash
# Check Java
java -version

# Navigate to project
cd C:\Users\2414342\Downloads\Spark\android-app

# Build APK
gradlew.bat assembleDebug
```

## 📍 APK Location
After build completes, find your APK at:
`C:\Users\2414342\Downloads\Spark\android-app\app\build\outputs\apk\debug\app-debug.apk`

## 📱 App Size & Features
- **APK Size:** ~15-20 MB
- **Install Size:** ~50 MB on phone
- **Features:** Full Jarvis AI, Voice commands, English/Telugu
- **Passkey:** `SPARK@02`

## 🛠️ Troubleshooting

**"gradlew is not recognized":**
- Make sure you're in the android-app folder
- Try: `.\gradlew.bat assembleDebug`

**Build fails:**
- Check internet connection
- Try running the command again

**APK won't install:**
- Make sure Unknown Sources is enabled
- Check if you have enough storage space

**Java not found:**
- Download from: https://www.oracle.com/java/technologies/downloads/
- Choose Java 8 or later

## ✅ That's It!
No Android Studio needed - just a simple APK file that you can install like any other app! 🎉 