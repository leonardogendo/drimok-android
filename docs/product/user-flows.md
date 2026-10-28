# User Flows

## 1. Primary User Journey

```mermaid
flowchart TD
    A([Open Drimok]) --> B[View Today's Plan]
    B --> C{Any planned activities?}

    C -- No --> D[Create a Goal or Activity]
    D --> E[Schedule Activity]
    E --> B

    C -- Yes --> F[Select an Activity]
    F --> G{What happened?}

    G -- Completed --> H[Record Completion]
    G -- Missed --> I[Record Missed Commitment]
    G -- Reschedule --> J[Choose New Date and Time]

    H --> K[Refresh Progress]
    I --> L[Review Recovery Options]
    J --> M[Confirm Schedule Change]

    L --> K
    M --> K
    K --> B
  
```