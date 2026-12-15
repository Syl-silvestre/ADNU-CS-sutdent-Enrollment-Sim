# ADNU Computer Science Student Enrollment Simulator

A Java-based, discrete-event simulation of selected student enrollment operations at the College of Computer Studies of Ateneo de Naga University. It models how new, regular, irregular, and transferee students arrive at an enrollment office, receive tickets, enter a centralized First-Come, First-Served (FCFS) queue, and are assigned to available service windows.

The simulator uses object-oriented programming and scheduled events to represent student arrivals, enrollment service completion, and office reopening. It allows users to configure the student population, student classification percentages, missing requirements percentage, arrival interval, and number of service windows.

**Group members:**
- Miguel Antonio B. Bantog
- Jc Ken N. Competente
- Mell Anthony A. Rebancos
- Silvestre M. Salvo

---

## What This Project Answers

- How many students can complete their enrollment transactions within the simulated operating hours?
- How does the number of service windows affect the number of students processed?
- How does the student arrival interval influence the buildup of the waiting queue?
- How many students remain unserved when the enrollment office closes?
- How does the percentage of students with missing requirements affect enrollment outcomes?
- How do different student population sizes and classifications influence the simulation results?

## Features of the Simulation

- **Discrete-event simulation engine:** Advances the simulation clock from one scheduled event to another instead of continuously processing every minute.
- **Synthetic student generation:** Generates student records based on the configured total population and student classification percentages.
- **Four student classifications:** Represents new, regular, irregular, and transferee students using separate student classes.
- **Ticket-based queue management:** Issues sequential tickets to arriving students and stores them in a centralized queue.
- **First-Come, First-Served scheduling:** Processes waiting tickets according to their queue order through the `FCFSQueueStrategy`.
- **Multiple service windows:** Supports one to four enrollment service windows operating simultaneously.
- **Configurable arrival interval:** Allows users to control the operating-minute interval between scheduled student arrivals.
- **Requirement and academic status checking:** Evaluates student eligibility and requirement conditions when processing enrollment transactions.
- **Enrollment outcome recording:** Distinguishes completed, incomplete, and academically unsuccessful transactions.
- **Operating schedule simulation:** Represents morning operations, the lunch break, and afternoon operations.
- **Simulation statistics:** Records student totals, enrollment outcomes, unserved students, students who did not arrive, and service window activity.

## Project Structure

The following structure represents the packages and classes described in the project documentation. Check the actual GitHub repository before changing any filenames or adding files to this tree.

```text
src/
├── Main.java
│
├── config/
│   └── SimulationConfig.java
│
├── model/
│   ├── Student.java
│   ├── NewStudent.java
│   ├── RegularStudent.java
│   ├── IrregularStudent.java
│   ├── TransfereeStudent.java
│   ├── AcademicStatus.java
│   ├── Ticket.java
│   ├── ServiceWindow.java
│   └── EnrollmentRecord.java
│
├── engine/
│   ├── Simulation.java
│   ├── SimulationClock.java
│   ├── SimulationEvent.java
│   ├── EventQueue.java
│   ├── StatisticsCollector.java
│   ├── SimulationResult.java
│   │
│   └── events/
│       ├── StudentArrivalEvent.java
│       ├── EnrollmentCompletionEvent.java
│       └── OfficeResumeEvent.java
│
├── service/
│   ├── TicketMachine.java
│   ├── TicketQueue.java
│   ├── WindowDispatcher.java
│   ├── EnrollmentService.java
│   └── RequirementChecker.java
│
├── strategy/
│   ├── QueueStrategy.java
│   └── FCFSQueueStrategy.java
│
├── ui/
│   └── SimulationInput.java
│
└── utils/
    ├── StudentGenerator.java
    └── SimulationFormatter.java
```

## Project Development

The project was developed using an object-oriented approach. Its implementation was organized into packages to separate student entities, configuration, event processing, queue management, enrollment services, and user interaction.

The development process involved:

1. Identifying the main entities and activities involved in the simulated enrollment process.
2. Designing the student class hierarchy and other model components.
3. Developing the simulation configuration and validation procedures.
4. Implementing the simulation clock and event queue.
5. Developing student arrival and enrollment completion events.
6. Implementing ticket issuance and centralized FCFS queue management.
7. Developing service window assignment and enrollment processing.
8. Integrating the components and testing the simulation under different configurations.

## Object-Oriented Design

| Pillar | Where it is used |
|---|---|
| **Abstraction** | The `QueueStrategy` interface defines the operation for selecting the next ticket without requiring the queue to depend on a specific selection implementation. |
| **Inheritance** | `NewStudent`, `RegularStudent`, `IrregularStudent`, and `TransfereeStudent` extend the common `Student` class. |
| **Polymorphism** | Different student subclasses are handled through common `Student` references, allowing the system to work with different student classifications through a shared type. |
| **Encapsulation** | Classes such as `SimulationConfig` keep their internal fields private and provide methods for accessing configuration data. |

