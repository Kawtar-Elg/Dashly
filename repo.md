# CarDashCam

A modern Android dashcam application built with Kotlin and Jetpack Compose. Record high-quality video footage while driving, manage recorded videos, and maintain secure user authentication.

## Project Information

| Property | Value |
|----------|-------|
| **Package Name** | com.example.dashcam |
| **Version** | 1.0 (versionCode: 1) |
| **Min SDK** | 24 (Android 7.0 Nougat) |
| **Target SDK** | 36 (Android 14+) |
| **Compile SDK** | 36 |
| **Language** | Kotlin 2.0.21 |
| **Build System** | Gradle (Kotlin DSL) |
| **UI Framework** | Jetpack Compose |

## Features

### User Authentication
- User registration with email and password
- Secure login with bcrypt password hashing
- Persistent session management
- Email format validation and password strength requirements

### Video Recording
- Real-time camera preview using CameraX
- HD video recording (1280x720)
- Audio recording
- Start/stop recording controls with visual feedback
- Real-time duration tracking
- Automatic storage and database integration

### Video Management
- Browse all recorded videos in chronological order
- Full-featured video playback with ExoPlayer
- Display video information (name, size, date, duration)
- Delete unwanted videos
- Thumbnail preview generation

### Video Player
- Play/pause controls
- Seek forward/backward (10 seconds)
- Progress slider with seek capability
- Fullscreen mode support
- Auto-hide controls (4 seconds of inactivity)

### User Interface
- Splash screen with app branding
- Dark theme optimized for night driving
- Material Design 3 components
- Responsive layouts
- Smooth animations and transitions

## Technology Stack

### Core Technologies
- **Kotlin** 2.0.21
- **Jetpack Compose** 1.7.6
- **Material Design 3** 1.3.1
- **Coroutines** 1.9.0

### Architecture Components
- **Room Database** 2.6.1 - Local data persistence
- **ViewModel** - UI state management
- **Navigation Compose** 2.8.5 - Screen navigation
- **Lifecycle** 2.8.7 - Lifecycle-aware components

### Media & Camera
- **CameraX** 1.4.1 - Modern camera API
  - camera-core
  - camera-camera2
  - camera-lifecycle
  - camera-video
  - camera-view
- **Media3 ExoPlayer** 1.5.0 - Video playback
- **Coil** 2.7.0 - Image loading and video frame extraction

### Security
- **Security Crypto** 1.1.0-alpha06 - Encrypted SharedPreferences
- **BCrypt** 0.10.2 - Password hashing

### Build Tools
- **Android Gradle Plugin** 8.13.2
- **KSP** 2.0.21-1.0.28 - Kotlin Symbol Processing

## Project Structure

```
DashCam/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/dashcam/
│   │   │   │   ├── data/
│   │   │   │   │   ├── dao/              # Database access objects
│   │   │   │   │   │   ├── UserDao.kt
│   │   │   │   │   │   └── VideoDao.kt
│   │   │   │   │   ├── database/         # Room database configuration
│   │   │   │   │   │   └── AppDatabase.kt
│   │   │   │   │   ├── entity/           # Data models
│   │   │   │   │   │   ├── User.kt
│   │   │   │   │   │   └── Video.kt
│   │   │   │   │   └── repository/       # Data repositories
│   │   │   │   │       ├── UserRepository.kt
│   │   │   │   │       └── VideoRepository.kt
│   │   │   │   ├── ui/
│   │   │   │   │   ├── navigation/       # Navigation graph
│   │   │   │   │   │   └── NavGraph.kt
│   │   │   │   │   ├── screen/           # Compose UI screens
│   │   │   │   │   │   ├── SplashScreen.kt
│   │   │   │   │   │   ├── LoginScreen.kt
│   │   │   │   │   │   ├── RegisterScreen.kt
│   │   │   │   │   │   ├── CameraScreen.kt
│   │   │   │   │   │   ├── VideosListScreen.kt
│   │   │   │   │   │   └── VideoPlayerScreen.kt
│   │   │   │   │   ├── theme/            # Design system
│   │   │   │   │   │   ├── Color.kt
│   │   │   │   │   │   ├── DesignSystem.kt
│   │   │   │   │   │   ├── DesignTokens.kt
│   │   │   │   │   │   ├── Shape.kt
│   │   │   │   │   │   ├── Spacing.kt
│   │   │   │   │   │   ├── Theme.kt
│   │   │   │   │   │   └── Type.kt
│   │   │   │   │   └── viewmodel/        # ViewModels
│   │   │   │   │       ├── AuthViewModel.kt
│   │   │   │   │       ├── CameraViewModel.kt
│   │   │   │   │       ├── VideosViewModel.kt
│   │   │   │   │       └── ViewModelFactory.kt
│   │   │   │   ├── util/                 # Utility classes
│   │   │   │   │   ├── FormatUtils.kt
│   │   │   │   │   ├── PasswordHasher.kt
│   │   │   │   │   └── SessionManager.kt
│   │   │   │   ├── DashCamApplication.kt
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/                      # Resources
│   │   │   └── AndroidManifest.xml
│   │   ├── test/                         # Unit tests
│   │   └── androidTest/                  # Instrumentation tests
│   ├── schemas/                          # Room database schemas
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── docs/                                 # Project documentation
│   ├── 01_PROJECT_OVERVIEW.md
│   ├── 02_FUNCTIONAL_ANALYSIS.md
│   ├── 03_TECHNICAL_ANALYSIS.md
│   ├── 04_ARCHITECTURE_REVIEW.md
│   ├── 05_UI_UX_REVIEW.md
│   ├── 06_DETECTED_PROBLEMS.md
│   ├── 07_RECOMMENDATIONS.md
│   ├── 08_FINAL_CONCLUSION.md
│   ├── ALL_FIXES_SUMMARY.md
│   └── BUILD_FIXES.md
├── gradle/
│   ├── wrapper/
│   └── libs.versions.toml                # Version catalog
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Architecture

The application follows the **MVVM (Model-View-ViewModel)** architecture pattern with clean separation of concerns:

- **Data Layer**: Room database, DAOs, Entities, Repositories
- **Domain Layer**: ViewModels for business logic and state management
- **UI Layer**: Jetpack Compose screens with Material Design 3

### Data Flow

```
UI (Composable) → ViewModel → Repository → DAO → Room Database
                      ↓
                  StateFlow/LiveData
                      ↓
                UI Updates (Recomposition)
