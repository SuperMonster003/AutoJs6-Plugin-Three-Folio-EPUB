******

### Release History

******

# v2.1.4

###### 2026/12/04

* `Fix` When the plugin appearance differs from the system (for example a light system with the plugin following a dark AutoJs6), a cold start first showed the system's night mode and language and then jumped to the plugin's. The plugin now remembers the last AutoJs6 language, night mode and theme color, so the first screen of a cold start already uses them; on Android 12 and later it also tells the system its appearance, so from the second start after installation the splash screen uses it right away too (on Android 11 and earlier the splash screen still follows the system)
* `Fix` In light mode the overflow menus of the main screen and reader toolbars showed white text on a light background and were hard to read; in dark mode the checked boxes and radio buttons of the reader's overflow menu were too dark. The menus now use neutral background and text colors, and checked controls use the plugin's teal
* `Improvement` Updated the links to autojs6.com to their GitHub addresses (the domain expires in March 2027)

# v2.1.3

###### 2026/11/19

* `Improvement` The release history page expands and collapses by version: a collapsed version shows its date and the number of entries per category, an expanded one names each category once; all versions can be expanded or collapsed at once, the newest one opens expanded and the subtitle shows the plugin name
* `Improvement` Rewrote the instructions shown in Plugin center in five parts: getting started, main features, using it in scripts, requirements and FAQ
* `Dependency` Added Jetpack Compose BOM 2026.09.00 (release history page)
* `Dependency` Upgraded shared build plugins version 1.9.0 -> 1.9.7

# v2.1.2

###### 2026/11/07

* `Fix` In the AutoJs6 file manager, the option of this plugin for reading a book no longer shows the plugin name instead of its translated name in other interface languages
* `Improvement` In the English interface, the option of this plugin for reading a book in the AutoJs6 file manager is now "Read EPUB" instead of having the same name as the submenu "3-Folio EPUB"

# v2.1.1

###### 2026/11/07

* `Improvement` The AutoJs6 file manager groups the menu options of this plugin under the submenu "3-Folio EPUB", named as in the Plugin Center (requires AutoJs6 6.8.1 or later)

# v2.1.0

###### 2026/10/21

* `Feature` EPUB book and reader access for independently signed runtime applications
* `Fix` Scripted readers failing to open when appearance changes recreate the Activity during book loading

# v2.0.1

###### 2026/10/17

* `Fix` In the Arabic interface, 3-Folio EPUB no longer appears reversed as Folio EPUB-3
* `Improvement` Plugin Center icons use the sizes, positions, light and dark artwork, and circular backgrounds adjusted in Icon Studio, retaining reproducible sources and parameters
* `Improvement` Android App info icons share Icon Studio artwork and light/dark backgrounds while preserving transparent Plugin Center artwork and existing launcher choices

# v2.0.0

###### 2026/10/03

* `Hint` Renamed to 3-Folio EPUB with the new installation identity io.github.supermonster003.autojs6.plugin.three.folio.epub. Android treats it as a separate app; Readium EPUB Reader settings, recent books and annotations are not migrated automatically. AutoJs6 5318 or later is required
* `Feature` Launcher icon choices in Settings: adaptive light, adaptive dark, adaptive automatic (default), or transparent background. Automatic colors and transparent rendering depend on the launcher; it may cache icons or add a background. Some home-screen shortcuts may need to be added again after a change
* `Feature` Unified language, night mode, theme color and launcher icon settings, with explicit confirmation, 16 color presets and HEX/RGB preview. App appearance follows AutoJs6 by default and falls back safely when the host is unavailable
* `Feature` App appearance settings remain independent of the reading color scheme
* `Fix` Following the app appearance no longer freezes the reader window configuration when rotating, so landscape layouts and automatic two-page spreads update correctly
* `Fix` Returning to the reader while preferences are still being saved no longer replaces the pending choice with old disk values, including the legacy scroll-mode migration
* `Improvement` Neutral surfaces and readable themed Material 3 controls and dialogs, consistent spacing, outline icons and dividers. Automatic launcher icons are the new default; upgrades preserve explicit choices and normalize duplicate entries
* `Improvement` Consistent visual sizing for launcher and Plugin Center icons, with transparent backgrounds and neutral black, white or grayscale artwork

