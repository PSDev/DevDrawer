# Widgets tab and widget editor

## Widgets tab

### EDT-1 Every widget is listed with its colour, name, profile and number of apps

- Test: `WidgetListScreenViewModelTest` › `given widgets with profiles, when loaded, then each summary shows its profile and app count`
- By hand: the colour is the one of the widget's header.

### EDT-2 A tap opens the editor, or the setup if no apps match

The entry of a widget without apps says "Choose apps" instead of its profile.

- By hand: tap a widget with apps and one without.

### EDT-3 Widgets can be added from the app if the launcher supports it

Otherwise there is no button. While there are no widgets, a text explains how to add one from the home screen.

- Test: `WidgetListScreenTest` › `given no widgets and a launcher that can add them, when shown, then the button is announced once`
- Test: `WidgetListScreenTest` › `given no widgets and a launcher that can't add them from the app, when shown, then it explains how to add one`

## Widget editor

### EDT-4 Name, header colour, profile and sort order can be changed

The profiles are listed with their number of apps, and each can be opened for editing.

- Test: `WidgetEditorViewModelTest` › `given a widget and profiles, when loaded, then profiles carry app counts and the preview shows matching apps`
- By hand: the pencil next to a profile opens the profile editor.

### EDT-5 Changes are saved right away

There is no save button. A name is saved when typing pauses for a moment or the editor closes.

- Test: `WidgetEditorViewModelTest` › `given a loaded widget, when a header colour is picked, then it is saved right away`
- Test: `WidgetEditorViewModelTest` › `given a loaded widget, when another profile is selected, then it is saved and the preview follows it`
- Test: `WidgetEditorViewModelTest` › `given a loaded widget, when the name is typed, then it is saved once typing pauses`
- Test: `WidgetEditorViewModelTest` › `given a name still being typed, when leaving the editor, then it is saved immediately`
- Test: `WidgetEditorScreenTest` › `given a renamed widget, when editing, then there is nothing to save and removing it is explained`

### EDT-6 An empty name keeps the saved one

- Test: `WidgetEditorViewModelTest` › `given a cleared name, when typing pauses, then the widget keeps its saved name`

### EDT-7 A preview shows the widget with its first three apps

It follows every change and shows the number of all apps.

- Test: `WidgetEditorViewModelTest` › `given a loaded widget, when its own sort order is picked, then the preview follows it`
- Test: `WidgetEditorViewModelTest` › `given a loaded widget, when another profile is selected, then it is saved and the preview follows it`
- By hand: a widget with more than three apps shows three of them and the full number.

### EDT-8 The sort order can be reset to the default

"Default" names the order that is chosen in the settings.

- By hand: choose an order, then "Default". The preview is sorted as in the settings.

### EDT-9 The editor explains how to remove a widget

Only the launcher can remove it.

- Test: `WidgetEditorScreenTest` › `given a renamed widget, when editing, then there is nothing to save and removing it is explained`
