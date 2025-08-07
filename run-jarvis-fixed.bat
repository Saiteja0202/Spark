@echo off
echo ================================================================
echo    🤖 SPARK JARVIS - DESKTOP VERSION (FIXED) 🤖
echo ================================================================
echo.

REM Check if Java is available
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Java not found! Please install Java 11+ and try again.
    pause
    exit /b 1
)

echo ✅ Java found! Building SPARK Jarvis...
echo.

REM Create directories
if not exist "target" mkdir target
if not exist "target\classes" mkdir target\classes

echo 🔨 Compiling Java source files...

REM First compile the dependencies
echo   - Compiling Knowledge Base...
javac -d target\classes src\main\java\com\spark\jarvis\ai\KnowledgeBase.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Failed to compile KnowledgeBase.java
    pause
    exit /b 1
)

echo   - Compiling Personality Engine...
javac -d target\classes src\main\java\com\spark\jarvis\ai\PersonalityEngine.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Failed to compile PersonalityEngine.java
    pause
    exit /b 1
)

echo   - Compiling AI Engine...
javac -d target\classes -cp target\classes src\main\java\com\spark\jarvis\ai\AdvancedAIEngine.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Failed to compile AdvancedAIEngine.java
    pause
    exit /b 1
)

echo   - Compiling Main Application...
javac -d target\classes -cp target\classes src\main\java\com\spark\jarvis\SparkJarvisApplication.java
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Failed to compile SparkJarvisApplication.java
    pause
    exit /b 1
)

echo ✅ Compilation successful!
echo.
echo 🚀 Starting SPARK Jarvis AI Assistant...
echo.

REM Run the application
java -cp target\classes com.spark.jarvis.SparkJarvisApplication

echo.
echo ================================================================
echo 🤖 SPARK Jarvis session ended
echo ================================================================
pause 