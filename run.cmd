@echo off
cd /d "%~dp0"
java --module-path "C:\Users\02ser\Downloads\openjfx-27.0.1.1_windows-x64_bin-sdk\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls,javafx.fxml -jar Rectangle-CLI-Calculator.jar
pause