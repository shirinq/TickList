# Todo App

A simple and modern Android Todo application built with **Kotlin** and **Jetpack Compose**. The project follows **Clean Architecture** principles and uses Room for local data persistence.

## ✨ Features

- **Create Tasks:** Add new tasks with a title, description, category, priority, and due date.
- **Edit Tasks:** Update existing task information.
- **Delete Tasks:** Remove tasks from the database.
- **Task Completion:** Mark tasks as completed or active.
- **Reactive Task List:** Automatically reflect database changes in the UI.
- **Progress Tracking:** View completed tasks and overall task progress.
- **Local Persistence:** Store tasks locally using Room Database.

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Jetpack Compose | Declarative UI toolkit |
| Material 3 | UI components and design system |
| Room | Local database |
| Kotlin Coroutines | Asynchronous operations |
| Kotlin Flow | Reactive data streams |
| ViewModel | UI state management |
| Navigation Compose | Screen navigation |
| KSP | Annotation processing |

## 🏗 Architecture

The project follows **Clean Architecture** with a single-module structure.

The application is organized into three main layers:

```text
com.example.todo
│
├── data
│   ├── local
│   │   ├── TodoEntity
│   │   ├── ITodoDao
│   │   └── TodoDatabase
│   │
│   ├── mapper
│   │   └── TodoMapper
│   │
│   └── repository
│       └── TodoRepositoryImp
│
├── domain
│   ├── model
│   │   ├── Todo
│   │   ├── Category
│   │   └── Priority
│   │
│   ├── repository
│   │   └── ITodoRepository
│   │
│   └── usecase
│       ├── AddTodoUseCase
│       ├── UpdateTodoUseCase
│       ├── DeleteTodoUseCase
│       ├── GetTodosUseCase
│       ├── GetTodoUseCase
│       └── ToggleTodoCompletionUseCase
│
├── presentation
│   ├── addedit
│   ├── list
│   └── navigation
│
└── di
    └── AppContainer
```

### Architecture Flow

```text
Compose UI
    ↓
ViewModel
    ↓
Use Cases
    ↓
Repository Interface
    ↓
Repository Implementation
    ↓
Room DAO
    ↓
Room Database
```

The Domain layer contains business logic and repository contracts. The Data layer handles persistence and data mapping. The Presentation layer manages UI state and user interactions.

## 📱 Task Model

Each task contains the following information:

- ID
- Title
- Description
- Category
- Priority
- Due date
- Creation date
- Completion date
- Completion status

### Available Categories

- Personal
- Work
- Shopping
- Health
- Finance
- Education

### Priority Levels

- Low
- Medium
- High

## 🚀 Getting Started

### Prerequisites

- Android Studio
- Android SDK 36
- JDK 17
- An Android device or emulator (API 24 or higher)

### Installation

1. Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

2. Open the project in Android Studio.

3. Allow Gradle to sync and download the required dependencies.

4. Run the application on an emulator or Android device.

### Build from Command Line

On Windows:

```bash
gradlew.bat assembleDebug
```

On macOS or Linux:

```bash
./gradlew assembleDebug
```

## 📌 Project Status

The core task management functionality has been implemented, including:

- Task creation, editing, and deletion.
- Task completion and status updates.
- Reactive task list updates.
- Local database persistence.
- Progress tracking.

UI refinement and additional application polish are ongoing.

## 📄 License

This project is available for personal and educational use. Add a license file if you intend to distribute it under a specific open-source license.
