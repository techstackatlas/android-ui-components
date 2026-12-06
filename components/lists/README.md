# Lists in Jetpack Compose and XML

Scrolling lists, rows with icons, horizontal chips and grids.

## Simple list

**Scroll through many strings.** LazyColumn shows a long list and only draws the rows you can see. In Views the same job is done by a RecyclerView with an Adapter.

**When to use**

- Use it for any list that can grow longer than the screen.
- Add HorizontalDivider between rows when they look crowded.

**Avoid**

- A Column with scrolling for long lists; it builds every row at once.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Basic**<br>items() turns a list into rows. | <img src="screenshots/simple-list-basic.png" width="240" alt="Simple list, Basic"> | <img src="screenshots/simple-list-basic-dark.png" width="240" alt="Simple list, Basic"> | [`FruitLazyColumnSample`](Lists.kt#L35-L46)<br>XML: [`list_recycler.xml`](xml/list_recycler.xml) |
| **With dividers**<br>A thin line after every row. | <img src="screenshots/simple-list-dividers.png" width="240" alt="Simple list, With dividers"> | <img src="screenshots/simple-list-dividers-dark.png" width="240" alt="Simple list, With dividers"> | [`DividerLazyColumnSample`](Lists.kt#L48-L60)<br>XML: [`list_divider.xml`](xml/list_divider.xml) |

Official guide: [Simple list](https://developer.android.com/develop/ui/compose/lists)

## List row

**An icon, a title and a subtitle.** A list row is one line of a list with a leading icon, a main text and a smaller text below it. ListItem gives you this layout ready made.

**When to use**

- Use it for settings, contacts and menus.
- Put several rows in a LazyColumn to build a whole screen.

**Avoid**

- Packing long paragraphs into the subtitle.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Single row**<br>ListItem with headline, supporting text and an icon. | <img src="screenshots/list-row-single.png" width="240" alt="List row, Single row"> | <img src="screenshots/list-row-single-dark.png" width="240" alt="List row, Single row"> | [`IconRowSample`](Lists.kt#L62-L70)<br>XML: [`list_row_icon.xml`](xml/list_row_icon.xml) |
| **Settings list**<br>Several rows with dividers in a LazyColumn. | <img src="screenshots/list-row-settings.png" width="240" alt="List row, Settings list"> | <img src="screenshots/list-row-settings-dark.png" width="240" alt="List row, Settings list"> | [`SettingsListSample`](Lists.kt#L72-L93) |

Official guide: [List row](https://developer.android.com/develop/ui/compose/components/list-item)

## Horizontal list

**Swipe sideways through chips.** LazyRow is a list that scrolls sideways. It suits chips, tags and small cards.

**When to use**

- Use it for topics, filters or featured items.
- Add contentPadding so the first item does not touch the edge.

**Avoid**

- Hiding important actions off-screen where people may never swipe.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Chips**<br>SuggestionChip items with space between them. | <img src="screenshots/lazy-row-chips.png" width="240" alt="Horizontal list, Chips"> | <img src="screenshots/lazy-row-chips-dark.png" width="240" alt="Horizontal list, Chips"> | [`ChipsLazyRowSample`](Lists.kt#L95-L107)<br>XML: [`list_chips.xml`](xml/list_chips.xml) |
| **Cards**<br>Small cards that scroll sideways. | <img src="screenshots/lazy-row-cards.png" width="240" alt="Horizontal list, Cards"> | <img src="screenshots/lazy-row-cards-dark.png" width="240" alt="Horizontal list, Cards"> | [`CardsLazyRowSample`](Lists.kt#L109-L125) |

Official guide: [Horizontal list](https://developer.android.com/develop/ui/compose/lists)

## Grid

**Items in columns and rows.** LazyVerticalGrid lays items out in columns and scrolls up and down. RecyclerView does the same with a GridLayoutManager.

**When to use**

- Use it for photos, categories and app launchers.

**Avoid**

- Text-heavy items; a list is easier to read.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Three columns**<br>GridCells.Fixed(3) makes three equal columns. | <img src="screenshots/grid-fixed.png" width="240" alt="Grid, Three columns"> | <img src="screenshots/grid-fixed-dark.png" width="240" alt="Grid, Three columns"> | [`ItemGridSample`](Lists.kt#L127-L149)<br>XML: [`list_grid.xml`](xml/list_grid.xml) |

Official guide: [Grid](https://developer.android.com/develop/ui/compose/lists#lazy-grids)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
