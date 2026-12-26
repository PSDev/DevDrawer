# Matching apps

A profile is a named list of filters. It decides which installed apps a widget shows. The widget, the Widgets tab, the
setup and both editors all follow these rules, so their app counts agree.

### MAT-1 An app is shown if it matches any filter of the profile

An app that matches several filters is shown once.

- Test: `AppMatchingTest` › `given two filters, when matching, then packages matching either appear once`

### MAT-2 A profile without filters shows no apps

- Test: `AppMatchingTest` › `given no filters, when matching, then nothing matches`

### MAT-3 A signature filter matches every app signed with the same key

This includes apps that are installed later.

- Test: `AppMatchingTest` › `given a signature filter, when matching, then every package with that signature matches`

### MAT-4 A package name filter matches the whole package name

`*` stands for any characters, so `com.example.*` matches `com.example.client`. Everything else is read as a regular
expression.

- Test: `AppMatchingTest` › `given two filters, when matching, then packages matching either appear once`
- By hand: add the pattern `com.example` without `*`. It does not match `com.example.client`.

### MAT-5 An invalid pattern matches nothing

- Test: `AppMatchingTest` › `given an invalid package pattern, when matching, then it matches nothing instead of failing`

### MAT-6 System apps match like all others

- By hand: add the pattern `com.android.settings`. The profile shows the system settings.

### MAT-7 Apps are sorted in one of four orders

Last updated and first installed put the newest app first. Name ignores upper and lower case. Package name is
alphabetical.

- Test: `AppMatchingTest` › `given each sort order, when sorting apps, then they are ordered accordingly`

### MAT-8 A widget uses its own sort order, otherwise the one from Settings

- Test: `WidgetContentLoaderTest` › `given a widget without its own sort order, when loading, then matching apps use the default order`
- Test: `WidgetContentLoaderTest` › `given a widget with its own sort order, when loading, then it overrides the default`
