# Widget setup

Asks which apps a new widget should show. The same page opens for a widget without apps.

### SUP-1 The setup opens when a widget is placed

This works from the launcher and with "Add widget" in the app. In the second case, the setup opens as soon as DevDrawer
is back in front, because the launcher does not open it then. It also opens when the launcher is asked to reconfigure a
widget.

- Test: `WidgetLaunchTest` › `given the launcher configures a new widget, when resolving, then setup opens and a result is expected`
- Test: `PinWidgetSuccessReceiverTest` › `given the launcher placed a widget, when it confirms, then that widget waits for setup`
- Test: `PinWidgetSuccessReceiverTest` › `given a pinned widget waiting, when its setup opens, then it no longer waits`
- By hand: place a widget in both ways, then reconfigure it from the launcher.

### SUP-2 Leaving the setup unfinished does not place the widget

This applies to a widget placed from the launcher. One added from the app is already on the home screen. It stays there
with the button "Choose apps", and is missing in the Widgets tab until its setup is done.

- By hand: place a widget in both ways and go back instead of tapping "Done".

### SUP-3 After the setup, the user is back where they started

From the launcher or a widget, that is the home screen. From inside the app, it is the previous page.

- Test: `WidgetLaunchTest` › `given setup opened from outside the app, when leaving it, then the activity closes`
- Test: `WidgetLaunchTest` › `given setup opened inside the app, when leaving it, then it goes back`

### SUP-4 There are three ways to choose the apps

The user picks one of their apps, and the widget shows all apps signed with the same key. Or they enter a package name
pattern, or reuse a profile, which is listed with its number of apps.

- Test: `WidgetSetupViewModelTest` › `given a picked app, when finishing, then a signature profile is created and the new widget uses it`
- Test: `WidgetSetupViewModelTest` › `given a package pattern, when finishing, then a pattern profile is created`
- Test: `WidgetSetupViewModelTest` › `given an existing widget, when reusing a profile, then the widget is reassigned and keeps its colour`

### SUP-5 The user's own apps come first

The list has no system apps and starts with the app updated last, because that is most likely one the user works on. Each
app tells how many others have the same key. The first five are shown, the others after a tap on "Show all".

- Test: `WidgetSetupViewModelTest` › `given installed apps, when loaded, then your apps are listed newest first with their key mates and no system apps`
- By hand: with more than five apps installed, "Show all" shows the others.

### SUP-6 The setup says how many apps will appear

The number follows the choice.

- Test: `WidgetSetupViewModelTest` › `given nothing chosen, when an app is picked, then the count covers every app with its key`

### SUP-7 "Done" needs a choice, and a pattern has to be valid

An invalid one is marked as such.

- Test: `WidgetSetupViewModelTest` › `given nothing chosen, when an app is picked, then the count covers every app with its key`
- Test: `WidgetSetupViewModelTest` › `given an invalid package pattern, when finishing, then nothing is saved`
- Test: `WidgetSetupScreenTest` › `given an invalid pattern, when shown, then it says so and Done is disabled`
- Test: `WidgetSetupScreenTest` › `given a valid pattern that matches no app yet, when shown, then Done is enabled`
- Test: `WidgetSetupScreenTest` › `given no pattern yet, when shown, then Done is disabled without an error`

### SUP-8 An app or a pattern creates a new profile

It is named "Signed like" and the app, or like the pattern. Tapping "Done" twice creates only one.

- Test: `WidgetSetupViewModelTest` › `given a picked app, when finishing, then a signature profile is created and the new widget uses it`
- Test: `WidgetSetupViewModelTest` › `given a package pattern, when finishing, then a pattern profile is created`
- Test: `WidgetSetupViewModelTest` › `given a picked app, when Done is tapped twice quickly, then only one profile is created`

### SUP-9 The widget is named after its profile

A widget that was set up before gets the new name too, but keeps its header colour. A new widget is amber.

- Test: `WidgetSetupViewModelTest` › `given an existing widget, when reusing a profile, then the widget is reassigned and keeps its colour`
- Test: `WidgetSetupViewModelTest` › `given a picked app, when finishing, then a signature profile is created and the new widget uses it`
- By hand: the header of a new widget is amber.
