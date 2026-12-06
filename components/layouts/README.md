# Layouts in Jetpack Compose and XML

Place things in a column, a row or a stack, and control the space between them.

## Column

**Stacks things from top to bottom.** A Column puts its children one under the other. It is the layout you will use most for a screen.

**When to use**

- A form, a list of settings or any content that reads from top to bottom.
- Centring content with verticalArrangement and horizontalAlignment.

**Avoid**

- Very long lists inside a Column; use LazyColumn so only visible items are drawn.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Basic column**<br>Children are placed one under the other. | <img src="screenshots/column-basic.png" width="240" alt="Column, Basic column"> | <img src="screenshots/column-basic-dark.png" width="240" alt="Column, Basic column"> | [`ColumnBasicSample`](Layouts.kt#L24-L32)<br>XML: [`column_basic.xml`](xml/column_basic.xml) |
| **Centred column**<br>SpaceEvenly and CenterHorizontally. | <img src="screenshots/column-centered.png" width="240" alt="Column, Centred column"> | <img src="screenshots/column-centered-dark.png" width="240" alt="Column, Centred column"> | [`ColumnCenteredSample`](Layouts.kt#L34-L46)<br>XML: [`column_centered.xml`](xml/column_centered.xml) |

Official guide: [Column](https://developer.android.com/develop/ui/compose/layouts/basics)

## Row

**Places things side by side.** A Row puts its children next to each other from left to right. You choose how they spread out with horizontalArrangement.

**When to use**

- An icon next to a label, or a button bar.
- A toolbar with a title in the middle and actions on both sides.

**Avoid**

- Too many wide items in one Row; they will go off the screen on small phones.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Basic row**<br>Items next to each other with a gap. | <img src="screenshots/row-basic.png" width="240" alt="Row, Basic row"> | <img src="screenshots/row-basic-dark.png" width="240" alt="Row, Basic row"> | [`RowBasicSample`](Layouts.kt#L48-L56)<br>XML: [`row_basic.xml`](xml/row_basic.xml) |
| **Space between**<br>First and last item go to the edges. | <img src="screenshots/row-space-between.png" width="240" alt="Row, Space between"> | <img src="screenshots/row-space-between-dark.png" width="240" alt="Row, Space between"> | [`RowSpaceBetweenSample`](Layouts.kt#L58-L70)<br>XML: [`row_space_between.xml`](xml/row_space_between.xml) |

Official guide: [Row](https://developer.android.com/develop/ui/compose/layouts/basics)

## Box

**Stacks things on top of each other.** A Box draws its children in the same place, so later ones appear on top of earlier ones. Use align to place each child inside it.

**When to use**

- A badge on top of an icon or a label on top of a picture.
- Placing text in a corner or in the centre of a larger area.

**Avoid**

- Using a Box when the items should sit one after another; use Column or Row.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Overlay**<br>A second box drawn over the first. | <img src="screenshots/box-overlay.png" width="240" alt="Box, Overlay"> | <img src="screenshots/box-overlay-dark.png" width="240" alt="Box, Overlay"> | [`BoxOverlaySample`](Layouts.kt#L72-L81)<br>XML: [`box_overlay.xml`](xml/box_overlay.xml) |
| **Alignment**<br>align puts a child in a corner or the centre. | <img src="screenshots/box-alignment.png" width="240" alt="Box, Alignment"> | <img src="screenshots/box-alignment-dark.png" width="240" alt="Box, Alignment"> | [`BoxAlignmentSample`](Layouts.kt#L83-L93)<br>XML: [`box_alignment.xml`](xml/box_alignment.xml) |

Official guide: [Box](https://developer.android.com/develop/ui/compose/layouts/basics)

## Weight

**Shares the free space.** The weight modifier splits the space left in a Row or Column between children. A child with weight 2 gets twice as much as one with weight 1.

**When to use**

- Equal columns or a bar split in proportions.
- Making one item fill the space that is left.

**Avoid**

- Using weight outside a Row or Column; it only works there.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Weight in a row**<br>Widths in the ratio 1 to 2 to 1. | <img src="screenshots/weight-row.png" width="240" alt="Weight, Weight in a row"> | <img src="screenshots/weight-row-dark.png" width="240" alt="Weight, Weight in a row"> | [`WeightRowSample`](Layouts.kt#L95-L103)<br>XML: [`weight_row.xml`](xml/weight_row.xml) |

Official guide: [Weight](https://developer.android.com/develop/ui/compose/layouts/basics)

## Spacing

**Gaps and padding between things.** Spacing keeps content from feeling cramped. Use padding for space around or inside a layout, spacedBy for an even gap between children, and Spacer for a single gap.

**When to use**

- Arrangement.spacedBy for the same gap between all children.
- A Spacer when you need one gap in one place.

**Avoid**

- Many different gap sizes; pick a few (8, 16, 24 dp) and reuse them.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **spacedBy**<br>The same 12 dp gap between all children. | <img src="screenshots/spacing-spaced-by.png" width="240" alt="Spacing, spacedBy"> | <img src="screenshots/spacing-spaced-by-dark.png" width="240" alt="Spacing, spacedBy"> | [`SpacedByColumnSample`](Layouts.kt#L105-L113)<br>XML: [`spacing_spaced_by.xml`](xml/spacing_spaced_by.xml) |
| **Spacer and padding**<br>Padding inside, Spacer between. | <img src="screenshots/spacing-spacer-padding.png" width="240" alt="Spacing, Spacer and padding"> | <img src="screenshots/spacing-spacer-padding-dark.png" width="240" alt="Spacing, Spacer and padding"> | [`SpacerPaddingSample`](Layouts.kt#L115-L123)<br>XML: [`spacing_spacer_padding.xml`](xml/spacing_spacer_padding.xml) |

Official guide: [Spacing](https://developer.android.com/develop/ui/compose/layouts/basics)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
