# Drimok — Requirements Specification

**Version:** 1.0  
**Status:** Draft

## 1. Purpose

This document defines the functional and non-functional requirements for Drimok, a personal goal and activity planning application. It establishes the expected system behavior, quality attributes, business rules, and acceptance criteria that guide implementation and testing.

## 2. Scope

Drimok enables users to define personal goals, plan activities, schedule commitments, record outcomes, and review activity history.

The initial release is a local-first Android application. Goals, activities, and relevant history must persist across application restarts.

**In scope**
- Goal creation and management.
- Activity planning and scheduling.
- Activity completion and missed-outcome recording.
- Activity rescheduling and history preservation.
- Daily agenda and activity history.
- Local data persistence.

**Out of scope**
- Cloud synchronization and multi-device synchronization.
- Shared goals and collaboration.
- Social features and public profiles.
- AI-powered recommendations.
- External calendar integration.

## 3. Functional Requirements

| ID    | Requirement |
|-------|-------------|
| FR-01 | The user shall be able to create a goal with a title, optional description, and optional target date. |
| FR-02 | The user shall be able to view and edit existing goals. |
| FR-03 | The user shall be able to archive a goal without unintentionally losing its associated activity history. |
| FR-04 | The user shall be able to create an activity associated with an existing goal. |
| FR-05 | The user shall be able to assign an activity a title, scheduled date, and scheduled time. |
| FR-06 | The user shall be able to view activities scheduled for a selected day. |
| FR-07 | The user shall be able to mark a planned activity as completed. |
| FR-08 | The user shall be able to record a planned activity as missed. |
| FR-09 | The user shall be able to reschedule a planned activity to a new date and time. |
| FR-10 | The system shall preserve relevant scheduling history when an activity is rescheduled. |
| FR-11 | The user shall be able to review past activities, their recorded outcomes, and relevant scheduling history. |
| FR-12 | The system shall distinguish planned, completed, and missed activities in the interface. |
| FR-13 | The system shall persist goals, activities, outcomes, and relevant history across application restarts. |
| FR-14 | The system shall validate required fields and reject invalid input before persisting a record. |
| FR-15 | The user shall receive understandable feedback when an operation succeeds or fails. |
| FR-16 | The user shall be able to navigate between goals, the daily agenda, and activity history. |
| FR-17 | The user shall be able to delete records through an explicit action, subject to the defined data-integrity rules. |

## 4. Non-Functional Requirements

### NFR-01 — Reliability

The application must reliably persist valid changes.

**Acceptance criteria**
- Saved records remain available after the application is closed and reopened.
- Records survive a device restart unless application data is cleared or the application is uninstalled.
- Failed persistence operations must not be reported as successful.
- Related data changes must remain consistent when an operation fails.

### NFR-02 — Data Integrity

The application must maintain consistent activity states and preserve required history.

**Acceptance criteria**
- An activity cannot simultaneously have completed and missed outcomes.
- Rescheduling must not silently overwrite the previous scheduled date and time.
- Repeated operations must not create duplicate history events for a single successful action.
- Invalid state transitions must be rejected or handled according to defined business rules.

### NFR-03 — Usability

The application must make routine goal and activity management straightforward.

**Acceptance criteria**
- Goal creation requires only the mandatory fields.
- Users can record activity outcomes directly from an appropriate activity view.
- Validation errors identify the problem clearly.
- Destructive operations provide an appropriate confirmation or recovery mechanism.

### NFR-04 — Privacy

Personal planning data must remain local by default.

**Acceptance criteria**
- Goals and activity records are stored locally on the device.
- Personal planning data is not transmitted to an external service in the initial release.
- Sensitive personal data is not unnecessarily written to application logs.
- Any future synchronization feature must define its data flows, security controls, and privacy disclosures before implementation.

### NFR-05 — Security

The application must follow secure development and data-handling practices.

**Acceptance criteria**
- Input validation is applied at appropriate application and persistence boundaries.
- Database operations use safe parameter binding through the selected persistence library.
- The application requests only permissions required by its implemented features.
- Production builds do not expose secrets or sensitive personal data through debug logging.
- Any future network communication uses appropriate transport security and access controls.

### NFR-06 — Accessibility

The interface must remain usable across supported screen sizes and accessibility settings.

**Acceptance criteria**
- Interactive controls have meaningful accessible labels.
- Text supports appropriate system font scaling.
- Information is not communicated through color alone.
- Touch targets and contrast follow applicable Android accessibility guidance.
- Layouts remain usable on supported device sizes.

### NFR-07 — Performance

Common user interactions must remain responsive.

**Acceptance criteria**
- Database operations that could block the main thread execute off the UI thread.
- The daily agenda retrieves the data needed for the selected day rather than loading the entire history unnecessarily.
- Goal and activity lists remain responsive with representative datasets.
- Performance is evaluated on supported test devices, with quantitative response-time targets defined before performance verification.

