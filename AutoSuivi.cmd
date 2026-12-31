@echo off
cd /d "%~dp0"
if exist "%USERPROFILE%\.jdks\corretto-23.0.2\bin\javaw.exe" (
    start "" "%USERPROFILE%\.jdks\corretto-23.0.2\bin\javaw.exe" --module-path target\javafx --add-modules javafx.controls,javafx.fxml -cp "target\classes;src\main\resources;target\h2.jar;target\mysql.jar" com.autosuivie.Main
) else (
    start "" javaw --module-path target\javafx --add-modules javafx.controls,javafx.fxml -cp "target\classes;src\main\resources;target\h2.jar;target\mysql.jar" com.autosuivie.Main
)

