# Discover Perlis

An Android tourist guide app for Perlis, Malaysia, helping visitors find places to go, check practical details and get there.

## Features

- **Explore** 22 destinations, with search and category filters
- **Destination details**: attractions, ticket prices, opening hours, contacts, rules and road, facility and network conditions
- **Navigation** to any destination through Google Maps
- **Map** of all destinations with your live location (Leaflet and OpenStreetMap)
- **Saved places** for the current session
- **Alerts and weather** from Firebase Realtime Database, with vibration for high-level alerts
- **Accounts** with email and password sign-up and login

## Built with

- Java and Android SDK (min SDK 24, target SDK 35)
- Firebase Authentication and Realtime Database
- Leaflet 1.9.4 in a WebView
- Gradle (Kotlin DSL)

## Getting started

1. Clone this repository and open it in Android Studio.
2. Create a Firebase project and add an Android app with the package name `com.example.touristapp`.
3. Enable Email/Password sign-in and create a Realtime Database.
4. Replace `app/google-services.json` with your own file.
5. Update the database URL (`dbUrl`) in `AlertsActivity.java`.
6. Sync Gradle and run on a device or emulator.

### Database structure

```
alerts/
  <id>/
    title, level (HIGH | MEDIUM | LOW), description, location, date
weather/
  weather/
    <area>/            e.g. kangar, arau, padang_besar
      temp, condition  (both text)
```

## Known limitations

- Saved places are lost when the app is closed.
- Destination information is stored in the app, so changes need an app update.
- Prices and opening hours may be out of date. Check with the venue before visiting.

## Team

Developed by Group 5:

- Nur Risya Elleeza
- Muhammad Aliuddin Akmal
- Muhammad Haikal Afif
- Nor Najwa Syauqina