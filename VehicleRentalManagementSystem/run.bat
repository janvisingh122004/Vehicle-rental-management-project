@echo off
echo ========================================
echo   Vehicle Rental Management System
echo ========================================
echo.
echo Compiling...
if not exist "bin" mkdir bin
javac -d bin src\*.java
if %ERRORLEVEL% neq 0 (
    echo.
    echo Compilation failed! Please check your Java installation.
    pause
    exit /b 1
)
echo Compilation successful!
echo.
echo Starting application...
echo.
java -cp bin src.Main
pause