# v1.1.0

###### 2026/09/21

* `Hint` 1.1.0 closes roadmap P9 (highlights, notes and export): the reader highlights and annotates selected text, lists the highlights in a panel and exports them as Markdown; EPUB contract version 2 lets hosts that carry it read the highlights with `book.annotations()` and hear `highlight` events, while AutoJs6 6.8.0 (build 5282) keeps working with contract version 1
* `Feature` Highlights and notes in the reader (roadmap P9.2): the text-selection toolbar highlights the passage with the last chosen colour or opens the note editor (highlight / underline, five colours, note), highlights render in the page and a tap on one reopens its editor, the "Highlights and notes" panel lists them by chapter in reading order with jump / edit / delete / clear all, and the settings page shows and clears the stored highlights
* `Feature` Export of a book's highlights and notes as Markdown (roadmap P9.3): the panel's export button shares the text through the system share sheet or saves a `.md` file to a place chosen in the document picker; the document lists the title, the authors and the chapters in reading order with each passage, its note and the time
* `Feature` EPUB contract version 2 for hosts (roadmap P9.4): `IEpubBook.getAnnotations` lists the highlights and notes of a book in reading order, page by page, and a reader session sends a `highlight` event when one is added, edited or removed; the plugin keeps contract version 1 as its advertised baseline, names version 2 in `epubMaxContractVersion`, answers every book and session with the version the host's open request carried, and hosts of version 1 (AutoJs6 6.8.0 build 5282) see no change
* `Dependency` Add `androidx.room:room-runtime` 2.8.1 (the highlights and notes database, roadmap D4 / P9); `room-compiler` runs through KSP at build time only
* `Dependency` Upgrade `epub-api.aar` to the release build of EPUB contract version 2 (host module `plugin-api/epub-api`; the source host commit and digest are recorded in `libs/README.md` and `locks/host-api-aars.lock`)

# v1.0.0

###### 2026/09/21

