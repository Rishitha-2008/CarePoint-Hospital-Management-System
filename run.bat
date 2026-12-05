@echo off
if not exist target\hospital-management-aat-redesigned-1.0.0.jar (
  echo Build the project first by running: mvn clean package
  pause
  exit /b 1
)
java -jar target\hospital-management-aat-redesigned-1.0.0.jar
pause
