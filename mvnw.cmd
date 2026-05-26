@REM Maven Wrapper startup script for Windows
@REM
@setlocal
@set MAVEN_PROJECTBASEDIR=%~dp0

@IF NOT EXIST "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar" (
    echo Maven wrapper JAR not found. Please download it first.
    exit /b 1
)

%JAVA_HOME%\bin\java.exe ^
    -jar "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar" %*

if ERRORLEVEL 1 goto error
goto end

:error
set ERROR_CODE=1

:end
@endlocal & set ERROR_CODE=%ERROR_CODE%
exit /b %ERROR_CODE%
