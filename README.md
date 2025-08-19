# Todo App - Android Kotlin

A modern, feature-rich Android To-Do application built with Kotlin, following Material Design principles and Android best practices.

## Features

- ✅ **Add, Edit, and Delete Todos**: Full CRUD operations for managing your tasks
- 🎯 **Priority Levels**: Set High, Medium, or Low priority for each todo
- 📅 **Due Date Management**: Set due dates with quick options (Today, Tomorrow, Next Week) or custom dates
- ☑️ **Completion Tracking**: Mark todos as completed with visual feedback
- 🎨 **Modern UI**: Material Design 3 with beautiful animations and smooth interactions
- 💾 **Local Database**: Room database for persistent storage
- 📱 **Responsive Design**: Works on all Android devices (API 24+)
- 🌙 **Dark Mode Support**: Automatic theme switching based on system preferences

## Screenshots

The app features a clean, modern interface with:
- Material Design cards for each todo item
- Color-coded priority indicators
- Floating action button for adding new todos
- Intuitive edit and delete actions
- Beautiful animations and transitions

## Technical Stack

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room with LiveData
- **UI**: Material Design Components
- **Build System**: Gradle with Kotlin DSL
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)

## Project Structure

```
app/src/main/
├── java/com/example/todoapp/
│   ├── data/
│   │   ├── Todo.kt              # Data class and Priority enum
│   │   ├── TodoDao.kt           # Room DAO interface
│   │   └── TodoDatabase.kt      # Room database configuration
│   ├── repository/
│   │   └── TodoRepository.kt    # Repository pattern implementation
│   ├── viewmodel/
│   │   └── TodoViewModel.kt     # ViewModel for UI logic
│   ├── adapter/
│   │   └── TodoAdapter.kt       # RecyclerView adapter
│   └── MainActivity.kt          # Main activity with UI logic
└── res/
    ├── layout/
    │   ├── activity_main.xml    # Main activity layout
    │   ├── item_todo.xml        # Todo item layout
    │   └── dialog_add_edit_todo.xml # Add/Edit dialog layout
    ├── values/
    │   ├── colors.xml           # Color definitions
    │   ├── strings.xml          # String resources
    │   └── themes.xml           # App themes
    └── xml/
        ├── backup_rules.xml     # Backup configuration
        └── data_extraction_rules.xml # Data extraction rules
```

## Setup Instructions

### Prerequisites

- Android Studio Arctic Fox or later
- JDK 11 or later
- Android SDK API 24 or later

### Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd TodoApp
   ```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the project directory and select it

3. **Sync the project**:
   - Android Studio will automatically sync the project
   - If not, click "Sync Now" in the notification bar

4. **Run the app**:
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon) in Android Studio
   - Select your device and click "OK"

### Building from Command Line

```bash
# Build the project
./gradlew build

# Install on connected device
./gradlew installDebug

# Run tests
./gradlew test
```

## Usage

### Adding a Todo
1. Tap the floating action button (+)
2. Enter a title (required)
3. Optionally add a description
4. Select priority level (Low, Medium, High)
5. Set a due date using quick options or custom date picker
6. Tap "Save"

### Managing Todos
- **Mark as Complete**: Tap the checkbox next to a todo
- **Edit**: Tap the edit icon on any todo item
- **Delete**: Tap the delete icon and confirm
- **View Details**: Tap on any todo item to see full details

### Priority Colors
- 🔴 **High Priority**: Red indicator
- 🟡 **Medium Priority**: Orange indicator  
- 🟢 **Low Priority**: Green indicator

## Architecture

The app follows the MVVM (Model-View-ViewModel) architecture pattern:

- **Model**: `Todo` data class and Room database
- **View**: Activities, Fragments, and XML layouts
- **ViewModel**: `TodoViewModel` handling business logic
- **Repository**: `TodoRepository` as single source of truth
- **LiveData**: Reactive data binding between ViewModel and UI

## Dependencies

- **AndroidX Core**: Core Android functionality
- **Material Design**: Modern UI components
- **Room**: Local database with LiveData support
- **Lifecycle**: ViewModel and LiveData
- **RecyclerView**: Efficient list display
- **Coroutines**: Asynchronous programming
- **ConstraintLayout**: Flexible layouts

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

If you encounter any issues or have questions:
1. Check the existing issues
2. Create a new issue with detailed information
3. Include device information and Android version

---

**Built with ❤️ using Kotlin and Material Design**