### NFR-08 — Maintainability and Testability

Business rules must be independently testable and the codebase must support future enhancements.

**Acceptance criteria**
- Business logic is separated from UI presentation.
- Persistence logic is separated from screen-specific UI code.
- Activity state transitions and rescheduling rules can be tested without launching the full UI.
- Critical persistence and user workflows have appropriate automated tests.
- Code organization follows the architecture decisions documented for the project.

### NFR-09 — Compatibility

The application must operate on its declared minimum supported Android version.

**Acceptance criteria**
- The minimum supported Android SDK is defined in project configuration.
- Core workflows are verified on the minimum supported SDK and a representative newer version.
- Date and time behavior is tested against relevant time-zone changes.
- The interface remains usable across supported device configurations.

## 5. Business Rules

### BR-01 — Goal validity

A goal must have a non-empty title after trimming leading and trailing whitespace. Its target date is optional.

### BR-02 — Activity validity

An activity must have a non-empty title, a valid schedule, and an association with an existing goal.

### BR-03 — Activity outcomes

An activity may be planned, completed, or missed. Completed and missed are mutually exclusive outcomes.

The application must define how users correct an incorrectly recorded outcome.

### BR-04 — Rescheduling

Rescheduling changes an activity's current scheduled date and time. Its previous schedule must remain available in history.

The initial release permits rescheduling planned activities only. Correcting a completed or missed activity requires a separately defined workflow.

### BR-05 — Historical records

The history view must distinguish current scheduling information from previous schedules and recorded outcomes.

Archiving a goal must not automatically erase its associated historical activities.

### BR-06 — Persistence

Saved data must remain available across normal application restarts. Recovery after uninstallation, explicit data clearing, device loss, or storage failure is not guaranteed unless backup and recovery capabilities are introduced.

### BR-07 — Date and time handling

The application must define how scheduled dates, times, and time zones are represented and interpreted. Changes to device time-zone settings must not silently corrupt stored records or produce inconsistent agenda results.

## 6. Acceptance Criteria

### AC-01 — Create a goal

**Given** the user is viewing their goals,

**When** they enter a valid title and save the goal,

**Then**
1. The goal is saved and appears in the goal list.
2. The user can open the goal's details.
3. The goal remains available after restarting the application.

### AC-02 — Create and schedule an activity

**Given** an existing goal,

**When** the user creates an activity with a valid title, date, and time,

**Then**
1. The activity is associated with the selected goal.
2. The activity is saved in the planned state.
3. The activity appears in the agenda for its scheduled date.
4. The activity remains available after restarting the application.

### AC-03 — Record an activity outcome

**Given** an activity in the planned state,

**When** the user marks it completed or missed,

**Then**
1. The selected outcome is persisted.
2. The activity is distinguishable from activities with other outcomes.
3. The activity appears correctly in history.
4. The recorded outcome survives application restarts.

### AC-04 — Reschedule an activity

**Given** a planned activity with an existing scheduled date and time,

**When** the user selects and confirms a new date and time,

**Then**
1. The new schedule is persisted.
2. The previous schedule remains available in history.
3. The activity appears in the agenda for the new date.
4. The activity no longer appears as a currently scheduled commitment on the old date.
5. The rescheduling change survives application restarts.
6. The successful operation does not produce duplicate history events.

### AC-05 — Review activity history

**Given** the user has activities with different outcomes and scheduling changes,

**When** the user opens activity history,

**Then**
1. Completed and missed activities can be distinguished.
2. Previous schedules can be inspected where applicable.
3. Historical information is consistent with the current activity state.

### AC-06 — Reject invalid input

**Given** the user is creating a goal or activity,

**When** they submit missing mandatory fields or invalid values,

**Then**
1. The system rejects the invalid input.
2. The interface explains the validation problem.
3. Invalid records are not persisted.
4. The user can correct the input without unnecessarily losing other valid entries.

## 7. Assumptions and Open Decisions

The following decisions must be resolved before implementing the affected functionality:

1. **Persistence technology:** Select the local persistence solution and define its schema.
2. **History representation:** Decide whether to store scheduling revisions, immutable events, or a combination.
3. **Missed activities:** Decide whether overdue activities remain planned until the user records an outcome.
4. **Outcome correction:** Define how an incorrectly recorded outcome can be corrected.
5. **Deletion policy:** Define whether deletion is permanent, recoverable, or restricted for records with history.
6. **Time-zone policy:** Define how scheduled dates and times behave when the device time zone changes.
7. **Notifications:** Decide whether scheduled reminders belong in the initial release.
8. **Android compatibility:** Establish the minimum supported SDK and target SDK.
9. **Backup:** Decide whether device backup is supported and how personal planning data is handled.

Unresolved decisions must not be treated as implemented functionality.
