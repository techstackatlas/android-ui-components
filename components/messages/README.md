# Messages and progress in Jetpack Compose and XML

Dialogs, snackbars and progress indicators that tell people what is going on.

## Alert dialog

**Ask a question that needs an answer.** An alert dialog pops up over the screen and asks the user to decide something. It has a title, a short message and one or two buttons. Nothing else can be tapped until the user answers.

**When to use**

- Ask before something that cannot be undone, like deleting a photo.
- Ask whether to save changes before leaving a screen.

**Avoid**

- Simple news such as Photo saved: use a snackbar instead.
- Buttons called OK and Cancel: say what really happens, like Save or Discard.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Save changes**<br>Title, message and two text buttons. | <img src="screenshots/alert-dialog-save-changes.png" width="240" alt="Alert dialog, Save changes"> | <img src="screenshots/alert-dialog-save-changes-dark.png" width="240" alt="Alert dialog, Save changes"> | [`SaveChangesDialogSample`](Messages.kt#L26-L39) |
| **With icon**<br>An icon above the title shows what the question is about. | <img src="screenshots/alert-dialog-delete-icon.png" width="240" alt="Alert dialog, With icon"> | <img src="screenshots/alert-dialog-delete-icon-dark.png" width="240" alt="Alert dialog, With icon"> | [`DeleteIconDialogSample`](Messages.kt#L41-L55) |

Official guide: [Alert dialog](https://developer.android.com/develop/ui/compose/components/dialog)

## Snackbar

**A short message at the bottom.** A snackbar shows a quick message at the bottom of the screen and goes away by itself. It can have one action button, like Undo. The Snackbar composable is the message itself; a SnackbarHost shows it for you.

**When to use**

- Tell people that something worked, like Photo saved to gallery.
- Offer Undo right after a delete.

**Avoid**

- Important questions: the snackbar disappears, so use a dialog.
- Long messages: keep it to one short line.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With action**<br>The action button sits on the right. | <img src="screenshots/snackbar-with-action.png" width="240" alt="Snackbar, With action"> | <img src="screenshots/snackbar-with-action-dark.png" width="240" alt="Snackbar, With action"> | [`SnackbarWithActionSample`](Messages.kt#L57-L66) |
| **Message only**<br>Just a short line of text. | <img src="screenshots/snackbar-simple.png" width="240" alt="Snackbar, Message only"> | <img src="screenshots/snackbar-simple-dark.png" width="240" alt="Snackbar, Message only"> | [`SimpleSnackbarSample`](Messages.kt#L68-L74) |

Official guide: [Snackbar](https://developer.android.com/develop/ui/compose/components/snackbar)

## Progress indicator

**Show that something is loading.** A progress indicator tells people that the app is working. Use a fixed progress value when you know how far along it is, and no value when you do not. It comes as a circle or as a bar.

**When to use**

- Use a bar for downloads and uploads where you know the percentage.
- Use the version without a value for loading a list when you cannot tell how long it takes.

**Avoid**

- Spinners that never end: show an error if loading fails.
- Showing both a circle and a bar for the same task.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Circular**<br>A circle filled to 70 percent. | <img src="screenshots/progress-indicator-circular.png" width="240" alt="Progress indicator, Circular"> | <img src="screenshots/progress-indicator-circular-dark.png" width="240" alt="Progress indicator, Circular"> | [`CircularProgressSample`](Messages.kt#L76-L86)<br>XML: [`progress_circular.xml`](xml/progress_circular.xml) |
| **Linear**<br>A bar filled to 40 percent. | <img src="screenshots/progress-indicator-linear.png" width="240" alt="Progress indicator, Linear"> | <img src="screenshots/progress-indicator-linear-dark.png" width="240" alt="Progress indicator, Linear"> | [`LinearProgressSample`](Messages.kt#L88-L98)<br>XML: [`progress_linear.xml`](xml/progress_linear.xml) |
| **Indeterminate**<br>No value: the bar keeps moving. | <img src="screenshots/progress-indicator-indeterminate.png" width="240" alt="Progress indicator, Indeterminate"> | <img src="screenshots/progress-indicator-indeterminate-dark.png" width="240" alt="Progress indicator, Indeterminate"> | [`LoadingProgressSample`](Messages.kt#L100-L110)<br>XML: [`progress_indeterminate.xml`](xml/progress_indeterminate.xml) |

Official guide: [Progress indicator](https://developer.android.com/develop/ui/compose/components/progress)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
