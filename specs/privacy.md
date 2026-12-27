# Privacy

The text for users is in [PRIVACY.md](../PRIVACY.md).

### PRI-1 Analytics are off until the user allows them

- By hand: after a new installation, Firebase DebugView shows no events before "Allow" is tapped.

### PRI-2 The question waits on the Widgets tab

A card asks for permission. It does not interrupt anything, above all not the setup of a widget. It is gone after either
answer.

- Test: `AnalyticsOptInCardTest` › `given a pending opt-in, when on the Widgets tab, then the card is shown`
- Test: `AnalyticsOptInCardTest` › `given a pending opt-in, when setting up a widget or elsewhere, then nothing interrupts`
- Test: `AnalyticsOptInCardTest` › `given no pending opt-in, when on the Widgets tab, then the card is hidden`
- Test: `AnalyticsOptInCardTest` › `given the card, when shown, then it explains the choice and both answers work right away`
- By hand: after a new installation, tap "No thanks". The card is gone and does not come back at the next start.

### PRI-3 The decision can be changed in the settings

- Test: `SettingsScreenTest` › `given analytics are offered, when shown, then the switch explains what is shared`
- By hand: turn the switch off. Firebase DebugView shows no more events.

### PRI-4 Analytics can be turned off remotely for everyone

Then nothing is collected, whatever the user chose, and neither the card nor the setting is shown. This takes effect
once the app has fetched the change, which can take hours.

- By hand: turn off `feature_analytics_enabled` in Firebase Remote Config and open a debug build, which fetches changes
  within seconds.

### PRI-5 The advertising ID is never used

- By hand: the manifest of the built app has no permission for it (`AD_ID`, `ACCESS_ADSERVICES_AD_ID`).

### PRI-6 Crash and performance reports do not depend on this choice

They are always sent, and the setting says so for crash reports. The card does not mention them, because it does not
decide about them.

- Test: `SettingsScreenTest` › `given analytics are offered, when shown, then the switch explains what is shared`
- Test: `AnalyticsOptInCardTest` › `given the card, when shown, then it explains the choice and both answers work right away`
- By hand: leave analytics off, cause a crash and open the app again. Firebase Crashlytics shows the crash.

### PRI-7 An opt-in that is too old has to be renewed

The date is set remotely. The card appears again on the Widgets tab, and either answer counts from then on. Nothing is
collected until the user answers. A "No thanks" does not expire.

- Test: `TrackingServiceTest` › `given an expired opt-in, when checking it, then the question returns and nothing is collected`
- Test: `TrackingServiceTest` › `given an expired opt-in, when allowing again, then the question is gone for good and analytics are collected`
- Test: `TrackingServiceTest` › `given an expired opt-in, when declining, then the question is gone for good and nothing is collected`
- Test: `TrackingServiceTest` › `given an old decline, when checking it, then the question does not return`
- Test: `TrackingServiceTest` › `given a recent opt-in, when checking it, then the question does not return`

### PRI-8 The app says what it shares before the user allows it

The card and the setting say that it is about how the app is used, with creating and deleting profiles as the example.
These are the only actions the app reports itself. Firebase adds general data, such as the start of a session and the
device model. Opened screens are not reported.

A new profile counts as created once its editor is closed. One that is discarded, see PRO-3, is not reported.

- Test: `AnalyticsOptInCardTest` › `given the card, when shown, then it says what is shared`
- Test: `SettingsScreenTest` › `given analytics are offered, when shown, then the switch explains what is shared`
- Test: `DialogStringResourcesTest` › `given a German locale, when showing the analytics opt-in card, then it reads German`
- Test: `WidgetProfilesViewModelTest` › `given a new profile, when it is created, then it is not reported before its editor closes`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile left untouched, when the editor closes, then the profile is discarded`
- Test: `WidgetProfileEditorViewModelTest` › `given a new profile with a filter, when the editor closes, then it is reported as created once`
- By hand: allow analytics, open every page, then create a profile with a filter and delete it. Firebase DebugView shows
  `widget_profile_created` and `widget_profile_deleted`, and no `screen_view`.
