@echo off
echo ================================================================
echo    🤖 SPARK JARVIS - DESKTOP VERSION WITH ALEXA-LIKE AI 🤖
echo ================================================================
echo.
echo Building and running SPARK Jarvis desktop application...
echo.

REM Check if Java is available
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Java not found! Please install Java 11+ and try again.
    pause
    exit /b 1
)

REM Create directories if they don't exist
if not exist "target" mkdir target
if not exist "target\classes" mkdir target\classes

echo 🔨 Compiling Java source files...

REM Compile all Java files
javac -d target\classes -cp "." src\main\java\com\spark\jarvis\*.java src\main\java\com\spark\jarvis\ai\*.java src\main\java\com\spark\jarvis\audio\*.java src\main\java\com\spark\jarvis\auth\*.java src\main\java\com\spark\jarvis\gui\*.java src\main\java\com\spark\jarvis\utils\*.java 2>nul

if %ERRORLEVEL% NEQ 0 (
    echo ⚠️ Compilation errors detected. Trying simplified compilation...
    
    REM Try compiling just the essential files
    javac -d target\classes src\main\java\com\spark\jarvis\ai\*.java
    javac -d target\classes -cp target\classes src\main\java\com\spark\jarvis\*.java
    
    if %ERRORLEVEL% NEQ 0 (
        echo ❌ Compilation failed. Please check for syntax errors.
        pause
        exit /b 1
    )
)

echo ✅ Compilation successful!
echo.
echo 🚀 Starting SPARK Jarvis AI...
echo.

REM Copy resources if they exist
if exist "src\main\resources" (
    xcopy "src\main\resources\*" "target\classes\" /s /y >nul 2>&1
)

REM Run the application
java -cp target\classes com.spark.jarvis.SparkJarvisApplication

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Application failed to start.
    echo 💡 Note: Some features require dependencies. Try the Maven version for full functionality.
    echo.
    pause
) else (
    echo.
    echo ✅ SPARK Jarvis has been shut down successfully.
)

echo.
echo ================================================================
echo Session completed: %DATE% %TIME%
echo ================================================================
pause 