The code is organized into separate packages according to their responsibilities. The `model` package represents the entities, the `engine` package manages simulation execution, and the `service` and `strategy` packages handle enrollment operations and queue selection.

## Requirements

- Java Development Kit (JDK) compatible with the source code.
- No external libraries are required, provided the project uses only standard Java APIs.

## How to Build and Run

Run the following commands from the project directory containing the `src/` folder.

**Linux / macOS / Git Bash**

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

**Windows PowerShell**

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

Make sure the JDK is installed and that `javac` and `java` are available through your system PATH.

## Simulation Process

The simulator follows these general steps:

1. The user enters the simulation configuration.
2. The system validates the configuration values.
3. The student generator creates the synthetic student population.
4. The event queue receives the scheduled student arrival events and office reopening event.
5. When a student arrives, the ticket machine issues a ticket and places it in the ticket queue.
6. The dispatcher assigns the next available ticket to an available service window.
7. The system schedules an enrollment completion event after the fixed service duration.
8. The enrollment service checks the student's requirements and academic eligibility.
9. The system records the enrollment outcome and updates the statistics.
10. At closing, remaining tickets and active service assignments are recorded as unserved, while students whose arrival events were not processed are recorded as not arrived.
11. The final simulation report is displayed.

## Configuration

Simulation parameters are managed through `SimulationConfig.java` and provided through the simulation input process.

| Parameter | Configuration | Meaning |
|---|---|---|
| Total Students | User-configurable | Total number of synthetic students generated. |
| New Student Percentage | User-configurable | Percentage of students classified as new. |
| Regular Student Percentage | User-configurable | Percentage of students classified as regular. |
| Irregular Student Percentage | User-configurable | Percentage of students classified as irregular. |
| Transferee Student Percentage | User-configurable | Percentage of students classified as transferees. |
| Missing Requirements Percentage | User-configurable | Percentage probability used to assign students a conditional academic status. |
| Number of Service Windows | 1–4 | Number of available enrollment service windows. |
| Student Arrival Interval | User-configurable | Number of operating minutes between scheduled student arrivals. |
| Service Duration | 5 minutes | Fixed duration of each enrollment service transaction. |
| Morning Operating Hours | 8:00 AM–12:00 PM | First operating period. |
| Afternoon Operating Hours | 1:00 PM–4:30 PM | Second operating period. |

**Configuration rules:**
- The four student classification percentages must total 100%.
- The missing requirements percentage is configured separately.
- The number of service windows must be between one and four.
- The student arrival interval must be at least one minute.
- The total number of students cannot be negative.

## Enrollment Transaction Outcomes

| Outcome | Description |
|---|---|
| Completed | The student's enrollment transaction is successfully processed. |
| Incomplete | The student's transaction cannot be completed because of incomplete requirements. |
| Unsuccessful | The student's transaction is academically unsuccessful based on the assigned academic status. |
| Unserved | The student remains in the queue or has an active service assignment when the office closes. |
| Not Arrived | The student's scheduled arrival event has not been processed within the simulation period. |

## Key Simulation Statistics

The final report provides information about the simulated enrollment process, including:

- Total number of students generated.
- Number of students who arrived.
- Number of students with missing requirements.
- Number of completed enrollment transactions.
- Number of incomplete transactions.
- Number of academically unsuccessful transactions.
- Number of unserved students.
- Number of students who did not arrive.
- Service window activity and simulation timing statistics.

These statistics allow users to compare the behavior of the simulation under different configurations.

## Scope and Limitations

**In scope:**
- Synthetic student population generation.
- Four student classifications.
- Ticket issuance and centralized FCFS queue management.
- Student arrival and enrollment completion events.
- One to four service windows.
- Requirement and academic eligibility checking.
- Morning and afternoon operating periods with a lunch break.
- Enrollment outcome recording and simulation statistics.

**Out of scope:**
- Connection to the university's actual student information system.
- Use of real student enrollment records.
- Actual subject selection and enrollment.
- Prerequisite verification.
- Class schedule conflict detection.
- Section capacity allocation.
- Detailed verification of actual academic documents.
- Empirical calibration using actual university enrollment data.

The simulator represents selected enrollment activities for educational and simulation purposes. Its results demonstrate the behavior of the implemented model and should not be interpreted as actual enrollment performance measurements of Ateneo de Naga University.

---

**Repository:** [INSERT YOUR PUBLIC GITHUB REPOSITORY URL HERE]
