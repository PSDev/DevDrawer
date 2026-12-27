# App

What concerns the whole app. Analytics are in [Privacy](privacy.md).

## Navigation and settings

### APP-1 The tabs Widgets, Profiles and Settings keep their place

After switching to another tab and back, the same page is open.

- Test: `NavigationViewModelScopeTest` › `given a detail screen, when switching tabs and back, then its view model survives`

### APP-2 The default sort order applies to widgets without their own

It is "Last updated" until the user changes it.

- Test: `WidgetContentLoaderTest` › `given a widget without its own sort order, when loading, then matching apps use the default order`
- By hand: after a new installation, the settings show "Last updated".

### APP-3 The app is light, dark or follows the system

It follows the system until the user changes it. The icons in the status bar stay readable, also if the system uses the
other mode. The home screen widget always follows the system, see WID-9.

- Test: `SystemBarsEffectTest` › `given a light system, when the app is dark, then the system bar icons are light`
- Test: `SystemBarsEffectTest` › `given a light system, when the app changes from dark to light, then the system bar icons are dark`
- By hand: try all three in the settings, with the system in light and in dark mode.

### APP-4 The app can use the colours of the wallpaper

This is off until the user turns it on, and only offered from Android 12 on.

- By hand: turn on "Material You colors". On Android 11, the setting is missing.

### APP-5 "App info" shows the version, links and the libraries used

The links lead to the Play Store and to GitHub. If the device can't open them, a message says so.

- Test: `AboutScreenTest` › `given the about header, when shown, then the version line comes from resources`
- Test: `AboutScreenTest` › `given a device without the Play Store or a browser, when Play Store is tapped, then it explains instead of crashing`
- By hand: both links open, and the libraries are listed.

### APP-6 The app is completely available in English and German

- Test: `TranslationCompletenessTest` › `given the English strings, when comparing with German, then no translatable string is missing`
- Test: `TranslationCompletenessTest` › `given the English label arrays, when comparing with German, then no array is missing`
- Test: `DialogStringResourcesTest` › `given a German locale, when showing the profile in use error, then it reads German`

### APP-11 The keyboard covers no part of a page

The page ends above the keyboard, so buttons at its bottom, such as "Done" in the widget setup, can be tapped while
typing.

- Test: `KeyboardPaddingTest` › `given a page above the bottom bar, when the keyboard opens, then the page ends at the keyboard`
- By hand: type a pattern in the widget setup. "Done" is above the keyboard.

## Updates and data

### APP-7 A new version in the Play Store is offered at the start of the app

- By hand: install an older version from a Play test track and open the app.

### APP-8 The app rarely asks for a rating

It only asks if this is turned on remotely, which it is not by default. Then it needs at least one widget and asks at
most once a week. Both limits can be changed remotely.

- By hand: turn on `feature_inappreview_enabled` in Firebase Remote Config and open a version from a Play test track with
  one widget.

### APP-9 An update of the app keeps widgets, profiles and filters

Widgets on the home screen keep working. Header colours from old versions become the closest one of today's colours, or
amber if there is none.

- Test: `MigrationFrom3To4Test` › `given widgets with legacy colours, when migrating to 4, then each legacy colour maps to its closest header colour`
- By hand: update from the version in the Play Store with a placed widget. The widget still shows its apps.

### APP-10 Widgets and profiles are not transferred to a new device

They are left out of Android's backup. The settings are included.

- By hand: restore a backup on another device. DevDrawer has no widgets or profiles there.
