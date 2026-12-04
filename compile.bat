@ECHO OFF
TITLE Javolution Extended Interactive Build Script
SETLOCAL enableextensions enabledelayedexpansion

:main
ECHO.
ECHO Select an action to perform:
ECHO [b]uild
ECHO [c]lean
ECHO [e]xit
SET /p action="Enter your choice: "

IF /i "%action%"=="b" GOTO build
IF /i "%action%"=="build" GOTO build
IF /i "%action%"=="c" GOTO clean
IF /i "%action%"=="clean" GOTO clean
IF /i "%action%"=="e" GOTO exit
IF /i "%action%"=="exit" GOTO exit

ECHO Only the values: 'b' or 'build', 'c' or 'clean', 'e' or 'exit' are allowed^^!
GOTO main

:build
ECHO.
ECHO Which compiler to use when compiling?
ECHO [j2me] (MIDP 2.0 / CLDC 1.1)
ECHO [1.4] (J2SE 1.4+)
ECHO [1.5] (J2SE 1.5+)
ECHO [1.6] (J2SE 1.6+)
ECHO [ecj] (Eclipse Compiler for Java)
ECHO [e]xit
SET /p compiler="Enter your choice: "

IF "%compiler%"=="j2me" (
	ECHO Set JDK version to 5.0u22...
	SET javac_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javac.exe"
	SET javadoc_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javadoc.exe"
	GOTO compile
) ELSE IF "%compiler%"=="1.4" (
	ECHO Set JDK version to 5.0u22...
	SET javac_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javac.exe"
	SET javadoc_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javadoc.exe"
	GOTO compile
) ELSE IF "%compiler%"=="1.5" (
	ECHO Set JDK version to 5.0u22...
	SET javac_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javac.exe"
	SET javadoc_executable="C:\Program Files (x86)\Java\jdk1.5.0_22\bin\javadoc.exe"
	GOTO compile
) ELSE IF "%compiler%"=="1.6" (
	ECHO Set JDK version to 6u45...
	SET javac_executable="C:\Program Files (x86)\Java\jdk1.6.0_45\bin\javac.exe"
	SET javadoc_executable="C:\Program Files (x86)\Java\jdk1.6.0_45\bin\javadoc.exe"
	GOTO compile
) ELSE IF /i "%compiler%"=="ecj" (
	IF NOT EXIST "lib\ecj-*.jar" (
		ECHO Error: Eclipse Compiler for Java not found in ^(lib/ecj-*.jar^)^^!
		GOTO main
	)
	ECHO Use Eclipse Compiler for Java with ambient JDK javadoc...
	SET javac_executable=
	SET javadoc_executable=
	GOTO compile_ecj
) ELSE IF /i "%compiler%"=="e" (
	ECHO Back to main menu...
	GOTO main
) ELSE (
	ECHO Only the values: 'j2me' or '1.4' or '1.5' or '1.6' or 'ecj' or 'e' are allowed^^!
	GOTO build
)

:compile
IF NOT EXIST !javac_executable! (
	ECHO Error: !javac_executable! file not found!
	GOTO main
)
IF NOT EXIST !javadoc_executable! (
	ECHO Error: !javadoc_executable! file not found!
	GOTO main
)
ECHO Call ant !compiler! command...
CALL ant -Djavac.executable=!javac_executable! -Djavadoc.executable=!javadoc_executable! !compiler!
IF %ERRORLEVEL% NEQ 0 (
	ECHO Ant compile command failed! Error code: %ERRORLEVEL%.
	ECHO See Ant output for more details.
) ELSE (
	ECHO Ant compile command completed successfully.
)
GOTO main

:compile_ecj
ECHO Call ant ecj command...
CALL ant ecj
IF %ERRORLEVEL% NEQ 0 (
	ECHO Ant compile command failed^^! Error code: %ERRORLEVEL%.
	ECHO See Ant output for more details.
) ELSE (
	ECHO Ant compile command completed successfully.
)
GOTO main

:clean
ECHO Call ant clean command...
CALL ant clean
IF %ERRORLEVEL% NEQ 0 (
	ECHO Ant clean command failed^^! Error code: %ERRORLEVEL%.
	ECHO See Ant output for more details.
) ELSE (
	ECHO Ant clean command completed successfully.
)
GOTO main

:exit
ENDLOCAL
EXIT