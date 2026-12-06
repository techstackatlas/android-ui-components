# Cards in Jetpack Compose and XML

Boxes that group related content, from plain cards to a profile card.

## Card styles

**Filled, elevated and outlined cards.** A card is a rounded box that groups related text, images and actions. Material 3 has three styles: filled, elevated with a shadow, and outlined with a border.

**When to use**

- Use Card for a calm, filled look.
- Use ElevatedCard when the card should stand out from the background.
- Use OutlinedCard on busy screens or when you want a light look.

**Avoid**

- Putting a card inside another card.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Card**<br>The default filled card. | <img src="screenshots/card-filled.png" width="240" alt="Card styles, Card"> | <img src="screenshots/card-filled-dark.png" width="240" alt="Card styles, Card"> | [`BasicCardSample`](Cards.kt#L27-L36)<br>XML: [`card_basic.xml`](xml/card_basic.xml) |
| **ElevatedCard**<br>A soft shadow lifts it off the screen. | <img src="screenshots/card-elevated.png" width="240" alt="Card styles, ElevatedCard"> | <img src="screenshots/card-elevated-dark.png" width="240" alt="Card styles, ElevatedCard"> | [`ElevatedCardSample`](Cards.kt#L38-L47)<br>XML: [`card_elevated.xml`](xml/card_elevated.xml) |
| **OutlinedCard**<br>A thin border instead of a fill. | <img src="screenshots/card-outlined.png" width="240" alt="Card styles, OutlinedCard"> | <img src="screenshots/card-outlined-dark.png" width="240" alt="Card styles, OutlinedCard"> | [`OutlinedCardSample`](Cards.kt#L49-L61)<br>XML: [`card_outlined.xml`](xml/card_outlined.xml) |

Official guide: [Card styles](https://developer.android.com/develop/ui/compose/components/card)

## Profile card

**Avatar, name and a button.** A profile card shows who someone is: a round avatar with their initials, a name, a short line and an action button.

**When to use**

- Use it for user profiles, contacts and authors.
- Show initials when there is no photo.

**Avoid**

- Adding many buttons; keep one clear action.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With initials**<br>A circle, a name and a Button in a Row. | <img src="screenshots/profile-card-initials.png" width="240" alt="Profile card, With initials"> | <img src="screenshots/profile-card-initials-dark.png" width="240" alt="Profile card, With initials"> | [`ProfileCardSample`](Cards.kt#L63-L81)<br>XML: [`card_profile.xml`](xml/card_profile.xml) |

Official guide: [Profile card](https://developer.android.com/develop/ui/compose/components/card)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
