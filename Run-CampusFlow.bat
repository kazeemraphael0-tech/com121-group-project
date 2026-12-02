@echo off
title CampusFlow Student Management System
cd /d "%~dp0"

set "MVN=C:\Program Files\JetBrains\IntelliJ IDEA 2026.3.0.1\plugins\maven-plugin\lib\maven3\bin\mvn.cmd"

if not exist "%MVN%" (
    echo Maven executable not found.
    pause
    exit /b 1
)

call "%MVN%" spring-boot:run

pause
