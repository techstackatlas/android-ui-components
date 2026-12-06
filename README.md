<div align="center">

<a href="https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes&utm_source=github&utm_medium=readme&utm_campaign=android-ui-components"><img src="docs/app-icon.png" width="112" alt="Learn Studio Codes for Android app icon"></a>

# Android UI Components for Beginners

**64 beginner-friendly Android UI examples in Jetpack Compose and XML, each with its real screenshot, light and dark.**
Text, images, layouts, buttons, text fields, lists, cards, app bars, dialogs and state — the basics of every Android app.

![Kotlin](https://img.shields.io/badge/Kotlin-2.4-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.09-4285F4?logo=jetpackcompose&logoColor=white)
![XML layouts](https://img.shields.io/badge/XML-Views-E53935)
![Material 3](https://img.shields.io/badge/Material%203-1.4-E53935)
![License](https://img.shields.io/badge/License-Apache%202.0-blue)

<a href="https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes&utm_source=github&utm_medium=readme&utm_campaign=android-ui-components"><img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" height="72" alt="Get it on Google Play"></a>

</div>

![Android UI components in Jetpack Compose: buttons, profile card, navigation bar, dialog, text field, radio buttons](docs/showcase.png)

## What's inside

- **10 categories, 34 components, 64 designs** made for your first Android apps.
- **Compose and XML side by side.** Most designs come with the same layout in XML (Views), so you can compare the two
  ways of building Android UI.
- **Real screenshots.** Each picture is drawn by that exact code on an Android phone, in light and dark theme.
- **When to use what.** Each component says what it's for, when to use it, when not to, and links the official guide.
- **Beginner projects.** A tip calculator, a profile card and a to-do list, step by step.
- **Android Studio tour.** Your first project, the editor and Preview, the emulator, Logcat, resources and the shortcuts
  that make Android Studio feel easy.

## Learn it in the app

This repository is the sample project behind the **UI Kit** in
[**Learn Studio Codes for Android**](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes&utm_source=github&utm_medium=readme&utm_campaign=android-ui-components) by TechStack Atlas: an Android course for beginners with 106 lessons,
real projects and a certificate. In the app you can browse every component, switch between the picture, the Compose
code, the XML layout and the guide, and copy the code in one tap.

<a href="https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes&utm_source=github&utm_medium=readme&utm_campaign=android-ui-components"><img src="docs/feature-graphic.png" alt="Learn Studio Codes for Android: build Android apps from zero" width="720"></a>

## Catalog

<!-- catalog:start -->
| Category | Components | Samples |
|---|---|---|
| [Text and images](components/text-and-images) | Text, Icon, Image, Avatar | 8 |
| [Layouts](components/layouts) | Column, Row, Box, Weight, Spacing | 9 |
| [Buttons](components/buttons) | Button, IconButton, Floating action button | 8 |
| [Inputs](components/inputs) | Text field, Number field, Password field | 5 |
| [Selection](components/selection) | Checkbox, Switch, Radio buttons, Slider | 6 |
| [Lists](components/lists) | Simple list, List row, Horizontal list, Grid | 7 |
| [Cards](components/cards) | Card styles, Profile card | 4 |
| [App structure](components/app-structure) | Scaffold with top bar and FAB, Top app bar, Bottom navigation bar | 5 |
| [Messages and progress](components/messages) | Alert dialog, Snackbar, Progress indicator | 7 |
| [State](components/state) | Counter, Reacting to the user, State hoisting | 5 |

**Android Studio guide:** [Your first project](guide/first-steps.toml) · [The editor and Preview](guide/editor.toml) · [Run your app](guide/run-and-emulator.toml) · [Find and fix bugs](guide/find-bugs.toml) · [Texts, icons and colours](guide/resources.toml) · [Shortcuts for beginners](guide/shortcuts.toml)

**Projects:** [Tip calculator](projects/tip-calculator) · [Profile card](projects/profile-card) · [To-do list](projects/todo-list)
<!-- catalog:end -->

![Beginner projects: a tip calculator, a profile card and a to-do list in Jetpack Compose](docs/projects.png)

## Run it

1. Open the folder in a recent Android Studio and let Gradle sync.
2. Open any Kotlin file in `components/` and click **Split** to see its previews, or run the **app** configuration to
   browse every sample on a phone or emulator.
3. Copy a sample into your own project. The XML layouts in `components/<category>/xml/` go in your app's
   `res/layout/` folder; they use Material Components, which new Android Studio projects already include.

Requirements: JDK 17, Android SDK 37. The samples work on Android 7.0 (API 24) and newer.

## How it's built

| Path | What it is |
|---|---|
| `components/<category>/` | The Compose samples (`*.kt`) and `catalog.toml`: what each component is for and when to use it |
| `components/<category>/xml/` | The same designs as XML layouts with Views |
| `components/<category>/screenshots/` | Pictures rendered on a device, light and dark |
| `projects/<project>/` | Beginner projects: full screens built from the components |
| `guide/` | The Android Studio tour |
| `app/` | A small app that shows every sample, and the test that renders the screenshots |
| `tool/catalog.py` | Checks the catalog, writes the READMEs and renders the screenshots |
| `tool/readme_graphics.py` | Draws the README pictures from the real screenshots |

Want to add a sample? See [CONTRIBUTING.md](CONTRIBUTING.md).

## Keywords

Android UI components · Jetpack Compose for beginners · Android XML layouts · Compose vs XML · Material 3 examples ·
Kotlin Android tutorial · LinearLayout · ConstraintLayout · RecyclerView · LazyColumn · TextField · Button · Android
Studio for beginners

## License

Apache License 2.0 — see [LICENSE](LICENSE). The app icon and graphics in `docs/` are © TechStack Atlas and are not
covered by the license.
