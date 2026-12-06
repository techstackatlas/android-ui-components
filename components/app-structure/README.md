# App structure in Jetpack Compose and XML

The frame of a screen: top bar, floating button and bottom navigation.

## Scaffold with top bar and FAB

**The basic layout of a screen.** Scaffold gives your screen its standard layout. It places a top bar, a floating action button and a bottom bar for you, and hands your content the padding it needs so nothing hides behind them.

**When to use**

- Almost every screen: start with Scaffold and put your content inside.
- Add a floating action button for the one main action of the screen, like writing a new note.

**Avoid**

- More than one floating action button on a screen.
- Forgetting the padding that Scaffold passes to your content: the top bar will cover it.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Top bar**<br>A Scaffold with a TopAppBar and some content. | <img src="screenshots/scaffold-top-bar.png" width="240" alt="Scaffold with top bar and FAB, Top bar"> | <img src="screenshots/scaffold-top-bar-dark.png" width="240" alt="Scaffold with top bar and FAB, Top bar"> | [`ScaffoldTopBarSample`](AppStructure.kt#L34-L44)<br>XML: [`scaffold_top_bar.xml`](xml/scaffold_top_bar.xml) |
| **Top bar and FAB**<br>The floating button sits in the bottom corner. | <img src="screenshots/scaffold-fab.png" width="240" alt="Scaffold with top bar and FAB, Top bar and FAB"> | <img src="screenshots/scaffold-fab-dark.png" width="240" alt="Scaffold with top bar and FAB, Top bar and FAB"> | [`ScaffoldFabSample`](AppStructure.kt#L46-L61)<br>XML: [`scaffold_fab.xml`](xml/scaffold_fab.xml) |

Official guide: [Scaffold with top bar and FAB](https://developer.android.com/develop/ui/compose/components/scaffold)

## Top app bar

**Title, back arrow and actions.** The top app bar shows where you are and what you can do. It can hold a back arrow on the left and a few action icons on the right.

**When to use**

- Show a back arrow on screens that were opened from another screen.
- Put one to three important actions on the right, and the rest in a more options menu.

**Avoid**

- Long titles: they get cut off.
- More than three action icons: they will not fit on a small phone.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Back arrow and actions**<br>A centered title with a back arrow, share and more options. | <img src="screenshots/top-app-bar-back-actions.png" width="240" alt="Top app bar, Back arrow and actions"> | <img src="screenshots/top-app-bar-back-actions-dark.png" width="240" alt="Top app bar, Back arrow and actions"> | [`BackArrowTopBarSample`](AppStructure.kt#L63-L90)<br>XML: [`top_bar_back.xml`](xml/top_bar_back.xml) |
| **Centered title with search**<br>A main screen with one action on the right. | <img src="screenshots/top-app-bar-centered-search.png" width="240" alt="Top app bar, Centered title with search"> | <img src="screenshots/top-app-bar-centered-search-dark.png" width="240" alt="Top app bar, Centered title with search"> | [`CenteredTitleSearchSample`](AppStructure.kt#L92-L111) |

Official guide: [Top app bar](https://developer.android.com/develop/ui/compose/components/app-bars)

## Bottom navigation bar

**Switch between 3 main screens.** The navigation bar sits at the bottom of the screen and lets people jump between the main parts of your app. Each item has an icon and a short label, and the current one is highlighted.

**When to use**

- Apps with three to five main sections, like Home, Favorites and Profile.
- Keep the labels short, one word if possible.

**Avoid**

- Fewer than three items: use tabs or buttons instead.
- Using it for actions: items should be places, not things to do.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Three items**<br>Tap an item and the text above changes. | <img src="screenshots/navigation-bar-three-items.png" width="240" alt="Bottom navigation bar, Three items"> | <img src="screenshots/navigation-bar-three-items-dark.png" width="240" alt="Bottom navigation bar, Three items"> | [`BottomNavigationBarSample`](AppStructure.kt#L113-L136)<br>XML: [`bottom_nav.xml`](xml/bottom_nav.xml) |

Official guide: [Bottom navigation bar](https://developer.android.com/develop/ui/compose/components/navigation-bar)

Learn it step by step in **[Learn Studio Codes for Android](https://play.google.com/store/apps/details?id=com.AndroidStudioApps.Codes)**.
