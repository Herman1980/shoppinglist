# Shopping List — Android App

A simple Android shopping list app built with Kotlin, Jetpack Compose, and Room. Add items with a quantity and category, check them off as you buy them, and delete them. Your list persists across app restarts.

## Features

- ✅ Add items with **name**, **quantity**, and **category**
- 🛒 Tap the checkbox to mark items as bought (strikethrough + dimmed)
- 🗑️ Delete individual items with the trash icon
- 🧹 "Clear bought" button removes all completed items at once
- 💾 List persists across app restarts (Room database)
- 🏷️ 10 built-in categories: Produce, Dairy, Meat, Bakery, Pantry, Frozen, Beverages, Snacks, Household, Other
- 📱 Material 3 design, responsive layout

## Project layout

```
ShoppingList/
├── build.gradle.kts          # project-level
├── settings.gradle.kts
├── gradle.properties
└── app/
    ├── build.gradle.kts      # app-level (dependencies, SDK)
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/example/shoppinglist/
        │   ├── MainActivity.kt
        │   ├── ShoppingApp.kt           # Application class
        │   ├── data/
        │   │   ├── ShoppingItem.kt      # Room entity
        │   │   ├── ShoppingDao.kt       # DAO with Flow
        │   │   └── ShoppingDatabase.kt  # Room DB
        │   └── ui/
        │       ├── ShoppingViewModel.kt
        │       └── ShoppingScreen.kt    # Compose UI
        └── res/values/                  # strings, colors, theme
```

## How to build & run

### Option 1 — Android Studio (easiest)

1. Install **[Android Studio](https://developer.android.com/studio)** (any recent version).
2. Open Android Studio → **File → Open** → select the `ShoppingList` folder.
3. Wait for Gradle sync to finish (it'll download Compose & Room dependencies).
4. Plug in your Android phone (USB debugging on) or start an emulator.
5. Click the green ▶ **Run** button.

### Option 2 — Command line

```bash
cd ShoppingList

# Generate the Gradle wrapper (one-time, after creating the project in Android Studio,
# or run: gradle wrapper --gradle-version 8.7)

./gradlew assembleDebug          # builds app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug           # builds + installs to connected device
```

## Requirements

- **Android Studio** Hedgehog (2023.1) or newer
- **JDK 17**
- **Android SDK 34** (compileSdk)
- **Min Android version**: 7.0 (API 24)

## How persistence works

Each item is a row in the `shopping_items` table:

| Column      | Type    | Notes                              |
|-------------|---------|------------------------------------|
| `id`        | INTEGER | Primary key, auto-generated        |
| `name`      | TEXT    | Item name                          |
| `quantity`  | INTEGER | Defaults to 1                      |
| `category`  | TEXT    | Defaults to "Other"                |
| `isBought`  | INTEGER | 0/1, used for sort and toggle      |

Room exposes the table via a `Flow<List<ShoppingItem>>`, so the UI updates automatically when items change.

## Customizing

- **Add more categories**: edit `DEFAULT_CATEGORIES` in `ShoppingScreen.kt`.
- **Change colors/theme**: swap the Material 3 theme in `MainActivity.kt` or define a custom `ColorScheme`.
- **Add item editing**: add an `edit(item)` function to `ShoppingDao.kt` + UI button.