@echo off
title Building SPARK Jarvis Android APK

echo.
echo ========================================
echo  Building SPARK Jarvis Android APK
echo  For Vivo Y51A and Android Devices
echo ========================================
echo.

echo Checking requirements...

REM Check if gradlew exists
if not exist "gradlew.bat" (
    echo ERROR: Gradle wrapper not found. Please run this from the android-app directory.
    pause
    exit /b 1
)

echo Found Gradle wrapper. Starting build...
echo.

REM Clean previous builds
echo [1/4] Cleaning previous builds...
call gradlew.bat clean

REM Build debug APK
echo [2/4] Building debug APK...
call gradlew.bat assembleDebug

REM Build release APK (unsigned)
echo [3/4] Building release APK...
call gradlew.bat assembleRelease

echo [4/4] Build completed!
echo.

REM Check if APKs were created
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo ✓ Debug APK created: app\build\outputs\apk\debug\app-debug.apk
) else (
    echo ✗ Debug APK build failed
)

if exist "app\build\outputs\apk\release\app-release-unsigned.apk" (
    echo ✓ Release APK created: app\build\outputs\apk\release\app-release-unsigned.apk
) else (
    echo ✗ Release APK build failed
)

echo.
echo ========================================
echo  Build Summary
echo ========================================
echo.
echo The debug APK can be installed directly on your Vivo Y51A
echo Copy the APK file to your phone and install it
echo.
echo Note: You may need to enable "Unknown Sources" in your
echo phone's security settings to install the APK
echo.
echo Passkey for the app: SPARK@02
echo.
pause 