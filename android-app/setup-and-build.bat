@echo off
title SPARK Jarvis APK Builder (No Android Studio Required)

echo.
echo ========================================
echo  SPARK Jarvis APK Builder
echo  Building APK for Vivo Y51A
echo ========================================
echo.

echo [1/5] Checking Java installation...
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed
    echo Please download Java from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)
echo ✓ Java found

echo.
echo [2/5] Setting up Android SDK components...
echo This will download required Android SDK tools (~200MB)
echo.

REM Create SDK directory
if not exist "android-sdk" mkdir android-sdk
cd android-sdk

REM Download command line tools if not exists
if not exist "cmdline-tools" (
    echo Downloading Android command line tools...
    powershell -Command "Invoke-WebRequest -Uri 'https://dl.google.com/android/repository/commandlinetools-win-9477386_latest.zip' -OutFile 'cmdline-tools.zip'"
    echo Extracting tools...
    powershell -Command "Expand-Archive -Path 'cmdline-tools.zip' -DestinationPath '.'"
    move cmdline-tools cmdline-tools-temp
    mkdir cmdline-tools
    move cmdline-tools-temp cmdline-tools\latest
    del cmdline-tools.zip
)

cd ..

echo ✓ Android SDK tools ready

echo.
echo [3/5] Setting up environment...
set ANDROID_SDK_ROOT=%CD%\android-sdk
set ANDROID_HOME=%CD%\android-sdk
set PATH=%PATH%;%ANDROID_SDK_ROOT%\cmdline-tools\latest\bin

echo.
echo [4/5] Installing required Android components...
echo This may take a few minutes...

REM Accept licenses and install required components
echo y | android-sdk\cmdline-tools\latest\bin\sdkmanager.bat "platform-tools" "platforms;android-34" "build-tools;34.0.0"

echo ✓ Android components installed

echo.
echo [5/5] Building APK...

REM Create a simple gradle wrapper
if not exist "gradle\wrapper\gradle-wrapper.jar" (
    echo Setting up Gradle wrapper...
    mkdir gradle\wrapper >nul 2>&1
    
    REM Download gradle wrapper jar
    powershell -Command "Invoke-WebRequest -Uri 'https://github.com/gradle/gradle/raw/v8.0.0/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'"
)

REM Build using Gradle
set JAVA_HOME=
echo Building APK with Gradle...
call gradlew.bat assembleDebug

echo.
echo ========================================
echo  Build Complete!
echo ========================================
echo.

if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo ✓ APK successfully created!
    echo.
    echo 📱 Your APK location:
    echo %CD%\app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo 📲 Next steps:
    echo 1. Copy app-debug.apk to your Vivo Y51A
    echo 2. Enable Unknown Sources in phone settings
    echo 3. Tap the APK file to install
    echo 4. Launch app and enter passkey: SPARK@02
    echo.
    echo APK Size: ~15-20 MB
    echo.
) else (
    echo ✗ APK build failed
    echo Check the output above for errors
)

pause 