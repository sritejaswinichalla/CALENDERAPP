# Calendar App - Enhancements

This repository is a partially completed Calendar Android application. I added basic integrations and sample code for the following features:

- Firebase Authentication (email/password)
- Firebase Firestore for syncing Todos
- Firebase Cloud Messaging (FCM) service to receive notifications
- OpenWeatherMap integration using Retrofit to fetch current weather
- Simple To-Do UI backed by Firestore

Important setup steps before running:

1. Add Firebase configuration
   - Create a Firebase project and download `google-services.json`.
   - Place the `google-services.json` file into the `app/` folder.

2. OpenWeatherMap API key
   - Get an API key from https://openweathermap.org/
   - Add the API key to your Gradle config. For example add to `app/build.gradle` in `defaultConfig`:

```gradle
buildConfigField "String", "OPENWEATHER_API_KEY", '"YOUR_API_KEY"'
```

Replace `YOUR_API_KEY` with the key you obtained.

3. Sync Gradle and run the app. Sign in with email/password using the Login screen, then visit the To-Do screen to add tasks.

Notes:
- The weather view currently fetches the weather for `London` as a demo. You can change it to request dynamic locations.
- FCM token handling is logged; for testing you can send messages from the Firebase Console.

Files added/changed:
- `app/build.gradle` (dependencies and google-services plugin)
- `app/src/main/AndroidManifest.xml` (permissions and FCM service)
- `FirestoreHelper.java`, `TodoActivity.java`, `TodoAdapter.java`, `TodoItem.java`
- `MyFirebaseMessagingService.java`
- `OpenWeatherClient.java`, `weather.java` (updated to use Retrofit)
- `activity_todo.xml`, `activity_login.xml`

If you want, I can:
- Implement a full sign-in flow and gate the main UI
- Add event scheduling UI and AlarmManager hooking using `AlertReceiver.java`
- Improve weather parsing and UI
