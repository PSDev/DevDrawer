# Specs

How DevDrawer behaves, seen from outside. A change in behaviour starts here, then comes the test, then the code.

| File | About |
|------|-------|
| [matching.md](matching.md) (`MAT`) | Which apps a profile shows, and in which order |
| [widget.md](widget.md) (`WID`) | The widget on the home screen: layout, taps and updates |
| [setup.md](setup.md) (`SUP`) | Placing a widget and choosing its apps |
| [widgets.md](widgets.md) (`EDT`) | The Widgets tab and the widget editor |
| [profiles.md](profiles.md) (`PRO`) | The Profiles tab and the profile editor |
| [app.md](app.md) (`APP`) | Settings, languages, app updates and saved data |
| [privacy.md](privacy.md) (`PRI`) | Analytics, crash reports and the user's choice |

## Rules

- One requirement per behaviour: a number, a short sentence that states what holds, and the reason if it is not obvious.
- Every requirement has at least one `Test` or `By hand` line. `By hand` also covers the part a test leaves open.
- Numbers are never reused. A dropped requirement is deleted, its number stays unused.
- How the code does it does not belong here.
- `SpecsTest` checks the index and the numbers, and that the tests named here exist.

```markdown
### ABC-1 What holds, as a short sentence

What the app does, seen from outside, in the present tense. The reason, if it is not obvious.

- Test: `SomeTest` › `name of the test`
- By hand: what to check, where no test can tell
```
