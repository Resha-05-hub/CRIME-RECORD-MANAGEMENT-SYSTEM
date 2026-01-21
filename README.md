# 🕵️‍♂️ CRIME RECORD MANAGEMENT SYSTEM - Console Based Application

## 🎯 Project Objective
The Crime Record Management System is designed to maintain crime cases, suspect profiles, investigation details, and case status updates.  
It simulates core components of police/crime department record-keeping.

## 🔑 Key Functionalities
The system focuses on the following operations:

- Registering crime cases
- Maintaining details of suspects involved
- Logging investigation updates
- Changing crime case status (**OPEN**, **UNDER INVESTIGATION**, **CLOSED**)
- Preventing invalid or duplicate case records
- Retrieving complete case history for audit or inquiry

## 🏗️ System Design & Packages

### 1. `com.wipro.crms.entity`
Houses the core crime-related entities:

- **CrimeCase**: Contains `caseId`, `crimeType`, `description`, and `status`. Uses getters and setters for access.
- **Suspect**: Contains `suspectId`, `name`, and `remarks` (background info). Uses getters and setters for profile integrity.
- **InvestigationUpdate**: Contains `updateId`, `caseId` (links to the correct case), `date`, and `description`.

### 2. `com.wipro.crms.util` (Exception Classes)
Contains custom exceptions:

- **CaseNotFoundException**: Thrown when a crime case cannot be found using its `caseId`.
- **SuspectNotFoundException**: Thrown when a referenced suspect does not exist.
- **InvalidCrimeOperationException**: Thrown for invalid case updates, such as empty descriptions, invalid status, or duplicate suspects.

### 3. `com.wipro.crms.service`
Contains logic for creating cases, adding suspects, updating investigation notes, changing status, and retrieving histories.  

**Key Methods:**

- `addCrimeCase`: Adds a new case after validating description and status.
- `findCrimeCase`: Searches for a case; throws `CaseNotFoundException` if not found.
- `addSuspectToCase`: Adds a suspect to a case; checks for duplicate suspects.
- `updateCaseStatus`: Updates status (e.g., OPEN → UNDER INVESTIGATION) and ensures valid flow.
- `addInvestigationUpdate`: Validates existence and adds investigation history.
- `getCaseSuspects`: Returns all suspects associated with a specific case.
- `getCaseUpdates`: Retrieves full investigation progress logs.
- `generateCaseSummary`: Produces a consolidated briefing document including crime type, suspects, status, and notes.

### 4. `com.wipro.crms.main`
Demonstrates execution of crime case operations using the **Main** class.

## 💻 Sample Usage (Main Class)
Workflow using `ArrayList` data structures:

1. **Initialize Data**: Creates lists for cases, suspects, and updates; initializes the `CrimeRecordService`.
2. **Add Suspect**: Adds a new suspect (e.g., "Manoj Singh") to a case.
3. **Add Update**: Logs a new investigation update (e.g., "CCTV footage collected").
4. **Update Status**: Changes case status to **UNDER INVESTIGATION**.
5. **Generate Reports**: Prints the case suspects, investigation updates, and a full case summary to the console.

## 💻 Sample Output

Here is a screenshot of the program in action:

<img width="1387" height="420" alt="Screenshot 2026-01-21 113656" src="https://github.com/user-attachments/assets/8c22383e-4f7c-442a-87e6-5900e31271f3" />