* `Hint` First release: 1.0.0 closes roadmap phases P0 to P8 (reader, preferences and fonts, search and bookmarks, read-aloud, standalone entry, host contract, `epub` script API, robustness and the release gate); the `epub` script API and the sample scripts ship with AutoJs6 6.8.0 (build 5282); highlights, notes and export follow in 1.1.0 (roadmap P9)
* `Feature` A `Readium EPUB Reader` primary button and overflow action for `.epub` files in the AutoJs6 file manager (plugin ID `readium-epub-reader`, Explorer Action v2); files the host reports as `application/zip` with the `.epub` extension are accepted too
* `Feature` Reader baseline: EPUB 2 and EPUB 3 books render through the Readium navigator, with a table of contents and confirmed external links
* `Feature` Reading position memory: the last locator of every book is saved under its content fingerprint (a quick key while opening, the full-file SHA-256 afterwards) and restored on the next open; `Start from the beginning` clears it
* `Feature` Reader chrome: book title and current chapter in the toolbar, a progress bar with synthetic position and percentage, immersive mode on a center tap, tap zones and volume keys for page turns, and a scroll mode toggle
* `Feature` Reading preferences panel: text size, font family, line height, page margins, paragraph spacing, alignment, hyphenation, publisher styles, column count and paged or scrolled layout apply immediately and are remembered across books; light, sepia and dark themes plus `Follow host`, with the toolbar and system bars recoloured to match
* `Feature` Font import: TTF and OTF files picked with the system document picker are validated (SFNT signature, `name` table, 20 MB per file, 10 fonts), stored privately under `files/fonts/<sha256>` and served to the Readium navigator as `@font-face` declarations; imported fonts appear in the preferences panel next to the built-in ones and can be deleted there
* `Feature` Vertical CJK and right-to-left books: the reading progression follows the publication (tap zones mirror for right-to-left books), Japanese / Chinese books with a right-to-left page progression render vertically through Readium CSS, a `Text direction` preference forces horizontal or vertical text, and the interface layout direction stays independent of the book
* `Feature` Fixed-layout books: `Page x of N` in the progress bar, a `Page spread` preference (auto = two pages in landscape, single page, two pages) with the text preferences hidden, and Readium's pinch zoom
* `Feature` Full-text search: a `Search` toolbar entry opens a results panel that loads 50 hits at a time (up to 500) grouped by chapter with context; tapping a hit jumps there and highlights it on the page, with previous / next in a bar above the progress bar
* `Feature` Bookmarks: a toolbar icon adds or removes a bookmark for the current page (with chapter and a text excerpt), and a `Bookmarks` panel lists them newest first with jump, delete and clear all; stored per book (up to 500) next to the reading position
* `Feature` Reading controls: tap zones can be switched off or set to left / right or top / bottom, hardware keyboards turn pages with the arrow, page and space keys, and selected text offers copy, share, web search and the system's text-processing apps
* `Feature` Links: in-book links open in the reader and the back key returns to where you were, footnotes and endnotes open in a dialog, and external links open after confirmation or, if you choose so, directly in the browser; links with other schemes are refused
* `Feature` Images: tapping an image opens it full screen with its caption
* `Feature` Read aloud: the overflow menu speaks the book from the current page with the system text-to-speech engine, highlights the sentence being spoken and turns pages along; a bar under the page and a media notification offer play / pause, previous / next sentence and stop, headset buttons work, speed, pitch, language and voice are adjustable, and reading continues with the screen off and stops when the reader closes
* `Feature` Read-aloud sleep timer (15 / 30 / 60 minutes or the end of the chapter), a keep-screen-on switch and `Continue in the background` (off by default): with it on, the voice goes on after the reader closes until the book ends or the timer fires, the notification pauses or stops it and reopens the book at the spoken sentence, and reopening the same book picks the voice up where it speaks; the reading position is saved when a background voice stops
* `Feature` Books are read in place through the granted file descriptor with positional reads; nothing is copied or extracted to storage
* `Feature` Interface, instructions, README, and changelog in 10 languages
* `Feature` Standalone launcher: the app icon opens a grid of recent books (cover, title, author, progress and last read time, up to 100) and an `Open EPUB` button that picks a book with the system document picker; picked books keep a persisted read grant so they reopen from the grid, a book whose file went away is marked unavailable, and a long press removes a book and releases its grant
* `Feature` Opening from other apps: file managers, browsers and mail apps can hand a `content://` EPUB to the reader through `ACTION_VIEW`; the book opens like any other but is not listed in the launcher unless `Add to recent books` in the overflow menu succeeds in keeping the sender's access (it refuses when it cannot); `file://` paths, requests without a read grant and directories are rejected
* `Feature` Settings page and release history: the launcher menu and the reader overflow open a settings page for the theme, tap zones, volume keys, read-aloud speed, pitch and default sleep timer, external links and the data the plugin keeps (reading positions, recent books, imported fonts, preferences, each cleared after a confirmation), with an about section, the bundled release history and a manual update check that asks GitHub only when tapped and opens the release page in the browser (no download, `Ignore this version` remembered)
* `Feature` EPUB capability service for the AutoJs6 host (roadmap P5.2): the `org.autojs.plugin.EPUB` Binder service opens a book from the host's read-only descriptor and answers metadata, table of contents, reading order, chapter text (plain text or light Markdown, paged), resources through a pipe, full-text search and position counts; at most 8 books are open at a time, an idle book closes after 5 minutes, every request is bounds-checked and only the AutoJs6 host may call the service
* `Feature` Host reader session over the EPUB contract (roadmap P5.3): `openReader` opens the book, mints a one-time session token and leaves the launch to the host, which starts the reader Activity explicitly with that token; the session then reports `open`, `progress` (at most every 500 ms), `bookmark`, `error` and `close` events with one generation and a strictly increasing sequence, takes `goTo` (locator, href or progression), `navigate` (page or chapter), `setPreferences` (the contract's preference subset; unknown keys are reported, not applied), `getBookmarks` and `getState`, replaces an earlier session, closes after 60 s when no reader claims it, and a host `close` leaves the reader open unless it asks to finish
* `Fix` SDK XML v4 parsing warnings with AGP 9.1 and APK native alignment checks incorrectly triggered by JVM unit-test assembly tasks, using shared build plugins 1.8.3
* `Fix` A failed progress write (the book directory removed underneath the reader, storage not writable) no longer crashes the reader; that record is lost and reading continues
* `Fix` The reader no longer dies together with the host when AutoJs6 is stopped or updated while its settings provider is being read; that read just fails and the host's language / night mode are not applied
* `Fix` A host session whose launch intent reaches a reader already on top of its task (single-top delivery, for example after a script left the reader open) opens in a fresh reader instead of waiting unclaimed until the 60 s timeout; the previous reader ends like a replaced one (roadmap P6.2)
* `Fix` A book whose NCX / OPF XML is truncated or otherwise malformed now fails closed: the service answers `PARSE_FAILED` and the reader shows its open-failed panel, instead of the `INTERNAL` code or a crash from the `AssertionError` that Readium's XML parser throws (roadmap P7.1)
* `Fix` One `search` page is bounded to 50 s on the plugin side and answers `TIMEOUT` when the query only matches late in a huge book (50 000 resources), so the Binder thread no longer stays busy past the host's own 60 s call timeout (roadmap P7.1)
* `Fix` Every page WebView Readium creates in the reader now carries a boundary on top of Readium's own settings: no file-system or content-provider access and both file-URL cross-origin switches off, while JavaScript stays on for Readium (roadmap D6); the review of the WebView, container and component boundaries is recorded in `docs/dev/security-boundaries.md` (roadmap P7.2)
* `Fix` If the reader process dies from an uncaught exception, the current reading position is written to disk first, synchronously, before the system's own crash handling runs; the plugin itself writes no logs and plants no Timber tree, so no book title, path or text ever reaches logcat (roadmap P7.7)
* `Fix` Picking a TrueType or OpenType collection (`.ttc` / `.otc`) as a reading font now reports that font collections are not supported, instead of calling the file not a font; found while running the device x scenario compatibility matrix recorded in `docs/dev/compatibility-matrix.md` (roadmap P7.3)
* `Fix` Accessibility: the four sliders of the reading preferences panel (text size, page margins, line height, paragraph spacing) now carry labels a screen reader can speak, and the reader toolbar grows with large system font sizes instead of clipping the chapter subtitle; an instrumentation audit over labels, 48 dp touch targets, 1.3x font scale, night mode, forced RTL, keyboard paging and landscape backs this (roadmap P7.6)
* `Fix` Read-aloud no longer waits forever for a speech engine that never finishes initializing (the API 24 emulator's Google TTS without voice data does exactly that): after 20 seconds the reader reports that no engine is usable and returns to idle, and a session that still arrives later is closed (roadmap P7.3)
* `Improvement` Release APK size: the DiViNa player Readium ships in its navigator assets (427 KB, never used by an EPUB reader) is left out of the merged assets and the blanket keep rule for the plugin package is gone, so R8 shrinks the plugin's own classes too; the release APK goes from 3,922,786 B after P5 to 3,328,220 B (roadmap P7.5, details in `docs/dev/release-size.md`)
* `Dependency` Add Readium Kotlin Toolkit 3.4.0 (`readium-shared`, `readium-streamer`, `readium-navigator`, `readium-navigator-media-tts`)
* `Dependency` Add `androidx.media3:media3-session` 1.11.0 (already pulled in by `readium-navigator-media-tts`; declared directly for the read-aloud foreground service)
* `Dependency` Add `org.jsoup:jsoup` 1.23.2 (already pulled in by `readium-shared`; declared directly for the chapter text extraction of the EPUB service)
