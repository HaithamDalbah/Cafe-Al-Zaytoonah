@echo off
cd /d "%~dp0"
java -jar "dist\CafeAlZaytoonahVisual.jar"
if errorlevel 1 pause
