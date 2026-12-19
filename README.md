# LINKO Android App

Starter Android project for LINKO, using Java and XML.

## Current stage
- Black and red starter interface.
- Bottom navigation buttons switch between placeholder sections.
- GitHub Actions workflow builds a debug APK and uploads it as an artifact.

## Important
This is not yet a real online chat application. Google sign-in, Firebase database,
private conversations, file uploads, notifications, and production security rules
must be configured and tested in later stages.

## Build
GitHub Actions runs `gradle assembleDebug` with Gradle 8.7 and JDK 17.