```

## Database Schema

### Users Table
| Column | Type | Description |
|--------|------|-------------|
| id | Int | Primary key (auto-generated) |
| name | String | User's full name |
| email | String | User's email address |
| password | String | Hashed password (bcrypt) |

### Videos Table
| Column | Type | Description |
|--------|------|-------------|
| id | Int | Primary key (auto-generated) |
| fileName | String | Video file name |
| filePath | String | Full path to video file |
| fileSize | Long | File size in bytes |
| timestamp | Long | Recording timestamp (Unix epoch) |
| duration | Long | Video duration in milliseconds |

## Permissions

The app requires the following permissions:

- `CAMERA` - Access device camera for video recording
- `RECORD_AUDIO` - Record audio with video
- `READ_EXTERNAL_STORAGE` - Read media files (SDK ≤ 32)
- `WRITE_EXTERNAL_STORAGE` - Write media files (SDK ≤ 32)
- `READ_MEDIA_VIDEO` - Read video files (SDK ≥ 33)

## File Storage

- **Location**: `{ExternalFilesDir}/Movies/CarDashCam/`
- **Naming Format**: `video_yyyyMMdd_HHmmss.mp4`
- **Video Quality**: HD 1280x720

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog or later
- JDK 11 or higher
- Android SDK 36
- Gradle 8.x

### Building the Project

1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle dependencies
4. Build the project:
   ```bash
   ./gradlew build
   ```

### Running the App

1. Connect an Android device or start an emulator
2. Run the app from Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

### Building Release APK

```bash
./gradlew assembleRelease
```

The APK will be generated at: `app/build/outputs/apk/release/`

## Application Flow

```
App Launch
    ↓
Splash Screen (2.5s)
    ↓
Check Login Status
    ↓
    ├─→ Not Logged In → Login Screen
    │                      ↓
    │                   Register Screen (optional)
    │                      ↓
    └─→ Logged In ────→ Camera Screen (Main)
                           ↓
                        Videos List Screen
                           ↓
                        Video Player Screen
```

## Key Classes

### Application & Activity
- `DashCamApplication.kt` - Application class
- `MainActivity.kt` - Main activity hosting Compose UI

### ViewModels
- `AuthViewModel.kt` - Authentication and user management
- `CameraViewModel.kt` - Video recording logic
- `VideosViewModel.kt` - Video list management

### Repositories
- `UserRepository.kt` - User data operations
- `VideoRepository.kt` - Video data operations

### Utilities
- `SessionManager.kt` - User session management with encrypted storage
- `PasswordHasher.kt` - Password hashing with bcrypt
- `FormatUtils.kt` - Date, time, and file size formatting

## Development Status

### Completed Features ✅
- User authentication system with bcrypt
- Video recording with CameraX
- Video playback with ExoPlayer
- Video management (list, view, delete)
- Room database integration
- Modern UI with Material Design 3
- Encrypted session storage

### Known Issues ⚠️
Detailed in [docs/06_DETECTED_PROBLEMS.md](./docs/06_DETECTED_PROBLEMS.md)

## Future Enhancements

1. **Security**: Biometric authentication, multi-factor authentication
2. **Features**: GPS tracking, speed overlay, G-sensor detection
3. **Cloud**: Cloud backup, multi-device sync
4. **Settings**: Video quality options, storage management, loop recording
5. **Advanced**: Emergency video protection, collision detection
6. **Social**: Video sharing capabilities

## Documentation

Comprehensive project documentation is available in the `docs/` directory:
- Project overview and analysis
- Functional requirements
- Technical architecture
- UI/UX review
- Problem detection and recommendations

## License

This project is a personal/educational project.

## Target Audience

- Individual drivers seeking dashcam functionality
- Use cases: Accident documentation, road trip recording, security monitoring, evidence collection
