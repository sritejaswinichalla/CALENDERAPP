# Calendar Mobile Application - Technical Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Architecture & Tech Stack](#architecture--tech-stack)
3. [Application Flow](#application-flow)
4. [Data Flow & Backend Integration](#data-flow--backend-integration)
5. [Component Breakdown](#component-breakdown)
6. [UI/UX Design](#uiux-design)
7. [Security & Permissions](#security--permissions)
8. [Setup Instructions](#setup-instructions)
9. [Technical Highlights](#technical-highlights)

## Project Overview

### Domain
Mobile App Development - Calendar & Productivity Application

### Core Features
- **Event Scheduling** - Meeting platform integration and calendar-based navigation
- **To-Do Management** - Cloud-synchronized task management with real-time updates
- **Weather Integration** - Live weather data using OpenWeatherMap API
- **Timer/Alarm System** - Chronometer-based timing and alarm functionality
- **Push Notifications** - Firebase Cloud Messaging for task reminders
- **Holiday Features** - Special date detection with SMS integration

### Tech Stack
- **Language:** Java
- **Platform:** Android (API 21-31)
- **IDE:** Android Studio
- **Backend:** Firebase (Auth, Firestore, FCM)
- **APIs:** OpenWeatherMap
- **Networking:** Retrofit + Gson + OkHttp
- **Database:** Firebase Firestore + SQLite (legacy)

---

## Architecture & Tech Stack

### Frontend Architecture
```
MainActivity (Entry Point)
├── CalendarView (Interactive Calendar)
├── GridLayout (4 Feature Cards)
│   ├── Card 0: Schedule Meeting
│   ├── Card 1: To-Do List
│   ├── Card 2: Weather Report
│   └── Card 3: Timer/Alarm
└── Animation System (Bounce, Fade, Scale)
```

### Backend Architecture
```
Firebase Services
├── Authentication (Email/Password)
├── Firestore Database (Real-time sync)
└── Cloud Messaging (Push notifications)

External APIs
└── OpenWeatherMap (Weather data)
```

### Dependency Structure
```gradle
// Core Android
androidx.appcompat:appcompat:1.3.1
com.google.android.material:material:1.4.0
androidx.recyclerview:recyclerview:1.2.1

// Networking
com.squareup.retrofit2:retrofit:2.9.0
com.squareup.retrofit2:converter-gson:2.9.0
com.squareup.okhttp3:logging-interceptor:4.9.3

// Firebase
com.google.firebase:firebase-auth:21.1.0
com.google.firebase:firebase-firestore:24.7.1
com.google.firebase:firebase-messaging:23.2.0
```

---

## Application Flow

### 1. App Launch Sequence
```
App Launch → MainActivity.onCreate()
├── Load UI Components (Calendar, Cards, Grid)
├── Set Animation Listeners
├── Configure Calendar Date Listener
└── Set Card Click Handlers
```

### 2. User Navigation Flow
```
MainActivity (Home Screen)
├── Card 0 Click → schedule.java (Meeting Platforms)
├── Card 1 Click → TodoActivity.java (Cloud To-Do List)
├── Card 2 Click → weather.java (Weather Report)
├── Card 3 Click → clock.java → timer.java/alarm.java
├── Calendar Date Selection
│   ├── Dec 25 → Christime.java → christmas.java (SMS)
│   └── Jan 1 → newtime.java → newyear.java (SMS)
└── Special Features
    ├── LoginActivity.java (Firebase Auth)
    └── MyFirebaseMessagingService.java (Notifications)
```

### 3. Feature-Specific Flows

#### To-Do List Flow
```
TodoActivity Launch
├── Check Authentication Status
│   ├── If Not Authenticated → Show "Please sign in" → finish()
│   └── If Authenticated → Continue
├── Initialize Components
│   ├── RecyclerView + TodoAdapter
│   ├── EditText + Add Button
│   └── FirestoreHelper
├── Start Real-time Listening
│   └── helper.listenTodos() → Update UI automatically
├── User Actions
│   ├── Add Todo → helper.addTodo() → Firestore → Real-time update
│   └── Delete Todo → helper.deleteTodo() → Firestore → Real-time update
```

#### Weather Report Flow
```
weather.java Launch
├── Initialize UI Components
├── User Clicks "Show Weather Report"
├── fetchWeather("London") called
├── Check API Key Availability
│   ├── If Missing → Show Error Toast
│   └── If Present → Continue
├── Create Retrofit Instance
├── Make API Call to OpenWeatherMap
├── Handle Response
│   ├── Success → Display JSON in TextView
│   └── Failure → Show Error Toast
```

#### Authentication Flow
```
LoginActivity Launch
├── User Enters Email/Password
├── Click "Sign in / Register"
├── Try Firebase Sign In
│   ├── Success → setResult(RESULT_OK) → finish()
│   └── Failure → Try Registration
│       ├── Success → setResult(RESULT_OK) → finish()
│       └── Failure → Show Error Message
```

#### Meeting Schedule Flow
```
schedule.java Launch
├── Display Meeting Platform Options
├── User Clicks Platform Button
│   ├── Zoom → Open "https://zoom.us/signin"
│   ├── Google Meet → Open "https://meet.google.com/?pli=1"
│   └── Teams → Open Microsoft Teams login
└── Launch External Browser/App
```

---

## Data Flow & Backend Integration

### Firebase Authentication Flow
```
User Input (Email/Password)
↓
LoginActivity.onSignInClicked()
↓
FirebaseAuth.signInWithEmailAndPassword()
├── Success → Store User Session → Access TodoActivity
└── Failure → FirebaseAuth.createUserWithEmailAndPassword()
    ├── Success → Store User Session → Access TodoActivity
    └── Failure → Display Error Message
```

### Firestore Data Synchronization
```
Firestore Structure:
/users/{userId}/todos/{todoId}
  ├── title: string
  ├── done: boolean
  └── id: string (UUID)

Data Flow:
TodoActivity ↔ FirestoreHelper ↔ Firebase Firestore
├── addTodo() → Set document → Real-time listener update
├── listenTodos() → Snapshot listener → UI update
└── deleteTodo() → Delete document → Real-time listener update
```

### OpenWeatherMap Integration
```
API Endpoint: https://api.openweathermap.org/data/2.5/weather
Parameters: ?q={city}&appid={API_KEY}&units=metric

Flow:
weather.java → OpenWeatherClient (Retrofit Interface) 
→ OpenWeatherMap API → JSON Response → Display in UI

Error Handling:
├── Network Error → Show "Network error" toast
├── API Error → Show "Weather fetch failed" toast
└── Missing API Key → Show "API key not set" toast
```

### Push Notification Flow
```
FCM Message Received
↓
MyFirebaseMessagingService.onMessageReceived()
↓
Extract Title/Body from RemoteMessage
↓
showNotification() → Create NotificationChannel (Android O+)
↓
Build Notification → NotificationManager.notify()
↓
User Sees Notification → Tapping opens MainActivity
```

---

## Component Breakdown

### Core Activities (11 Total)

| Activity | Purpose | Key Features |
|----------|---------|--------------|
| `MainActivity` | Home screen & navigation hub | Calendar, 4 feature cards, animations |
| `TodoActivity` | **NEW** Cloud-synced todo management | Firestore integration, real-time sync |
| `LoginActivity` | **NEW** Firebase authentication | Email/password auth, auto-registration |
| `weather` | **ENHANCED** Live weather data | OpenWeatherMap API, Retrofit networking |
| `schedule` | Meeting platform integration | External link launching |
| `timer` | Chronometer functionality | Start/pause/reset timer |
| `alarm` | Alarm setting interface | Time picker, alarm scheduling |
| `clock` | Timer/alarm selector | Navigation to timer/alarm |
| `christmas` | Holiday SMS sending | Christmas-themed SMS interface |
| `newyear` | New Year SMS sending | New Year-themed SMS interface |
| `Christime/newtime` | Holiday splash screens | Auto-redirect to SMS activities |

### Helper & Utility Classes

| Class | Purpose | Key Methods |
|-------|---------|-------------|
| `FirestoreHelper` | **NEW** Centralized Firestore operations | `addTodo()`, `listenTodos()`, `deleteTodo()` |
| `TodoItem` | **NEW** Todo data model | Constructor, Firestore serialization |
| `TodoAdapter` | **NEW** RecyclerView adapter | ViewHolder pattern, click handling |
| `OpenWeatherClient` | **NEW** Retrofit API interface | `getCurrentWeather()` endpoint |
| `MyFirebaseMessagingService` | **NEW** FCM message handling | `onMessageReceived()`, `onNewToken()` |
| `TaskDbHelper` | Legacy SQLite database helper | Local storage (deprecated) |
| `AlertReceiver` | Alarm broadcast receiver | Alarm notification handling |

### Data Models

```java
// TodoItem.java - Cloud-synced todo model
public class TodoItem {
    public String id;        // UUID for Firestore document ID
    public String title;     // Todo text content
    public boolean done;     // Completion status
}

// TaskContract.java - Legacy SQLite schema
public class TaskContract {
    public static final String TABLE = "tasks";
    public static final String COL_TASK_TITLE = "title";
}
```

---

## UI/UX Design

### Layout Structure

#### MainActivity Layout
```xml
ScrollView
└── LinearLayout (Vertical)
    ├── TextView ("Welcome!!")
    ├── CalendarView (Custom styled)
    ├── TextView ("Personalization" header)
    └── GridLayout (2x2 cards)
        ├── CardView 0 (Schedule Meeting)
        ├── CardView 1 (To-Do List)
        ├── CardView 2 (Weather)
        └── CardView 3 (Timer)
```

#### TodoActivity Layout
```xml
LinearLayout (Vertical)
├── EditText (New task input)
├── Button ("Add")
└── RecyclerView (Todo list)
    └── item_todo.xml (Per-item layout)
        ├── TextView (Task title)
        └── Button ("Done" - Delete)
```

### Animation System
Located in `/res/anim/`:
- `bounce.xml` - Card tap feedback
- `fadein.xml` / `fadeout.xml` - Transition effects
- `zoomin.xml` / `zoomout.xml` - Scale animations
- `rotate.xml` - Rotation effects
- `lefttoright.xml` / `righttoleft.xml` - Slide transitions

### Color Scheme
```xml
<!-- Primary colors -->
<color name="purple_500">#FF6200EE</color>
<color name="teal_200">#FF03DAC5</color>

<!-- Feature-specific colors -->
<color name="todo">#99FFCC</color>
<color name="weather">#CCFFFF</color>
<color name="timer">#FFFFCC</color>
<color name="meet">#534666</color>
```

### Material Design Elements
- CardView with elevation and corner radius
- Material color palette
- Responsive touch feedback
- Consistent typography scaling
- Vector drawable icons

---

## Security & Permissions

### Required Permissions
```xml
<!-- Network access for API calls -->
<uses-permission android:name="android.permission.INTERNET" />

<!-- Alarm persistence across reboots -->
<uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />

<!-- SMS functionality for holiday features -->
<uses-permission android:name="android.permission.SEND_SMS" />
<uses-permission android:name="android.permission.READ_SMS" />
```

### Firebase Security
- **Authentication:** Secure email/password authentication
- **Firestore Rules:** User-specific data isolation (`/users/{userId}/`)
- **API Keys:** Stored in BuildConfig, not in source code
- **FCM Tokens:** Automatically managed by Firebase SDK

### Data Privacy
- **Local Storage:** Minimal local data, primarily cloud-based
- **User Data:** Stored in user-specific Firestore collections
- **API Keys:** Build-time configuration, not runtime exposure
- **SMS Permissions:** Requested at runtime for holiday features

---

## Setup Instructions

### Prerequisites
1. **Android Studio** - Latest stable version
2. **Firebase Project** - Console access
3. **OpenWeatherMap Account** - API key

### Firebase Setup
1. Create Firebase project at https://console.firebase.google.com
2. Enable Authentication (Email/Password provider)
3. Enable Firestore Database
4. Enable Cloud Messaging
5. Download `google-services.json`
6. Place in `app/` folder (same level as `build.gradle`)

### API Configuration
Add to `app/build.gradle` in `android.defaultConfig`:
```gradle
buildConfigField "String", "OPENWEATHER_API_KEY", "\"YOUR_API_KEY_HERE\""
```

### Build & Run
```bash
# Clone/download project
cd CalenderApp

# Sync Gradle dependencies
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

### Testing Features
1. **Authentication:** Create account in LoginActivity
2. **Todos:** Add/delete tasks, observe real-time sync
3. **Weather:** Tap weather card, see London weather data
4. **Notifications:** Send test FCM from Firebase Console
5. **Calendar:** Select Dec 25 or Jan 1 for holiday features

---

## Technical Highlights

### Modern Android Development Practices

#### Architecture Patterns
- **Single Activity Architecture** - Feature-based activity separation
- **Helper Classes** - Centralized logic (FirestoreHelper, etc.)
- **Model-View Pattern** - Clear data model separation
- **Interface-based Design** - TodoAdapter.OnItemAction callback

#### Asynchronous Programming
```java
// Firebase Firestore - Real-time listeners
helper.listenTodos(userId, (value, error) -> {
    // Handle real-time updates
    runOnUiThread(() -> adapter.setItems(items));
});

// Retrofit - Callback-based networking
call.enqueue(new Callback<Object>() {
    @Override
    public void onResponse(Call<Object> call, Response<Object> response) {
        // Handle success
    }
    
    @Override
    public void onFailure(Call<Object> call, Throwable t) {
        // Handle network error
    }
});
```

#### Error Handling Strategy
- **Network Errors:** User-friendly toast messages
- **Authentication Errors:** Fallback to registration
- **Firestore Errors:** Logged with retry capability
- **API Key Missing:** Clear setup instructions

### Performance Optimizations

#### RecyclerView Implementation
```java
// Efficient ViewHolder pattern
static class ViewHolder extends RecyclerView.ViewHolder {
    TextView title;
    Button delete;
    
    ViewHolder(@NonNull View itemView) {
        super(itemView);
        title = itemView.findViewById(R.id.task_title);
        delete = itemView.findViewById(R.id.task_delete);
    }
}
```

#### Memory Management
- Proper Activity lifecycle handling
- Firebase listener cleanup (automatic with Firestore)
- Minimal object creation in adapters
- Efficient bitmap handling for drawables

#### Network Optimization
- Retrofit connection pooling
- Gson parsing for minimal memory footprint
- OkHttp logging for debugging (removable in production)
- Request/response caching capability

### Scalability Considerations

#### Backend Scalability
- **Firebase Firestore:** Auto-scaling NoSQL database
- **Firebase Auth:** Millions of users supported
- **FCM:** Global push notification delivery
- **Modular Architecture:** Easy feature addition

#### Code Scalability
```java
// Extensible helper pattern
public class FirestoreHelper {
    // Easy to add new collections/operations
    public void addEvent(String userId, Event event) { /* ... */ }
    public void addReminder(String userId, Reminder reminder) { /* ... */ }
}
```

#### Future Enhancement Ready
- User profile management
- Event scheduling with AlarmManager integration
- Enhanced weather UI with icons and detailed info
- Offline synchronization capability
- Location-based weather detection

### Code Quality Features

#### Documentation Standards
```java
/**
 * Simple helper to perform Firestore operations for todos and events.
 * This keeps Firestore usage centralized and easy to understand.
 */
public class FirestoreHelper {
    // Adds a todo item to the user's todos collection
    public void addTodo(String userId, TodoItem todo, 
                       OnSuccessListener<Void> onSuccess, 
                       OnFailureListener onFailure) {
        // Implementation with clear error handling
    }
}
```

#### Consistent Naming Conventions
- Activities: `PascalCase` (MainActivity, TodoActivity)
- Methods: `camelCase` (addTodo, fetchWeather)
- Variables: `camelCase` (userId, apiKey)
- Constants: `UPPER_SNAKE_CASE` (BASE_URL, CHANNEL_ID)

#### Error Recovery Mechanisms
- Authentication fallback (sign-in → registration)
- Network retry capability
- Graceful degradation (offline mode ready)
- User feedback for all operations

---

## Interview Discussion Points

### Technical Challenges Overcome
1. **Legacy Integration** - Added modern Firebase features without breaking existing SQLite functionality
2. **Real-time Synchronization** - Implemented Firestore listeners for live data updates
3. **Multi-API Integration** - Coordinated Firebase, OpenWeatherMap, and SMS services
4. **State Management** - Proper activity lifecycle and authentication state handling

### Design Decisions Justification
1. **Firebase over Parse/AWS** - Better Android integration and real-time capabilities
2. **Retrofit over HttpURLConnection** - Modern, maintainable networking code
3. **RecyclerView over ListView** - Better performance and animation support
4. **Firestore over Realtime Database** - Better querying and offline support

### Performance Optimizations Implemented
1. **Real-time listeners** instead of polling for todo updates
2. **ViewHolder pattern** for efficient RecyclerView scrolling
3. **Connection pooling** via OkHttp for network efficiency
4. **Vector drawables** for scalable icons

### Security Measures Implemented
1. **User-specific Firestore rules** prevent data leakage
2. **Build-time API key injection** prevents exposure
3. **Firebase Auth token management** for secure API access
4. **Permission-based SMS features** with runtime requests

This documentation provides a complete technical overview of the Calendar Mobile Application, covering architecture, implementation details, and development best practices suitable for technical interviews and project documentation.