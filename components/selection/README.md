# Selection in Jetpack Compose and XML

Checkboxes, switches, radio buttons and sliders for letting people choose.

## Checkbox

**Tick one or more options.** A checkbox is a small box that is either ticked or not. Each checkbox works on its own, so people can tick as many as they like.

**When to use**

- Use it for options that can be on or off, like accepting terms.
- Use several checkboxes when people may pick more than one item.

**Avoid**

- Using checkboxes when only one choice is allowed; use radio buttons.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With a label**<br>A Checkbox and a Text side by side in a Row. | <img src="screenshots/checkbox-terms.png" width="240" alt="Checkbox, With a label"> | <img src="screenshots/checkbox-terms-dark.png" width="240" alt="Checkbox, With a label"> | [`TermsCheckboxSample`](Selection.kt#L28-L36)<br>XML: [`checkbox_terms.xml`](xml/checkbox_terms.xml) |
| **Two options**<br>Each checkbox keeps its own state. | <img src="screenshots/checkbox-group.png" width="240" alt="Checkbox, Two options"> | <img src="screenshots/checkbox-group-dark.png" width="240" alt="Checkbox, Two options"> | [`TwoCheckboxesSample`](Selection.kt#L38-L53)<br>XML: [`checkbox_two.xml`](xml/checkbox_two.xml) |

Official guide: [Checkbox](https://developer.android.com/develop/ui/compose/components/checkbox)

## Switch

**Turn a setting on or off.** A switch flips a setting on or off, and the change usually takes effect straight away.

**When to use**

- Use it for settings, like dark mode or notifications.

**Avoid**

- Using it in a form that needs a Save button; a checkbox fits better there.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With a label**<br>Text on the left, Switch on the right. | <img src="screenshots/switch-label.png" width="240" alt="Switch, With a label"> | <img src="screenshots/switch-label-dark.png" width="240" alt="Switch, With a label"> | [`DarkModeSwitchSample`](Selection.kt#L55-L67)<br>XML: [`switch_dark_mode.xml`](xml/switch_dark_mode.xml) |

Official guide: [Switch](https://developer.android.com/develop/ui/compose/components/switch)

## Radio buttons

**Pick exactly one option.** Radio buttons show a short list of options where only one can be chosen at a time.

**When to use**

- Use them for two to five options that people should compare.
- Make the whole row clickable, not just the small circle.

**Avoid**

- Long lists; a dropdown menu takes less space.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Radio group**<br>One state variable holds the selected option. | <img src="screenshots/radio-button-group.png" width="240" alt="Radio buttons, Radio group"> | <img src="screenshots/radio-button-group-dark.png" width="240" alt="Radio buttons, Radio group"> | [`SizeRadioGroupSample`](Selection.kt#L69-L91)<br>XML: [`radio_sizes.xml`](xml/radio_sizes.xml) |

Official guide: [Radio buttons](https://developer.android.com/develop/ui/compose/components/radio-button)

## Slider

**Choose a value on a range.** A slider lets people drag a thumb to pick a number between a minimum and a maximum.

**When to use**

- Use it for volume, brightness and other values where roughly right is fine.
- Show the current value in a Text so people know what they picked.

**Avoid**

- Exact values like a year; a text field is easier.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With value text**<br>A Float state shown in a Text above the slider. | <img src="screenshots/slider-value.png" width="240" alt="Slider, With value text"> | <img src="screenshots/slider-value-dark.png" width="240" alt="Slider, With value text"> | [`VolumeSliderSample`](Selection.kt#L93-L101)<br>XML: [`slider_volume.xml`](xml/slider_volume.xml) |
| **With steps**<br>steps = 3 gives five stops from 1 to 5. | <img src="screenshots/slider-steps.png" width="240" alt="Slider, With steps"> | <img src="screenshots/slider-steps-dark.png" width="240" alt="Slider, With steps"> | [`StepsSliderSample`](Selection.kt#L103-L116)<br>XML: [`slider_steps.xml`](xml/slider_steps.xml) |

Official guide: [Slider](https://developer.android.com/develop/ui/compose/components/slider)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
