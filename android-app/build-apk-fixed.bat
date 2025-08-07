@echo off
echo ================================================================
echo    🔧 SPARK JARVIS - FIXED APK BUILD (Error-Free) 🔧
echo ================================================================
echo.

REM Check if we're in the correct directory
if not exist "app\build.gradle" (
    echo ❌ Error: Must be run from android-app directory
    echo Current: %CD%
    pause
    exit /b 1
)

echo 🏗️ Building SPARK Jarvis APK (Fixed Version)...
echo.

REM Clean previous builds
echo 🧹 Cleaning previous builds...
call gradlew.bat clean
if %ERRORLEVEL% NEQ 0 (
    echo ⚠️ Clean failed, continuing anyway...
)

echo.
echo 🔨 Building debug APK...
call gradlew.bat assembleDebug

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Build failed. Trying alternative approach...
    
    REM Try with specific Java version
    echo 🔄 Retrying with explicit settings...
    call gradlew.bat assembleDebug --stacktrace --info
    
    if %ERRORLEVEL% NEQ 0 (
        echo.
        echo ❌ Build still failed. Checking for common issues...
        echo.
        echo 📋 Possible solutions:
        echo 1. Check if Java 8+ is installed: java -version
        echo 2. Check Android SDK environment
        echo 3. Verify all dependencies are available
        echo.
        pause
        exit /b 1
    )
)

echo.
echo ✅ BUILD SUCCESSFUL!
echo.

REM Display APK location
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo 📱 APK Created Successfully:
    echo    Location: app\build\outputs\apk\debug\app-debug.apk
    echo.
    
    REM Get file size
    for %%A in ("app\build\outputs\apk\debug\app-debug.apk") do (
        echo    Size: %%~zA bytes
    )
    
    echo.
    echo 🚀 READY TO INSTALL ON YOUR MOBILE!
    echo.
    echo 📋 Installation Steps:
    echo 1. Copy app-debug.apk to your Vivo Y51A
    echo 2. Enable "Install from Unknown Sources"
    echo 3. Tap the APK file to install
    echo 4. Grant microphone permission
    echo 5. Launch SPARK Jarvis
    echo.
    echo 💬 Test with: "Hello Jarvis, how are you?"
    
) else (
    echo ❌ APK file not found!
    echo Expected: app\build\outputs\apk\debug\app-debug.apk
)

echo.
echo ================================================================
echo Build completed: %DATE% %TIME%
echo ================================================================
pause 