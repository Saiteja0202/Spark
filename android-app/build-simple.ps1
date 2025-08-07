Write-Host "================================================================" -ForegroundColor Cyan
Write-Host "    🤖 SPARK JARVIS - SIMPLE APK BUILD 🤖" -ForegroundColor Cyan
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host ""

# Check if we're in the correct directory
if (-not (Test-Path "app\build.gradle")) {
    Write-Host "❌ Error: Must be run from android-app directory" -ForegroundColor Red
    Write-Host "Current: $PWD" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "🏗️ Building SPARK Jarvis APK with Advanced AI..." -ForegroundColor Green
Write-Host ""

# Clean previous builds
Write-Host "🧹 Cleaning previous builds..." -ForegroundColor Yellow
& .\gradlew.bat clean

# Build debug APK
Write-Host ""
Write-Host "🔨 Building debug APK..." -ForegroundColor Yellow
& .\gradlew.bat assembleDebug

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "✅ BUILD SUCCESSFUL!" -ForegroundColor Green
    Write-Host ""
    
    # Check if APK exists
    $apkPath = "app\build\outputs\apk\debug\app-debug.apk"
    if (Test-Path $apkPath) {
        Write-Host "📱 APK Created Successfully:" -ForegroundColor Green
        Write-Host "   Location: $apkPath" -ForegroundColor White
        
        $apkSize = (Get-Item $apkPath).Length
        Write-Host "   Size: $apkSize bytes" -ForegroundColor White
        
        Write-Host ""
        Write-Host "🚀 READY TO INSTALL ON YOUR MOBILE!" -ForegroundColor Cyan
        Write-Host ""
        Write-Host "📋 Installation Steps:" -ForegroundColor Yellow
        Write-Host "1. Copy app-debug.apk to your Vivo Y51A"
        Write-Host "2. Enable 'Install from Unknown Sources'"
        Write-Host "3. Tap the APK file to install"
        Write-Host "4. Grant microphone permission"
        Write-Host "5. Launch SPARK Jarvis"
        Write-Host ""
        Write-Host "💬 Test with: 'Hello Jarvis, how are you?'" -ForegroundColor Magenta
        
    } else {
        Write-Host "❌ APK file not found!" -ForegroundColor Red
        Write-Host "Expected: $apkPath" -ForegroundColor Yellow
    }
    
} else {
    Write-Host ""
    Write-Host "❌ Build failed!" -ForegroundColor Red
    Write-Host ""
    Write-Host "🔄 Trying with detailed output..." -ForegroundColor Yellow
    & .\gradlew.bat assembleDebug --stacktrace
    
    if ($LASTEXITCODE -ne 0) {
        Write-Host ""
        Write-Host "❌ Build still failed. Common solutions:" -ForegroundColor Red
        Write-Host "1. Check Java version: java -version" -ForegroundColor White
        Write-Host "2. Check Android SDK setup" -ForegroundColor White
        Write-Host "3. Try: gradlew clean build" -ForegroundColor White
    }
}

Write-Host ""
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host "Build completed: $(Get-Date)" -ForegroundColor Gray
Write-Host "================================================================" -ForegroundColor Cyan
Read-Host "Press Enter to continue" 