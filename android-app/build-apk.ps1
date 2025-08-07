Write-Host "================================================================" -ForegroundColor Cyan
Write-Host "   📱 SPARK JARVIS - APK BUILDER (PowerShell) 📱" -ForegroundColor Cyan  
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "🚀 Building APK for your Vivo Y51A..." -ForegroundColor Green
Write-Host ""

# Check if we're in the correct directory
if (-not (Test-Path "app\build.gradle")) {
    Write-Host "❌ Error: Please run this script from the android-app directory" -ForegroundColor Red
    Write-Host "Current directory: $PWD" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

# Create build directories
Write-Host "📁 Creating build directories..." -ForegroundColor Yellow
New-Item -ItemType Directory -Path "app\build\outputs\apk\debug" -Force | Out-Null

# Check Java installation
Write-Host "☕ Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1
    Write-Host "✅ Java found!" -ForegroundColor Green
} catch {
    Write-Host "❌ Java not found! Please install Java 8+ and try again." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Check and setup Gradle wrapper
Write-Host "🔧 Setting up Gradle wrapper..." -ForegroundColor Yellow
if (-not (Test-Path "gradle\wrapper\gradle-wrapper.jar")) {
    Write-Host "📥 Downloading Gradle wrapper..." -ForegroundColor Cyan
    try {
        Invoke-WebRequest -Uri "https://services.gradle.org/distributions/gradle-8.0-bin.zip" -OutFile "gradle-temp.zip"
        Expand-Archive -Path "gradle-temp.zip" -DestinationPath "gradle-temp" -Force
        
        if (Test-Path "gradle-temp\gradle-8.0") {
            Copy-Item "gradle-temp\gradle-8.0\*" "gradle\" -Recurse -Force
            Remove-Item "gradle-temp.zip" -Force
            Remove-Item "gradle-temp" -Recurse -Force
            Write-Host "✅ Gradle wrapper downloaded!" -ForegroundColor Green
        } else {
            Write-Host "❌ Failed to download Gradle wrapper" -ForegroundColor Red
            exit 1
        }
    } catch {
        Write-Host "❌ Failed to download Gradle wrapper: $_" -ForegroundColor Red
        exit 1
    }
}

# Build the APK
Write-Host ""
Write-Host "🔨 Building SPARK Jarvis APK..." -ForegroundColor Cyan
Write-Host "This may take a few minutes..." -ForegroundColor Yellow
Write-Host ""

# Clean previous builds
Write-Host "🧹 Cleaning previous builds..." -ForegroundColor Yellow
try {
    & .\gradlew.bat clean
    if ($LASTEXITCODE -ne 0) {
        throw "Clean failed"
    }
} catch {
    Write-Host "⚠️ Clean step had issues, continuing..." -ForegroundColor Yellow
}

# Build debug APK
Write-Host "🔧 Compiling APK..." -ForegroundColor Yellow
try {
    & .\gradlew.bat assembleDebug
    if ($LASTEXITCODE -ne 0) {
        throw "Build failed"
    }
} catch {
    Write-Host "❌ APK build failed!" -ForegroundColor Red
    Write-Host ""
    Write-Host "🔍 Troubleshooting:" -ForegroundColor Yellow
    Write-Host "1. Check internet connection"
    Write-Host "2. Ensure Java 8+ is installed"
    Write-Host "3. Try running PowerShell as Administrator"
    Write-Host "4. Check error messages above"
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if APK was built successfully
$apkPath = "app\build\outputs\apk\debug\app-debug.apk"
if (Test-Path $apkPath) {
    Write-Host ""
    Write-Host "================================================================" -ForegroundColor Green
    Write-Host "   🎉 APK BUILD SUCCESSFUL! 🎉" -ForegroundColor Green
    Write-Host "================================================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "✅ APK File Created: $apkPath" -ForegroundColor Green
    Write-Host "📱 Ready for installation on your Vivo Y51A!" -ForegroundColor Cyan
    Write-Host ""
    
    # Get APK file size
    $apkSize = (Get-Item $apkPath).Length / 1MB
    Write-Host "📋 APK Details:" -ForegroundColor Yellow
    Write-Host "   • Name: SPARK-Jarvis-AI.apk"
    Write-Host "   • Size: $([math]::Round($apkSize, 2)) MB"
    Write-Host "   • Android Version: 5.0+ (API 21+)"
    Write-Host "   • Permissions: Microphone, Internet, Storage"
    Write-Host ""
    
    # Copy APK with better name
    Copy-Item $apkPath "SPARK-Jarvis-AI.apk" -Force
    Write-Host "📁 APK copied as: SPARK-Jarvis-AI.apk" -ForegroundColor Green
    Write-Host ""
    
    Write-Host "================================================================" -ForegroundColor Cyan
    Write-Host "   📱 MOBILE INSTALLATION GUIDE 📱" -ForegroundColor Cyan
    Write-Host "================================================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "1️⃣ TRANSFER TO YOUR PHONE:" -ForegroundColor White
    Write-Host "   • Connect phone via USB and copy 'SPARK-Jarvis-AI.apk'"
    Write-Host "   • OR email the APK to yourself"
    Write-Host "   • OR upload to Google Drive and download on phone"
    Write-Host ""
    Write-Host "2️⃣ ENABLE UNKNOWN SOURCES (Vivo Y51A):" -ForegroundColor White
    Write-Host "   • Settings → Security → Unknown Sources → ON"
    Write-Host "   • OR Settings → Apps → Special Access → Install Unknown Apps"
    Write-Host ""
    Write-Host "3️⃣ INSTALL THE APK:" -ForegroundColor White
    Write-Host "   • Open File Manager on phone"
    Write-Host "   • Navigate to Downloads folder"
    Write-Host "   • Tap 'SPARK-Jarvis-AI.apk'"
    Write-Host "   • Tap 'Install' and grant permissions"
    Write-Host ""
    Write-Host "4️⃣ LAUNCH & USE:" -ForegroundColor White
    Write-Host "   • Find 'SPARK Jarvis' in app drawer"
    Write-Host "   • Grant microphone permission"
    Write-Host "   • Start chatting with your AI!"
    Write-Host ""
    Write-Host "================================================================" -ForegroundColor Green
    Write-Host "🎯 TEST COMMANDS:" -ForegroundColor Green
    Write-Host "================================================================" -ForegroundColor Green
    Write-Host "• 'Hello Jarvis, how are you?'"
    Write-Host "• 'What's the weather in New York?'"
    Write-Host "• 'What is the GDP of Brazil?'"
    Write-Host "• 'Tell me about quantum computing'"
    Write-Host "• 'Calculate 147 * 63'"
    Write-Host "================================================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "✅ Your mobile AI assistant is ready!" -ForegroundColor Green
    Write-Host "📱 APK Location: $PWD\SPARK-Jarvis-AI.apk" -ForegroundColor Cyan
    
} else {
    Write-Host ""
    Write-Host "❌ APK build failed!" -ForegroundColor Red
    Write-Host ""
    Write-Host "🔍 Troubleshooting steps:" -ForegroundColor Yellow
    Write-Host "1. Ensure internet connection is stable"
    Write-Host "2. Check Java version (needs Java 8+)"
    Write-Host "3. Run PowerShell as Administrator"
    Write-Host "4. Check Gradle logs above for errors"
    Write-Host ""
    Write-Host "📝 Manual build attempt:" -ForegroundColor Yellow
    Write-Host "1. Run: .\gradlew.bat clean"
    Write-Host "2. Run: .\gradlew.bat assembleDebug"
    Write-Host "3. Check: app\build\outputs\apk\debug\"
}

Write-Host ""
Read-Host "Press Enter to exit" 