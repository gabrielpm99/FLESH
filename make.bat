@echo off
setlocal

set "TARGET=%~1"
if "%TARGET%"=="" set "TARGET=compile"

if /I "%TARGET%"=="clean" (
    if exist bin rmdir /s /q bin
    if exist FLESH.jar del /q FLESH.jar
    exit /b %ERRORLEVEL%
)

if /I "%TARGET%"=="compile" goto compile
if /I "%TARGET%"=="jar" goto jar
if /I "%TARGET%"=="run" goto run
if /I "%TARGET%"=="debug" goto debug
if /I "%TARGET%"=="test" goto test

echo Uso: make.bat [compile^|jar^|run^|debug^|test^|clean]
exit /b 1

:compile
if not exist bin mkdir bin
javac -d bin -sourcepath src src\Main.java src\test\MainTest.java
exit /b %ERRORLEVEL%

:jar
call :compile
if errorlevel 1 exit /b 1
jar cfe FLESH.jar Main -C bin .
exit /b %ERRORLEVEL%

:run
call :jar
if errorlevel 1 exit /b 1
java -jar FLESH.jar
exit /b %ERRORLEVEL%

:debug
call :jar
if errorlevel 1 exit /b 1
java -jar FLESH.jar --debug
exit /b %ERRORLEVEL%

:test
call :compile
if errorlevel 1 exit /b 1
java -ea -cp bin test.MainTest
exit /b %ERRORLEVEL%
