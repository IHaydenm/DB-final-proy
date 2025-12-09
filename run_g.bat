@echo off
setlocal ENABLEDELAYEDEXPANSION

echo ================================================
echo   COMPILANDO PROYECTO JAVA (administracion_horarios)
echo ================================================

REM === Directorios base ===
set "PROJECT_DIR=%~dp0"
set "SRC=%PROJECT_DIR%src\main\java"
set "OUT=%PROJECT_DIR%out"
set "LIB=%PROJECT_DIR%lib\mssql-jdbc-13.2.1.jre11.jar"

echo Proyecto: %PROJECT_DIR%
echo SRC: %SRC%
echo OUT: %OUT%
echo LIB: %LIB%

REM Crear carpeta out si no existe
if not exist "%OUT%" (
    mkdir "%OUT%"
)

echo.
echo Generando lista de fuentes...

REM === Generar lista segura de archivos .java ===
set "SRC_LIST="

for /r "%SRC%" %%f in (*.java) do (
    set "SRC_LIST=!SRC_LIST! "%%f""
)

echo Fuentes encontradas:
echo %SRC_LIST%

echo.
echo Compilando...

javac -cp "%LIB%" -d "%OUT%" %SRC_LIST%
if errorlevel 1 (
    echo.
    echo *** ERROR DE COMPILACION ***
    pause
    exit /b 1
)

echo.
echo ================================================
echo       COMPILACION COMPLETA
echo ================================================
echo Ejecuta el programa con:
echo   java -cp "%OUT%;%LIB%" admin.MAIN.Main

pause
