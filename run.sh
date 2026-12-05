#!/bin/bash

# Compile all Java files, exiting if compilation fails
javac *.java || exit $?

# Run the Main class
java Main

# Clean up compiled class files
rm -f *.class