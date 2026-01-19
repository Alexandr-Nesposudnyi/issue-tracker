# Issue Tracker CLI

Command-line application for tracking issues.

The application is written in **Java 17** using **Spring Boot** and can work with
in-memory storage or persist data in a **Google Spreadsheet**.
It supports creating issues, updating their status and listing issues
filtered by status. Each issue has a unique identifier and optional parent issue.
---

## Build

```bash
mvn clean package
```
## Run (in-memory)
```bash

java -jar target/issue-tracker-0.0.1-SNAPSHOT.jar --help
java -jar target/issue-tracker-0.0.1-SNAPSHOT.jar demo
```
## Run with Google Sheets
Windows (PowerShell)
```bash
$env:SPRING_PROFILES_ACTIVE="google"
$env:SHEET_ID="1xm55NigBUCJjk1EjOBBoe4IJHzVMGnvtT_pHNuj31wU"
$env:SHEET_NAME="Issues"
$env:GOOGLE_CREDENTIALS_PATH="C:\Users\alexa\.secrets\issue-tracker-sa.json"
bash
```
## Docker
```bash
docker build -t issue-tracker .
docker run --rm issue-tracker --help
docker run --rm issue-tracker demo
docker run --rm \
  -e SPRING_PROFILES_ACTIVE=google \
  -e SHEET_ID=1xm55NigBUCJjk1EjOBBoe4IJHzVMGnvtT_pHNuj31wU \
  -e SHEET_NAME=Issues \
  -e GOOGLE_CREDENTIALS_PATH=/run/secrets/sa.json \
  -v "C:\Users\alexa\.secrets\issue-tracker-sa.json:/run/secrets/sa.json:ro" \
  issue-tracker demo
```
## Аuthor: Oleksandr Nesposudnyi