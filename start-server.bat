@echo off
title Employee Management System
cd /d "%~dp0"
echo ======================================================
echo Starting Employee Management System on http://localhost:8080
echo ======================================================
"C:\Program Files\Java\jdk-21.0.11\bin\java.exe" -jar target\employee-management-system-1.0.0.jar
pause
