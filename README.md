# Dialog Menu Extension

![Java Version](https://img.shields.io/badge/Java-21-orange)
![Typewriter](https://img.shields.io/badge/Typewriter-0.9.0--beta--177-purple)
![Target](https://img.shields.io/badge/Target-Paper-blue)

Shows the native Minecraft **dialog screens** from Typewriter, through Paper's dialog API: a window with a
title, a text body, an optional item, buttons and input fields. No resource pack and no custom inventory.

## Entries

One action entry builds the whole dialog.

| Entry | Kind | Purpose |
| :--- | :--- | :--- |
| `paper_dialog` | Action | Display a customizable dialog |

Main fields: `displayName`, `message`, `bodyItem`, `buttons`, `exitButton`, `showExitButton`, `columns`,
`dialogType`, `afterAction` and `buttonLifetime`. Titles, messages and labels accept MiniMessage and PlaceholderAPI placeholders.

- `dialogType`: `MULTI_ACTION` (grid of buttons), `CONFIRMATION` (yes/no window) or `NOTICE` (single button).
- `afterAction`: `CLOSE`, `NONE` (the dialog stays open and its buttons can be clicked again) or `WAIT_FOR_RESPONSE`.
- `buttonLifetime`: how long the buttons of an opened dialog stay clickable (30 minutes by default).

### Button types

| Type | Purpose |
| :--- | :--- |
| `action_button` | Runs a command as the player (`asOp` to run it as OP) |
| `trigger_button` | Fires Typewriter entries directly, with no command |
| `text_input_button` | Text field (optionally multi-line) with its own confirmation button |
| `boolean_button` | Toggle; the command receives the `onTrue` or `onFalse` value |
| `multiple_choice_button` | Comma-separated options, `*` marks the initial one |
| `number_range_button` | Slider with `start`, `end`, `initial` and `step` |

Input values are inserted in a command with `$(key)`, for example `rename $(name)`. A command without
variables runs as is. The exit button is configured separately in `exitButton` and always closes the dialog.

The server checks every answer against its input (an option of the list, a value within the slider range,
at most `maxLength` characters) and removes `%` signs and line breaks from it, so typed text never forms a
placeholder. Placeholders written around a macro, such as `%objective_$(choice)%`, still work.

`asOp` gives the player temporary operator rights for the command: use it only for commands you control,
and never insert free player text into such a command.

## Placeholders

Served through PlaceholderAPI by the `typewriter` expansion:

- `%typewriter_inmenudialog%` — `1` while a dialog from this extension is open for the player, otherwise `0`.
- `%typewriter_inmenudialog_<name>%` — same, for the `paper_dialog` entry with that name.

The state is cleared on a button click, on quit and on reload, not when the dialog is closed with Escape.

## Requirements

| Requirement | Needed for |
| :--- | :--- |
| Typewriter `0.9.0-beta-178` on Paper | Engine |
| Basic Extension | Base entries |
| Paper 1.21.6 or later | The dialog API |
| PlaceholderAPI | Placeholders in texts (optional) |

## Documentation

Full documentation: [Dialog Menu](https://docs.borntocraftstudio.net/extensions/free/dialoguemenu/).

## Build

This module lives in the [ExtensionsPublics aggregate](https://github.com/RenaudRl/ExtensionsPublics-Agregat).

```
git clone https://github.com/RenaudRl/ExtensionsPublics-Agregat.git
cd ExtensionsPublics-Agregat/Typewriter-DialogMenuExtension
./gradlew build
```

The jar is written to `build/libs/DialogMenuExtension-<version>.jar`; drop it in
`plugins/Typewriter/extensions/` and restart the server.
