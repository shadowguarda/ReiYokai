<div align="center">

# ReiYokai (霊妖怪)

### Unified Manga + Light Novel Reader for Android

A free and open-source Android reader combining **[Reikai](https://github.com/unseensnick/Reikai)** (Mihon-based unified manga + light novel engine & multi-source merging) with **[Yōkai](https://github.com/null2264/yokai)** (TachiyomiJ2K-lineage ergonomics & library polish) and an **AMOLED Liquid Glass** theme option.

[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)
[![Build & Release](https://github.com/shadowguarda/ReiYokai/actions/workflows/build-and-release.yml/badge.svg)](https://github.com/shadowguarda/ReiYokai/actions/workflows/build-and-release.yml)

*Package ID: `app.reiyokai` — installs side-by-side with Reikai, Yōkai, and Mihon without conflicts.*

</div>

---

## Key Features

### From Reikai (Primary Base)
- **Unified Manga + Light Novels library:** Equal first-class support for manga and light novels (LNReader JS plugins on a headless QuickJS host, plus Tsundoku & IReader novel extension apps, native & WebView readers).
- **Multi-source grouping & merge:** Fold entries from multiple sources into one card, manual merge/unmerge, merge-aware unified chapter lists, and cross-source tracker sync.
- **Taste-profile recommendations:** Personalized ranking on the related-titles carousel.
- **Cloudflare bypass proxy support:** Route blocked sources through Solverr, Byparr, or FlareSolverr.
- **Unified Edit Info + Fill from Tracker:** Edit title, author, cover, description, tags, and status across manga & novels.
- **Auto webtoon mode, Saved Searches, Feed tab, and Library update error tracking.**

### From Yōkai (J2K-lineage Polish — Kept & Ported)
- **Single-list library with collapsible categories & Category Hopper** *(kept from Reikai's Yōkai port)*
- **Dynamic Categories / Grouping** by tag, author, tracking status, source, status, etc. *(kept)*
- **Cover-color theming** on details and reader screens *(kept & preserved alongside AMOLED)*
- **Recents page & Statistics page** *(kept)*
- **View-all-chapters sheet inside the reader** (`ReaderChapterListDialog`) *(kept)*
- **Batch migration flow** across manga & novels (`EntryMigrationListScreen` / `EntryMigrationSearchScreen`) *(kept)*
- **Local `ComicInfo.xml` metadata reading** for chapter title, number, and scanlator (`LocalSource.kt`) *(kept)*
- **NSFW / SFW library filter** (`filterLewd` + `AdultContentChecker`) *(kept)*
- **Dynamic Homescreen Shortcuts** *(ported from Yōkai)* — jump straight back to your last-read chapter from the launcher (`MangaShortcutManager.kt`).
- **Undo snackbar on library removal** *(added)* — accidental removals can be undone before committing to the database.

### ReiYokai Additions & UI Polish
- **AMOLED Liquid Glass theme** (`AppTheme.LIQUID_GLASS`) — true `#000000` AMOLED background, obsidian anchors (`#050508`), translucent frosted glass surface tokens (`6%–10%` white alpha), crisp hairline borders (`12%–18%` white alpha), and Purple (`#9D4EDD` / `#A855F7`) + Electric Blue (`#00D4FF` / `#3B82F6`) accents.
- **Cached Compose glass tokens & mid-range device perf** (`AmoledGlassTokens.kt`) — zero per-frame full-screen blur passes in scrolling lists; API 31+ gate for optional hardware `RenderEffect` blurs; spring-damper micro-interactions.
- **Automated CI/CD releases** (`.github/workflows/build-and-release.yml`) — auto-tags and publishes APKs + SHA-256 checksums on every push to `main`.

---

## CI/CD & Signed Release Secrets

The workflow `.github/workflows/build-and-release.yml` runs on every push to `main` and via manual `workflow_dispatch` (`patch`, `minor`, `major`, `nightly`).

To publish **signed release APKs**, configure these repository secrets under **Settings → Secrets and variables → Actions**:

| Secret | Description |
| :--- | :--- |
| `KEYSTORE_BASE64` | Base64-encoded `.jks` / `.keystore` file (`base64 -w0 release.keystore`) |
| `KEYSTORE_PASSWORD` | Password for the keystore |
| `KEY_ALIAS` | Signing key alias inside the keystore |
| `KEY_PASSWORD` | Password for the signing key |

If any of those secrets are missing, the workflow **cleanly falls back to building debug APKs** (`-Pdist=foss -Penable-updater=true`) so the pipeline still produces installable artifacts on first run.

---

## Credits & Attribution

ReiYokai stands on the work of these open-source projects (see also [NOTICE](NOTICE) and [LICENSE](LICENSE)):

- **[Mihon](https://github.com/mihonapp/mihon)** — Core Android reader architecture & base.
- **[Reikai](https://github.com/unseensnick/Reikai)** — Primary unified manga + light novel codebase & multi-source merge engine.
- **[Yōkai](https://github.com/null2264/yokai)** — TachiyomiJ2K-lineage UI, library ergonomics, and dynamic shortcuts reference.
- **[Tachiyomi](https://github.com/tachiyomiorg)** & **[TachiyomiJ2K](https://github.com/Jays2Kings/tachiyomiJ2K)** — Original reader & single-list library lineage.
- **[Komikku](https://github.com/komikku-app/komikku)** — Related-titles carousel, edit info, auto webtoon mode, saved searches, and feed tab.
- **[Haze](https://github.com/chrisbanes/haze)** — Apache-2.0 Compose blur and refraction glass renderer used for source-backed floating navigation glass.
- **[LNReader](https://github.com/LNReader/lnreader)**, **[Tsundoku](https://github.com/tsundoku-otaku/tsundoku)**, and **[IReader](https://github.com/IReaderorg/IReader)** — Light-novel plugin format & extension integrations.

---

## Disclaimer

This application has no affiliation with any content providers and hosts zero content.

## License

Licensed under the [Apache License, Version 2.0](LICENSE).  
Copyright © 2015 Javier Tomás · © 2024 Mihon Open Source Project · © 2026 unseensnick · © 2026 shadowguarda.
