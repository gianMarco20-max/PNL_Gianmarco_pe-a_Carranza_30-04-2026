@echo off
setlocal

set "JAVAC=javac"
set "JAVA=java"

where javac >nul 2>nul
if errorlevel 1 (
    set "JAVAC=%USERPROFILE%\.jdks\openjdk-26\bin\javac.exe"
    set "JAVA=%USERPROFILE%\.jdks\openjdk-26\bin\java.exe"
)

"%JAVAC%" src\*.java
if errorlevel 1 (
    echo Error al compilar el proyecto.
    pause
    exit /b 1
)

"%JAVA%" -cp src Main
pause
