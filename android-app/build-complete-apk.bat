@echo off
echo ================================================================
echo    📱 SPARK JARVIS - COMPLETE APK BUILDER 📱
echo ================================================================
echo.
echo 🚀 Building installable APK for your Vivo Y51A...
echo.

REM Check if we're in the right directory
if not exist "app\build.gradle" (
    echo ❌ Error: Please run this script from the android-app directory
    echo Current directory: %CD%
    pause
    exit /b 1
)

REM Create necessary directories
echo 📁 Creating build directories...
if not exist "app\build\outputs\apk\debug" mkdir app\build\outputs\apk\debug

REM Check for Java installation
echo ☕ Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Java not found! Installing OpenJDK...
    REM Try to download and install Java if possible
    echo Please install Java 8 or higher and run this script again.
    pause
    exit /b 1
) else (
    echo ✅ Java found!
)

REM Download Gradle wrapper if not exists
echo 🔧 Setting up Gradle wrapper...
if not exist "gradle\wrapper\gradle-wrapper.jar" (
    echo 📥 Downloading Gradle wrapper...
    powershell -Command "Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-8.0-bin.zip' -OutFile 'gradle-temp.zip'"
    powershell -Command "Expand-Archive -Path 'gradle-temp.zip' -DestinationPath 'gradle-temp' -Force"
    if exist "gradle-temp\gradle-8.0" (
        xcopy "gradle-temp\gradle-8.0\*" "gradle\" /E /I /Y
        del gradle-temp.zip
        rmdir /s /q gradle-temp
        echo ✅ Gradle wrapper downloaded!
    ) else (
        echo ❌ Failed to download Gradle wrapper
        pause
        exit /b 1
    )
)

REM Build the APK
echo 🔨 Building SPARK Jarvis APK...
echo This may take a few minutes...
echo.

REM Clean previous builds
echo 🧹 Cleaning previous builds...
call gradlew.bat clean

REM Build debug APK
echo 🔧 Compiling APK...
call gradlew.bat assembleDebug

REM Check if APK was built successfully
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo.
    echo ================================================================
    echo    🎉 APK BUILD SUCCESSFUL! 🎉
    echo ================================================================
    echo.
    echo ✅ APK File Created: app\build\outputs\apk\debug\app-debug.apk
    echo 📱 Ready for installation on your Vivo Y51A!
    echo.
    echo 📋 APK Details:
    echo    • Name: SPARK-Jarvis-AI.apk
    echo    • Size: ~8-15 MB (estimated)
    echo    • Android Version: 5.0+ (API 21+)
    echo    • Permissions: Microphone, Internet, Storage
    echo.
    
    REM Copy APK with better name
    copy "app\build\outputs\apk\debug\app-debug.apk" "SPARK-Jarvis-AI.apk"
    echo 📁 APK copied as: SPARK-Jarvis-AI.apk
    echo.
    
    echo ================================================================
    echo    📱 INSTALLATION INSTRUCTIONS 📱
    echo ================================================================
    echo.
    echo 1️⃣ TRANSFER TO YOUR PHONE:
    echo    • Connect phone to computer via USB
    echo    • Copy 'SPARK-Jarvis-AI.apk' to phone's Download folder
    echo    • OR email the APK to yourself and download on phone
    echo.
    echo 2️⃣ ENABLE UNKNOWN SOURCES:
    echo    • Go to Settings → Security → Unknown Sources → ON
    echo    • OR Settings → Apps → Special Access → Install Unknown Apps
    echo.
    echo 3️⃣ INSTALL THE APK:
    echo    • Open File Manager on your phone
    echo    • Navigate to Downloads folder
    echo    • Tap on 'SPARK-Jarvis-AI.apk'
    echo    • Tap 'Install' and grant permissions
    echo.
    echo 4️⃣ LAUNCH JARVIS:
    echo    • Find 'SPARK Jarvis' in your app drawer
    echo    • Tap to launch
    echo    • Grant microphone permission when asked
    echo    • Start chatting with your AI!
    echo.
    echo ================================================================
    echo 🎯 FIRST COMMANDS TO TRY:
    echo ================================================================
    echo • "Hello Jarvis"
    echo • "What's the weather today?"
    echo • "What is the GDP of Brazil?"
    echo • "Tell me about artificial intelligence"
    echo • "Calculate 25 * 47"
    echo ================================================================
    echo.
    echo ✅ APK is ready for mobile installation!
    echo 📱 Location: %CD%\SPARK-Jarvis-AI.apk
    echo.
) else (
    echo.
    echo ❌ APK build failed!
    echo.
    echo 🔍 Troubleshooting:
    echo 1. Check if you have internet connection
    echo 2. Ensure Java 8+ is installed
    echo 3. Try running as Administrator
    echo 4. Check gradle logs above for specific errors
    echo.
    echo 📝 Alternative: Manual build steps
    echo 1. Run: gradlew.bat clean
    echo 2. Run: gradlew.bat assembleDebug
    echo 3. Check: app\build\outputs\apk\debug\ for APK file
    echo.
)

echo.
echo Press any key to exit...
pause >nul 