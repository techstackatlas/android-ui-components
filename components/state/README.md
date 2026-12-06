# State in Jetpack Compose and XML

How a screen remembers things and changes when the user taps or types.

## Counter

**Remember a number and change it.** State is a value that can change while the app runs. When it changes, Compose draws the screen again with the new value. remember keeps the value between redraws, and mutableIntStateOf makes it something Compose watches.

**When to use**

- Any number that changes when the user taps: likes, items in a cart, steps.
- Your very first Compose state: it is the smallest example there is.

**Avoid**

- A plain var without remember: it resets on every redraw.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Plus and minus**<br>Two buttons change a remembered number. | <img src="screenshots/counter-plus-minus.png" width="240" alt="Counter, Plus and minus"> | <img src="screenshots/counter-plus-minus-dark.png" width="240" alt="Counter, Plus and minus"> | [`CounterStateSample`](State.kt#L29-L42)<br>XML: [`counter.xml`](xml/counter.xml) |

Official guide: [Counter](https://developer.android.com/develop/ui/compose/state)

## Reacting to the user

**Show, hide or echo what people do.** The screen is a picture of your state. Change the state and the picture changes. An if around a composable shows or hides it, and a text field can write its text back into state so other parts can use it.

**When to use**

- Show or hide details with a button, using an if.
- Echo typed text, like a greeting that uses the name field.
- Swap an icon or a label when something is switched on or off, like a like button.

**Avoid**

- Changing views by hand: change the state and let Compose redraw.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Show and hide**<br>An if decides whether the text is drawn. | <img src="screenshots/react-to-input-show-hide.png" width="240" alt="Reacting to the user, Show and hide"> | <img src="screenshots/react-to-input-show-hide-dark.png" width="240" alt="Reacting to the user, Show and hide"> | [`ShowHideTextSample`](State.kt#L44-L59) |
| **Echo typed text**<br>The text field and the greeting share one state. | <img src="screenshots/react-to-input-echo.png" width="240" alt="Reacting to the user, Echo typed text"> | <img src="screenshots/react-to-input-echo-dark.png" width="240" alt="Reacting to the user, Echo typed text"> | [`GreetingEchoSample`](State.kt#L61-L76) |
| **Like toggle**<br>The heart icon and its label follow a true or false state. | <img src="screenshots/react-to-input-like-toggle.png" width="240" alt="Reacting to the user, Like toggle"> | <img src="screenshots/react-to-input-like-toggle-dark.png" width="240" alt="Reacting to the user, Like toggle"> | [`LikeToggleSample`](State.kt#L78-L95) |

Official guide: [Reacting to the user](https://developer.android.com/develop/ui/compose/state)

## State hoisting

**Keep state in the parent.** State hoisting means moving the state up to the parent and passing it down. The child shows the value it is given and calls a function when something happens. That makes the child easy to reuse and to test.

**When to use**

- Two composables need the same value.
- You want a reusable component that does not decide for itself what the value is.

**Avoid**

- Hoisting everything: keep small details, like whether a menu is open, inside the component.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Stateless counter**<br>The child gets count and onIncrement; the parent owns the state. | <img src="screenshots/state-hoisting-counter.png" width="240" alt="State hoisting, Stateless counter"> | <img src="screenshots/state-hoisting-counter-dark.png" width="240" alt="State hoisting, Stateless counter"> | [`StateHoistingSample`](State.kt#L97-L109) |

Official guide: [State hoisting](https://developer.android.com/develop/ui/compose/state)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
