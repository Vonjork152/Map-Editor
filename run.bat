javac *java
if %errorlevel% neq 0 exit /b %errorlevel%
java Main
del *.class