@echo off
title Live Git Auto-Push - Gryphon
cd /d "D:\26MSIT039\Gryphon"

:: Verify Git repository exists
if not exist ".git" (
    echo [ERROR] No Git repository found in D:\26MSIT039\Gryphon
    echo Run "git init" and connect your GitHub remote first.
    pause
    exit /b
)

:: Ensure junk files are ignored before auto-pushing
if not exist ".gitignore" (
    echo out/>> .gitignore
    echo *.class>> .gitignore
    echo *.log>> .gitignore
    echo autopush.bat>> .gitignore
)

echo ========================================================
echo  Live Git Auto-Push Active for: D:\26MSIT039\Gryphon
echo  Checking for changes every 30 seconds...
echo  Press Ctrl+C or close this window to stop.
echo ========================================================
echo.

:loop
git add .

:: Check if there are any staged changes (works even on first commit)
git diff --cached --quiet
if %errorlevel% neq 0 (
    echo [%time%] Changes detected. Committing and pushing...
    git commit -m "Auto-update: %date% %time%"
    git push
    echo [%time%] Done!
    echo.
)

timeout /t 30 /nobreak >nul
goto loop
