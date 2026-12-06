# Buttons in Jetpack Compose and XML

Tap targets: filled, outlined and text buttons, icon buttons and floating action buttons.

## Button

**Starts an action with one tap.** A button lets people do something: save, send, buy. Material 3 has filled, outlined and text buttons; the more important the action, the stronger the style.

**When to use**

- Filled for the one main action on a screen (Save changes).
- Outlined for a second action next to a filled one (Cancel).
- Text for the quietest actions, like links in dialogs (Learn more).

**Avoid**

- Several filled buttons on one screen; people can't tell which one matters.
- Vague labels like OK; say what happens, for example Save changes.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Button**<br>The main action on a screen. | <img src="screenshots/button-filled.png" width="240" alt="Button, Button"> | <img src="screenshots/button-filled-dark.png" width="240" alt="Button, Button"> | [`FilledButtonSample`](Buttons.kt#L32-L38)<br>XML: [`button_filled.xml`](xml/button_filled.xml) |
| **OutlinedButton**<br>A calmer button with an outline. | <img src="screenshots/button-outlined.png" width="240" alt="Button, OutlinedButton"> | <img src="screenshots/button-outlined-dark.png" width="240" alt="Button, OutlinedButton"> | [`OutlinedButtonSample`](Buttons.kt#L40-L46)<br>XML: [`button_outlined.xml`](xml/button_outlined.xml) |
| **TextButton**<br>Text only, for the least important action. | <img src="screenshots/button-text.png" width="240" alt="Button, TextButton"> | <img src="screenshots/button-text-dark.png" width="240" alt="Button, TextButton"> | [`TextButtonSample`](Buttons.kt#L48-L54)<br>XML: [`button_text.xml`](xml/button_text.xml) |
| **With icon**<br>An icon before the label. | <img src="screenshots/button-with-icon.png" width="240" alt="Button, With icon"> | <img src="screenshots/button-with-icon-dark.png" width="240" alt="Button, With icon"> | [`ButtonWithIconSample`](Buttons.kt#L56-L64)<br>XML: [`button_with_icon.xml`](xml/button_with_icon.xml) |
| **Button pair**<br>Outlined Cancel next to a filled Save. | <img src="screenshots/button-pair.png" width="240" alt="Button, Button pair"> | <img src="screenshots/button-pair-dark.png" width="240" alt="Button, Button pair"> | [`ButtonRowSample`](Buttons.kt#L66-L77)<br>XML: [`button_pair.xml`](xml/button_pair.xml) |

Official guide: [Button](https://developer.android.com/develop/ui/compose/components/button)

## IconButton

**A tappable icon without a label.** An IconButton is a small round tap target around an icon. It is good for simple actions everybody knows, like Like or Share.

**When to use**

- App bars and list rows where space is tight.
- Toggles such as a heart that fills when tapped.

**Avoid**

- Icons whose meaning is unclear; add a text label or a Button instead.
- Leaving out contentDescription; screen readers need it.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Like toggle**<br>Tap to switch between outline and filled heart. | <img src="screenshots/icon-button-like.png" width="240" alt="IconButton, Like toggle"> | <img src="screenshots/icon-button-like-dark.png" width="240" alt="IconButton, Like toggle"> | [`LikeIconButtonSample`](Buttons.kt#L79-L89)<br>XML: [`icon_button_like.xml`](xml/icon_button_like.xml) |

Official guide: [IconButton](https://developer.android.com/develop/ui/compose/components/icon-button)

## Floating action button

**The main action, floating above the screen.** A floating action button (FAB) sits above the content, usually at the bottom right, for the one action people come to the screen to do. The extended version adds a text label.

**When to use**

- One clear main action on a screen, like New note.
- Extended FAB when an icon alone would not be clear.

**Avoid**

- More than one FAB on a screen.
- Minor actions such as Settings.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **FloatingActionButton**<br>A round button with just an icon. | <img src="screenshots/fab-fab.png" width="240" alt="Floating action button, FloatingActionButton"> | <img src="screenshots/fab-fab-dark.png" width="240" alt="Floating action button, FloatingActionButton"> | [`FloatingActionButtonSample`](Buttons.kt#L91-L97)<br>XML: [`fab_basic.xml`](xml/fab_basic.xml) |
| **Extended**<br>Icon and label together. | <img src="screenshots/fab-extended.png" width="240" alt="Floating action button, Extended"> | <img src="screenshots/fab-extended-dark.png" width="240" alt="Floating action button, Extended"> | [`ExtendedFabSample`](Buttons.kt#L99-L108)<br>XML: [`fab_extended.xml`](xml/fab_extended.xml) |

Official guide: [Floating action button](https://developer.android.com/develop/ui/compose/components/fab)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
