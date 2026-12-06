# Inputs in Jetpack Compose and XML

Text boxes where people type a name, an email, a number or a password.

## Text field

**Let people type a value.** A text field lets people type text into your app. Compose has a filled TextField and an OutlinedTextField; in Views you use TextInputLayout with a TextInputEditText.

**When to use**

- Use filled on plain screens and outlined when you want a lighter look.
- Add a label so people know what to type, and a placeholder for an example.
- Use a leading icon to give the field a visual hint.

**Avoid**

- Using only a placeholder as the label, because it disappears while typing.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Filled**<br>TextField with a label and a placeholder. | <img src="screenshots/text-field-filled.png" width="240" alt="Text field, Filled"> | <img src="screenshots/text-field-filled-dark.png" width="240" alt="Text field, Filled"> | [`BasicFilledTextFieldSample`](Inputs.kt#L23-L34)<br>XML: [`text_filled.xml`](xml/text_filled.xml) |
| **Outlined**<br>OutlinedTextField draws a border around the text. | <img src="screenshots/text-field-outlined.png" width="240" alt="Text field, Outlined"> | <img src="screenshots/text-field-outlined-dark.png" width="240" alt="Text field, Outlined"> | [`BasicOutlinedTextFieldSample`](Inputs.kt#L36-L47)<br>XML: [`text_outlined.xml`](xml/text_outlined.xml) |
| **With an icon**<br>A leading icon and an email keyboard. | <img src="screenshots/text-field-icon.png" width="240" alt="Text field, With an icon"> | <img src="screenshots/text-field-icon-dark.png" width="240" alt="Text field, With an icon"> | [`EmailIconTextFieldSample`](Inputs.kt#L49-L61)<br>XML: [`text_email_icon.xml`](xml/text_email_icon.xml) |

Official guide: [Text field](https://developer.android.com/develop/ui/compose/text/user-input)

## Number field

**Open a number keyboard.** Some fields only make sense with digits, like an age or a quantity. Set the keyboard type so the phone shows a number pad.

**When to use**

- Use it for ages, amounts and other values that are only digits.
- Filter the typed text so letters never get into the state.

**Avoid**

- Using it for phone numbers or codes with spaces; those need other keyboard types.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Number keyboard**<br>KeyboardType.Number plus a digits-only filter. | <img src="screenshots/number-field-number.png" width="240" alt="Number field, Number keyboard"> | <img src="screenshots/number-field-number-dark.png" width="240" alt="Number field, Number keyboard"> | [`NumberKeyboardTextFieldSample`](Inputs.kt#L63-L74)<br>XML: [`text_number.xml`](xml/text_number.xml) |

Official guide: [Number field](https://developer.android.com/develop/ui/compose/text/user-input)

## Password field

**Hide typed text with a toggle.** A password field shows dots instead of letters. A small eye button lets people check what they typed.

**When to use**

- Use it for passwords and other secrets.
- Always add a show/hide button, because typos are hard to spot.

**Avoid**

- Hiding the text with no way to show it again.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With show/hide**<br>The eye icon swaps the visual transformation. | <img src="screenshots/password-field-toggle.png" width="240" alt="Password field, With show/hide"> | <img src="screenshots/password-field-toggle-dark.png" width="240" alt="Password field, With show/hide"> | [`PasswordToggleTextFieldSample`](Inputs.kt#L76-L97)<br>XML: [`text_password.xml`](xml/text_password.xml) |

Official guide: [Password field](https://developer.android.com/develop/ui/compose/text/user-input)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
