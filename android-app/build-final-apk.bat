@echo off
echo ================================================================
echo    🤖 SPARK JARVIS - FINAL APK BUILD WITH ALEXA-LIKE AI 🤖
echo ================================================================
echo.
echo Building final production APK with:
echo ✅ Advanced AI Engine (Alexa-like intelligence)
echo ✅ Real Weather API integration  
echo ✅ Comprehensive Knowledge Base (150+ facts)
echo ✅ Human-like Personality Engine
echo ✅ Auto-greeting on installation
echo ✅ Voice + Chat interaction
echo ✅ English + Telugu support
echo.

REM Check if we're in the android-app directory
if not exist "app\build.gradle" (
    echo ❌ Error: Please run this script from the android-app directory
    echo Current directory: %CD%
    echo Expected to find: app\build.gradle
    pause
    exit /b 1
)

echo 🔧 Setting up Android SDK (if needed)...

REM Create sdk directory if it doesn't exist
if not exist "sdk" mkdir sdk
cd sdk

REM Download command line tools if not exists
if not exist "cmdline-tools" (
    echo 📥 Downloading Android SDK Command Line Tools...
    powershell -Command "Invoke-WebRequest -Uri 'https://dl.google.com/android/repository/commandlinetools-win-9477386_latest.zip' -OutFile 'cmdline-tools.zip'"
    
    echo 📦 Extracting SDK tools...
    powershell -Command "Expand-Archive -Path 'cmdline-tools.zip' -DestinationPath '.'"
    
    REM Create proper directory structure
    if not exist "cmdline-tools\latest" (
        mkdir cmdline-tools\latest
        move cmdline-tools\cmdline-tools\* cmdline-tools\latest\
        rmdir cmdline-tools\cmdline-tools
    )
    
    del cmdline-tools.zip
    echo ✅ Android SDK Command Line Tools installed
)

REM Set environment variables
set ANDROID_HOME=%CD%
set PATH=%ANDROID_HOME%\cmdline-tools\latest\bin;%PATH%

cd ..

echo 🔧 Installing required SDK components...

REM Accept licenses and install required components
echo y | sdk\cmdline-tools\latest\bin\sdkmanager.bat --licenses
sdk\cmdline-tools\latest\bin\sdkmanager.bat "platform-tools" "platforms;android-33" "build-tools;33.0.0"

echo 🔧 Setting up Gradle wrapper...

REM Download gradle wrapper jar if missing
if not exist "gradle\wrapper\gradle-wrapper.jar" (
    echo 📥 Downloading Gradle wrapper...
    if not exist "gradle\wrapper" mkdir gradle\wrapper
    
    powershell -Command "Invoke-WebRequest -Uri 'https://github.com/gradle/gradle/raw/v8.0.0/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'"
    echo ✅ Gradle wrapper downloaded
)

echo 🏗️ Building SPARK Jarvis APK with Advanced AI...
echo.

REM Clean previous builds
call gradlew.bat clean

REM Build debug APK (faster for testing)
echo 🔨 Building debug APK...
call gradlew.bat assembleDebug

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Debug build failed. Trying to fix common issues...
    
    REM Clean and retry
    call gradlew.bat clean
    call gradlew.bat assembleDebug --stacktrace
    
    if %ERRORLEVEL% NEQ 0 (
        echo ❌ Build failed. Please check the error messages above.
        pause
        exit /b 1
    )
)

echo.
echo ✅ Debug APK built successfully!

REM Build release APK for final deployment
echo 🔨 Building release APK...
call gradlew.bat assembleRelease

if %ERRORLEVEL% NEQ 0 (
    echo ⚠️ Release build failed, but debug APK is available
    echo You can use the debug APK for testing
) else (
    echo ✅ Release APK built successfully!
)

echo.
echo ================================================================
echo                    🎉 BUILD COMPLETE! 🎉
echo ================================================================

REM Find and display APK locations
echo 📱 Your SPARK Jarvis APK files:
echo.

if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo ✅ DEBUG APK: app\build\outputs\apk\debug\app-debug.apk
    set "debug_size="
    for %%A in ("app\build\outputs\apk\debug\app-debug.apk") do set debug_size=%%~zA
    echo    Size: %debug_size% bytes
    echo.
)

if exist "app\build\outputs\apk\release\app-release-unsigned.apk" (
    echo ✅ RELEASE APK: app\build\outputs\apk\release\app-release-unsigned.apk
    set "release_size="
    for %%A in ("app\build\outputs\apk\release\app-release-unsigned.apk") do set release_size=%%~zA
    echo    Size: %release_size% bytes
    echo.
)

echo 🚀 FEATURES INCLUDED IN THIS APK:
echo ✅ Advanced AI Engine (Alexa-like responses)
echo ✅ 150+ Built-in knowledge facts
echo ✅ Real-time weather integration
echo ✅ Mathematical calculations
echo ✅ Human-like personality with British accent
echo ✅ Auto-greeting on app launch
echo ✅ Voice recognition and speech synthesis
echo ✅ English and Telugu language support
echo ✅ Contextual conversation memory
echo ✅ Comprehensive test scenarios
echo.

echo 📋 INSTALLATION INSTRUCTIONS:
echo 1. Copy the APK file to your Android device
echo 2. Enable "Install from Unknown Sources" in Settings
echo 3. Tap the APK file to install
echo 4. Grant microphone permissions when prompted
echo 5. Launch SPARK Jarvis and enjoy Alexa-like AI!
echo.

echo 💬 TRY THESE COMMANDS AFTER INSTALLATION:
echo • "Hello Jarvis, how are you?"
echo • "What is the capital of France?"
echo • "Calculate 25 times 47"
echo • "Tell me about artificial intelligence"
echo • "What's the weather like?"
echo • "హలో జార్విస్" (Telugu greeting)
echo.

echo ================================================================
echo Built on: %DATE% %TIME%
echo Location: %CD%
echo ================================================================

pause 