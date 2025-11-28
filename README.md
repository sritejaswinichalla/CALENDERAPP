# Calendar App - Enhancements

This is a Calendar Android application. I added basic integrations and code for the following features:

- Firebase Authentication (email/password)
- Firebase Firestore for syncing Todos
- Firebase Cloud Messaging (FCM) service to receive notifications
- OpenWeatherMap integration to fetch current weather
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
