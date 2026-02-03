# WorldT20 Cricket Match Simulator

## Overview
This app simulates a 2-over cricket match between ICC World Cup 2019 teams. Users select two teams and play a short match, following real cricket rules and probabilities for each ball outcome.

## Tech Stack
- **Kotlin**: Main programming language
- **Jetpack Compose**: Modern UI toolkit for building native Android UI
- **Koin**: Dependency injection for ViewModels and UseCases
- **MVVM + Clean Architecture**:
  - **Data Layer**: Loads teams from a local JSON file
  - **Domain Layer**: Contains business logic and use cases (e.g., ball outcome calculation)
  - **UI Layer**: Composables, ViewModels, and immutable UI models
- **State Management**: ViewModels with StateFlow for reactive UI updates
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/) for team flags

## App Features
- **Teams List Screen**:
  - Displays all ICC World Cup 2019 teams with flags
  - User selects two teams to start a match
- **Match Centre Screen**:
  - Shows scores, wickets, overs, and flags for both teams
  - "Play Next Ball" button simulates the next ball with realistic cricket probabilities:
    - 0, 1, 2, 3, 4, 6 runs, Out, Wide, No Ball
    - 6s and wickets are rare, singles and dots are common
    - Wide/No Ball: extra run and extra ball
  - Match ends if:
    - 2 overs are completed
    - 3 wickets fall for a team
    - Second team outscores first before 2 overs
  - Winner is displayed at the end
- **Portrait Mode Lock**:
  - Match Centre screen is locked to portrait orientation
- **Error Handling**:
  - Handles JSON parsing and other exceptions gracefully

## Extensibility & Code Quality
- Modular, clean, and readable code
- Follows best practices for Compose and Clean Architecture
- Easy to add new features or teams

## How to Run
1. Clone the repo and open in Android Studio
2. Build and run on an emulator or device
3. Select teams and play a simulated match!

---
For any questions or improvements, feel free to contribute or reach out.

