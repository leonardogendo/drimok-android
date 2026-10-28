# Drimok — Product Brief

**Version:** 0.1  
**Status:** Initial definition  
**Platform:** Native Android

## 1. Product Overview

Drimok is a goal-planning and progress-tracking application designed to help people turn long-term intentions into structured plans, follow through on scheduled activities, and recover when life disrupts their progress.

The product emphasizes consistency, realistic planning, and the ability to adapt rather than treating missed commitments as the end of a plan.

## 2. Problem Statement

People establish long-term goals and make plans, but struggle to follow through consistently. When an activity is missed, their plans can become outdated, and resuming progress requires additional effort.

Many goal-oriented activities require sustained effort over days, weeks, or months. Without a practical way to track progress and adjust remaining commitments, users may struggle to maintain momentum toward their goals.

Drimok aims to address this problem by connecting goals, planned activities, schedules, and actual progress in one coherent workflow.

## 3. Intended Users

Drimok is intended for individuals pursuing personal or professional goals that require repeated effort over time.

Potential use cases include:

- Learning a new technical skill.
- Preparing for a professional certification.
- Following a personal development plan.
- Working toward a fitness goal.
- Completing a long-term personal project.

These represent initial target use cases rather than a validated market segmentation.

## 4. Proposed Solution

Drimok connects a user's long-term goals to planned activities and scheduled commitments. It provides a way to record what happens, identify missed activities, and review what remains to be done.

The intended experience helps users maintain visibility into their progress and make informed adjustments when their original plans no longer fit their circumstances.

### Core Product Promise

**When life disrupts a plan, Drimok helps the user decide what happens next.**

## 5. Product Vision

Help people consistently pursue their goals by turning intentions into realistic plans and making it easier to recover from missed commitments.

## 6. Core User Workflow

The initial product is organized around the following workflow:

1. **Define a goal:** Establish an objective and, where applicable, a target date.
2. **Plan activities:** Break the goal into manageable activities.
3. **Schedule commitments:** Assign activities to planned dates or times.
4. **Track progress:** Record completed activities and missed commitments.
5. **Review and adjust:** Reassess the remaining plan and determine the next appropriate actions.

This workflow establishes the product's intended behavior without prescribing the detailed implementation of individual screens or components.

## 7. Initial Release Scope — v0.1

The first release focuses on establishing a functional, local-first goal-planning and progress-tracking experience.

### Included

- Goal creation and management.
- Goal target dates, where applicable.
- Activity planning associated with goals.
- Scheduling of planned activities.
- Recording completed and missed commitments.
- Viewing progress against planned activities.
- Reviewing and adjusting remaining activities after missed commitments.
- Local persistence of core product data.

The implementation should prioritize a coherent end-to-end workflow over a large number of features.

## 8. Explicit Exclusions

The following capabilities are outside the scope of v0.1:

- AI-generated plans.
- Voice-based conversations or commands.
- Social accountability features.
- Shared goals, collaborative planning, or teams.
- Cloud synchronization across devices.
- Subscription management or payment functionality.
- Mandatory account registration or remote authentication.

These exclusions define the initial release boundary. They do not prevent future releases from introducing additional capabilities when justified by user needs and product direction.

## 9. Platform and Operating Model

### Initial Platform

Drimok will initially be developed as a native Android application using:

- **Language:** Kotlin.
- **UI framework:** Jetpack Compose.
- **Operating model:** Local-first.

### Local-First Approach

The core experience should function without requiring an account or a remote backend. Goal data, planned activities, and progress records will be stored locally on the device.

This approach reduces initial infrastructure complexity and allows the core workflow to be developed, tested, and evaluated independently of remote services.

Cloud synchronization, account management, and related infrastructure may be considered in future releases if product requirements justify them.

## 10. Product Principles

The initial product will follow these principles:

- **Consistency over perfection:** Missing an activity should not automatically invalidate the broader goal.
- **Adaptability:** Users should be able to review and adjust their remaining plans.
- **Clarity:** Goals, scheduled activities, and actual progress should be understandable.
- **User control:** Users should retain control over their goals and planning decisions.
- **Simplicity:** The initial release should prioritize essential workflows over feature breadth.
- **Local-first functionality:** Core product operations should not depend on network availability.

## 11. Assumptions and Validation

The product is based on the hypothesis that people pursuing long-term goals need a more practical way to respond when their plans are disrupted.

The initial implementation is an experiment. The problem statement and proposed solution should not be interpreted as evidence of validated market demand.

Future validation may include:

- Interviewing people who regularly pursue long-term goals.
- Understanding how they currently plan activities and track progress.
- Investigating how they respond to missed commitments.
- Evaluating whether adjusting a disrupted plan addresses a meaningful user need.
- Gathering feedback from users of the initial release.

Findings may inform subsequent product decisions and changes to scope.

## 12. Initial Success Criteria

The initial release should demonstrate that a user can:

- Create and maintain a goal.
- Associate planned activities with that goal.
- Schedule activities and record their outcomes.
- Review completed and missed commitments.
- Adjust remaining activities after a disruption.
- Close and reopen the application without losing persisted progress.
- Complete the core workflow without requiring an internet connection or account registration.

These are initial functional acceptance criteria, not claims of commercial success or validated user satisfaction.

## 13. Scope Boundary

This product brief establishes the initial product direction, intended user experience, and release boundaries.

It does not prescribe detailed screen designs, Kotlin class structures, database schemas, module boundaries, API contracts, or implementation-specific architectural decisions. Those concerns belong in the appropriate design and engineering documentation as development progresses.

## 14. Document Maintenance

This document is the authoritative product brief for Drimok's initial development scope.