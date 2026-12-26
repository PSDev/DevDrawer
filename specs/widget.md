# Widget on the home screen

Lists the apps of its profile, to open, uninstall or inspect them. There can be several widgets, each with its own
settings.

## Layout

### WID-1 The header shows the name, the number of apps and the time of the last update

It also has buttons to reload the widget and to open its settings.

- Test: `DevDrawerWidgetContentTest` › `given a widget with apps, when rendered, then each app shows its name, package and actions`
- By hand: both buttons are in the header.

### WID-2 Each app is a row with icon, name, package name and actions

The actions are "Uninstall" and "App details".

- Test: `DevDrawerWidgetContentTest` › `given a widget with apps, when rendered, then each app shows its name, package and actions`

### WID-3 System apps have no "Uninstall"

Android can't remove them. A system app that was updated has the action, because its updates can be removed.

- Test: `DevDrawerWidgetContentTest` › `given a system app, when rendered, then it offers app details but no uninstall`
- Test: `WidgetTapHandlerTest` › `given an app info, when an updated system app is checked, then its updates can be uninstalled`

### WID-4 A widget lists at most 40 apps and counts the rest

With more apps Android could reject the widget as too large. The header counts all of them.

- Test: `DevDrawerWidgetContentTest` › `given more apps than the widget lists, when rendered, then a footer counts the rest`
- By hand: use the pattern `*`. The list ends after 40 apps with the number of the others.

### WID-5 A narrow widget shows only icon and name

This applies below a width of 250 dp.

- Test: `DevDrawerWidgetContentTest` › `given a narrow widget, when rendered, then rows show only icon and name`

### WID-6 A widget one row high shows its apps as a strip of icons

This applies below a height of 130 dp. The strip has as many icons as fit next to each other. The header only has the
name and the settings button.

- Test: `DevDrawerWidgetContentTest` › `given a short widget, when rendered, then the apps become a strip of icons under the title`
- By hand: resize the widget to one row. No icon is cut off, and the reload button is gone.

### WID-7 A widget without apps offers to choose some

It says that no apps match and has the button "Choose apps", which opens the setup. The explanation is left out below a
height of 240 dp, and one row high only the button is left.

- Test: `DevDrawerWidgetContentTest` › `given a widget with no apps, when rendered, then it explains the empty list and offers setup`
- Test: `DevDrawerWidgetContentTest` › `given a two-row widget without apps, when rendered, then the empty state drops its explanation so the button fits`
- Test: `DevDrawerWidgetContentTest` › `given a short widget without apps, when rendered, then it still offers to choose apps`
- Test: `WidgetLaunchTest` › `given the widget's empty state, when resolving, then setup opens without a result`

### WID-8 The header has one of nine colours

Amber, neutral, dark, red, green, blue, teal and purple each have a variant for light and dark mode, with readable text
(contrast of at least 4.5:1). "Wallpaper colours" needs Android 12.

- Test: `WidgetHeaderPaletteTest` › `given the palette, when listing it, then it offers the colourful options besides amber, neutral and dark`
- Test: `WidgetHeaderPaletteTest` › `given each fixed colour, when reading its light and dark pairs, then text is readable at 4_5 to 1`
- Test: `WidgetHeaderPaletteTest` › `given the fixed colours, when comparing their containers, then each one looks different`
- By hand: choose "Wallpaper colours" and change the wallpaper. The header follows.

### WID-9 The widget follows the dark mode of the system

The theme in DevDrawer's settings only applies to the app itself.

- By hand: set the app to "Dark" and the system to light. The widget stays light.

## Taps

### WID-10 A tap on an app opens it

An app without a launcher icon shows the choice of its screens instead. The user can also ask for this choice, see
WID-11.

- By hand: tap an app in the list and in the icon strip.

### WID-11 The app can ask which screen to open

This is turned on in the settings with "Ask which screen to open". The choice has the screens that other apps may open,
the main screen first and the others by name. With a single screen, it opens without asking. Without any, a message says
so.

- Test: `AppScreensTest` › `given an app's activities, when listing its screens, then only openable ones remain with the main one first`
- Test: `AppScreensTest` › `given screens, when shown, then the sheet names the app, marks the main screen and opens the tapped one`
- By hand: turn the setting on and tap an app with one screen and an app with several.

### WID-12 "Uninstall" opens the uninstall dialog of Android

- Test: `WidgetTapHandlerTest` › `given an installed app, when uninstall is tapped, then the system uninstaller opens`

### WID-13 "App details" opens the app's page in the system settings

- By hand: tap "App details" of an app.

### WID-14 The settings button opens the editor of this widget

- Test: `WidgetLaunchTest` › `given the widget's settings button, when resolving, then the editor opens`

### WID-15 A tap that can't work says why

A message appears if the app is no longer installed, if a system app can't be uninstalled, or if the device has nothing
to open what was tapped. If the app is gone, the widgets also reload.

- Test: `WidgetTapHandlerTest` › `given an app that was uninstalled, when tapped in the widget, then the user is told and widgets refresh`
- Test: `WidgetTapHandlerTest` › `given a system app, when uninstall is tapped, then the user is told instead of nothing happening`
- By hand: "App details" on a device without that settings page, if there is one, shows the message.

## Updates

### WID-16 Widgets follow installed, updated and removed apps

While DevDrawer runs in the background, they change right away. Otherwise they change with the regular update, about
every 30 minutes or later if Android saves battery.

- By hand: install and uninstall a matching app right after opening DevDrawer.

### WID-17 Changes in DevDrawer show up in the widgets right away

This applies to the widget's own settings, the filters of its profile and the default sort order.

- By hand: change the header colour, a filter and the default sort order.

### WID-18 The reload button updates this widget

- By hand: tap it. The time in the header is the current one.

### WID-19 A removed widget disappears from DevDrawer

Its profile stays. If the removal was missed, the widget is cleaned up at the next start of the app.

- Test: `WidgetDeletionTest` › `given a widget removed from the home screen, when the provider is told, then it does not crash and runs a cleanup`
- Test: `WidgetDeletionTest` › `given the app starts, when the cleanup workers are enabled, then the one-off cleanup runs and is not cancelled by the periodic one`
- By hand: remove a widget from the home screen. It is gone from the Widgets tab, and its profile is still there.
