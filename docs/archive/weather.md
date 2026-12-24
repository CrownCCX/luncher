# Weather (considered, not built)

A weather widget next to the clock was proposed in
[#6](https://github.com/CVasilakis/luncher/issues/6): a temperature and icon fetched from a
lightweight API (the proposal named OpenWeatherMap), shown beside the time and date.

It was not built. This note records why, and what would have to change for it to be built, so
the decision doesn't have to be relitigated from scratch.

## Why not

Luncher requests **no permissions** — no internet, no location, no storage — and runs offline
by design: no accounts, no tracking, a few hundred kilobytes, instant startup on weak TVs.
Weather needs:

- `INTERNET` to fetch a forecast, and
- a place name or coordinates to fetch it for, which on a TV with no location prompt means a
  manual city entry (no `ACCESS_COARSE_LOCATION` either, by the same promise).

Either permission breaks the promise the root README makes ("zero-permission"), and the store
listing repeats it. A widget that is empty offline, needs a city typed in with a remote, and
costs a background fetch on every start is also against the design principles for a launcher
that must stay instant and do no work while hidden.

## What would be needed, if it were ever built

Kept here so a future attempt starts from the trade-offs, not from a blank page:

1. **A separate build flavour, not the main app.** The maintainer's own suggestion in #6: a
   second version of Luncher with the extra permissions for those who want them, leaving the
   zero-permission build byte-for-byte the promise it is today. That means a `weather` flavour
   (or a sibling project) whose manifest alone declares `INTERNET`, so the main build's
   manifest — the thing F-Droid and reviewers check — never gains it.
2. **Location by hand.** A city name (or a small built-in list) entered in the appearance
   editor, stored like the other options. No location permission, no geocoding service beyond
   the weather API's own search.
3. **No key in the repository.** OpenWeatherMap needs an API key; a key committed to a public
   repo is abused within days. The flavour would need a per-user key field (stored in the
   app's own preferences, never synced), which is poor UX on a TV remote — an argument for a
   keyless API (e.g. Open-Meteo, which needs no key) if this is ever built.
4. **Fetch only while shown, cache on disk.** Fetch when the home screen becomes visible
   (like the clock's start/stop), never poll in the background, and show the last good reading
   offline with its age. A failed fetch must never block or delay the tiles.
5. **Size budget.** The widget is a view and a fetch; it must not grow the APK by a networking
   stack. `HttpURLConnection` only, no new dependency (`AGENTS.md`: ask before adding one).

Until the zero-permission promise itself is revisited, weather stays out. The clock layout it
was proposed with — time and date on one line, larger — shipped without it.
