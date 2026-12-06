# Text and images in Jetpack Compose and XML

Show words, icons, pictures and round avatars on screen.

## Text

**Shows words on the screen.** Text draws a string. Use the styles from MaterialTheme.typography so your app has a clear, consistent look.

**When to use**

- Titles, body copy and small labels: pick a style such as headlineMedium or bodyMedium.
- Highlighting a word or message with bold or a theme colour.
- Long text in a list or card: limit the lines with maxLines and add an ellipsis.

**Avoid**

- Setting fontSize in sp everywhere; theme styles keep sizes consistent.
- Hard-coded colours; theme colours also work in dark mode.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Typography styles**<br>Headline, title, body and label styles. | <img src="screenshots/text-styles.png" width="240" alt="Text, Typography styles"> | <img src="screenshots/text-styles-dark.png" width="240" alt="Text, Typography styles"> | [`TypographyStylesSample`](TextAndImages.kt#L33-L45)<br>XML: [`text_styles.xml`](xml/text_styles.xml) |
| **Bold and colour**<br>Weight and theme colours add emphasis. | <img src="screenshots/text-bold-colour.png" width="240" alt="Text, Bold and colour"> | <img src="screenshots/text-bold-colour-dark.png" width="240" alt="Text, Bold and colour"> | [`BoldColourTextSample`](TextAndImages.kt#L47-L59)<br>XML: [`text_bold_colour.xml`](xml/text_bold_colour.xml) |
| **Max lines**<br>Cut long text after two lines with ... | <img src="screenshots/text-ellipsis.png" width="240" alt="Text, Max lines"> | <img src="screenshots/text-ellipsis-dark.png" width="240" alt="Text, Max lines"> | [`EllipsisTextSample`](TextAndImages.kt#L61-L71)<br>XML: [`text_ellipsis.xml`](xml/text_ellipsis.xml) |

Official guide: [Text](https://developer.android.com/develop/ui/compose/text/style-text)

## Icon

**A small Material symbol.** Icon draws a vector symbol, such as the ones in Icons.Filled. You can change its colour with tint and its size with a modifier.

**When to use**

- Next to a label to make its meaning quicker to spot.
- Inside buttons, app bars and list items.

**Avoid**

- Icons with no label when their meaning is unclear.
- Forgetting contentDescription when the icon is the only clue for screen readers.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Material icons**<br>Pick icons from Icons.Filled. | <img src="screenshots/icon-basic.png" width="240" alt="Icon, Material icons"> | <img src="screenshots/icon-basic-dark.png" width="240" alt="Icon, Material icons"> | [`MaterialIconsSample`](TextAndImages.kt#L73-L81)<br>XML: [`icon_basic.xml`](xml/icon_basic.xml) |
| **Tint and size**<br>tint sets the colour, size sets the width and height. | <img src="screenshots/icon-tint-size.png" width="240" alt="Icon, Tint and size"> | <img src="screenshots/icon-tint-size-dark.png" width="240" alt="Icon, Tint and size"> | [`TintedIconSample`](TextAndImages.kt#L83-L104)<br>XML: [`icon_tint_size.xml`](xml/icon_tint_size.xml) |

Official guide: [Icon](https://developer.android.com/develop/ui/compose/graphics/images/material)

## Image

**Shows a picture or vector.** Image draws a picture. In this sample it draws a vector icon inside a rounded, coloured square, which is a good placeholder until you have a real photo.

**When to use**

- Showing a drawable, a vector or a photo on the screen.
- A placeholder while the real picture is not ready.

**Avoid**

- Large photos without a size limit; they slow down the screen.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Vector placeholder**<br>A vector on a rounded coloured square. | <img src="screenshots/image-vector.png" width="240" alt="Image, Vector placeholder"> | <img src="screenshots/image-vector-dark.png" width="240" alt="Image, Vector placeholder"> | [`VectorImageSample`](TextAndImages.kt#L106-L120)<br>XML: [`image_vector.xml`](xml/image_vector.xml) |

Official guide: [Image](https://developer.android.com/develop/ui/compose/graphics/images/loading)

## Avatar

**A round picture of a person.** An avatar is a circle with a person's initials or picture. Compose has no Avatar widget, so you build one by clipping a Box or Icon with CircleShape.

**When to use**

- Profile screens, comments and chat lists.
- Initials when the person has no photo.

**Avoid**

- Initials longer than two letters; they don't fit in the circle.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Initials**<br>Two letters in a coloured circle. | <img src="screenshots/avatar-initials.png" width="240" alt="Avatar, Initials"> | <img src="screenshots/avatar-initials-dark.png" width="240" alt="Avatar, Initials"> | [`InitialsAvatarSample`](TextAndImages.kt#L122-L135)<br>XML: [`avatar_initials.xml`](xml/avatar_initials.xml) |
| **Icon with name**<br>A round icon next to a name and role. | <img src="screenshots/avatar-icon-row.png" width="240" alt="Avatar, Icon with name"> | <img src="screenshots/avatar-icon-row-dark.png" width="240" alt="Avatar, Icon with name"> | [`IconAvatarRowSample`](TextAndImages.kt#L137-L159)<br>XML: [`avatar_icon_row.xml`](xml/avatar_icon_row.xml) |

Official guide: [Avatar](https://developer.android.com/develop/ui/compose/graphics/draw/shapes)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
