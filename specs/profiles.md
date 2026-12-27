# Profiles tab and profile editor

How filters decide which apps match is in [Matching apps](matching.md).

## Profiles tab

### PRO-1 Every profile is listed with its filters, apps and widgets

It shows the number of filters and matching apps, and the names of the widgets that use it.

- Test: `WidgetProfilesViewModelTest` › `given profiles, filters and widgets, when loaded, then each summary has counts and its widgets`

### PRO-2 A new profile opens in the editor

It gets the name "Profile" and a number.

- Test: `WidgetProfilesViewModelTest` › `given two existing profiles, when a new profile is created, then it is named Profile 3 and reported`
- By hand: "Create new profile" opens the editor.

### PRO-3 A new profile left untouched is discarded

This applies if the editor is closed without a filter or a new name. Switching to another tab does not close it. A
profile that a widget uses by then is kept, see PRO-6.

- Test: `WidgetProfileEditorViewModelTest` › `given a new profile left untouched, when the editor closes, then the profile is discarded`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile left untouched, when the editor is only hidden by a tab switch, then the profile is kept`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile with a filter, when the editor closes, then the profile is kept`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile that was only renamed, when the editor closes, then the profile is kept`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile left untouched but chosen for a widget, when the editor closes, then the profile is kept`
- Test: `WidgetProfileEditorViewModelTest` › `given an existing empty profile, when the editor closes, then it is kept`

### PRO-4 A profile can be duplicated

The copy has the same filters and "(copy)" in its name. Later changes to one do not affect the other.

- Test: `WidgetProfilesViewModelTest` › `given a profile with filters, when duplicated, then a copy with copied filters is added`

### PRO-5 Deleting a profile can be undone

"Undo" is offered for a few seconds and also brings back the filters.

- Test: `WidgetProfilesViewModelTest` › `given an unused profile, when deleted, then it is gone and undo restores it with its filters`
- By hand: delete a profile and tap "Undo".

### PRO-6 A profile used by widgets can't be deleted

A dialog names these widgets.

- Test: `WidgetProfilesViewModelTest` › `given a profile in use by widgets, when deleting, then it stays and the widgets are reported`

### PRO-7 If the profiles can't be loaded, the tab says so

- Test: `WidgetProfilesViewModelTest` › `given loading fails, when observed, then the error is reported instead of loading forever`
- Test: `WidgetProfileListScreenTest` › `given profiles failed to load, when shown, then it says so instead of spinning`

## Profile editor

### PRO-8 The editor names the widgets that use the profile

Every change affects all of them.

- Test: `WidgetProfileEditorViewModelTest` › `given widgets using the profile, when loaded, then the editor names them`
- Test: `WidgetProfileEditorScreenTest` › `given a profile used by widgets, when editing, then it says which widgets the changes affect`
- Test: `WidgetProfileEditorScreenTest` › `given a profile no widget uses, when editing, then it says so`

### PRO-9 Changes are saved right away

A name is saved when typing pauses for a moment or the editor closes. An empty name keeps the saved one.

- Test: `WidgetProfileEditorViewModelTest` › `given a new filter, when added, then it is saved and its apps match`
- Test: `WidgetProfileEditorViewModelTest` › `given a new name, when typing pauses, then the profile is renamed`
- Test: `WidgetProfileEditorViewModelTest` › `given a name still being typed, when leaving the editor, then it is saved immediately`
- Test: `WidgetProfileEditorViewModelTest` › `given a cleared name, when typing pauses, then the profile keeps its saved name`

### PRO-10 Filters are described in words, with their number of apps

For example "Signed like DevDrawer2" or "Package matches com.example.*". A tap shows the full pattern or signature.

- Test: `FilterTypeLabelTest` › `given the profile editor with filters, when loaded, then filters read as plain sentences`
- Test: `WidgetProfileEditorViewModelTest` › `given a saved signature filter, when loaded, then matching apps and the filter's count are shown`
- By hand: tap a signature filter.

### PRO-11 The editor lists the matching apps by name

The first five are shown, the others after a tap on "Show all".

- Test: `WidgetProfileEditorViewModelTest` › `given a new filter, when added, then it is saved and its apps match`
- By hand: with more than five matching apps, "Show all" shows the others.

### PRO-12 Removing a filter can be undone

- Test: `WidgetProfileEditorViewModelTest` › `given a filter, when removed, then it is deleted and can be restored`
- By hand: remove a filter and tap "Undo".

### PRO-13 A signature filter is added by picking an installed app

The app updated last comes first. Apps that already match the profile are left out. System apps are only shown on
request. The search looks at names and package names.

- Test: `AddAppSignatureFilterSheetTest` › `given installed apps, when the sheet opens, then it explains the choice and lists the apps`
- Test: `AddAppSignatureFilterSheetTest` › `given a search, when typing part of a package name, then only matching apps remain`
- Test: `AddAppSignatureFilterSheetTest` › `given the sheet, when an app is tapped, then it is selected`
- Test: `AddAppSignatureFilterSheetTest` › `given system apps hidden, when the chip is tapped, then system apps are requested`
- By hand: pick an app and open the list again. The app and all others with its key are gone.

### PRO-14 A pattern shows what it matches while it is typed

The field is empty at first. While typing, the number of matching apps and the first five by name are shown. "Add" stays
visible, also above the keyboard.

- Test: `WidgetProfileEditorViewModelTest` › `given a package pattern, when typed, then the preview counts and lists the apps it matches`
- Test: `PackagePatternSheetTest` › `given a pattern matching apps, when shown, then it counts and lists them and can be added`
- Test: `PackagePatternSheetTest` › `given a preview of the pattern entered last time, when the sheet opens, then the field is empty`
- Test: `PackagePatternSheetTest` › `given little room and many matches, when shown, then Add is still visible`
- By hand: type `*`. Five apps and the number of the others can be scrolled to, and "Add" is above the keyboard.

### PRO-15 An invalid pattern can't be added

A valid one that matches nothing can, because its apps may be installed later.

- Test: `WidgetProfileEditorViewModelTest` › `given an invalid package pattern, when typed, then the preview says so and matches nothing`
- Test: `PackagePatternSheetTest` › `given an invalid pattern, when shown, then it says so and cannot be added`
- Test: `PackagePatternSheetTest` › `given a valid pattern that matches no app yet, when shown, then it can still be added`

### PRO-16 Fast typing loses no characters

- Test: `WidgetProfileEditorScreenTest` › `given a name update that lags behind, when typing, then the field still shows exactly what was typed`
- Test: `PackagePatternSheetTest` › `given a preview that lags behind, when typing, then the field still shows exactly what was typed`

### PRO-17 The editor closes if its profile no longer exists

- Test: `WidgetProfileEditorViewModelTest` › `given a profile that no longer exists, when the editor loads, then it reports it as missing`
- Test: `WidgetProfileEditorScreenTest` › `given the profile no longer exists, when the editor shows, then it leaves instead of loading forever`
