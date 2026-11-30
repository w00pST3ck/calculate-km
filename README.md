# calculate-km

**calculate-km** is a simple Android app that shows an overlay on top of the iFood driver app with the numbers that matter for each delivery offer: earnings per kilometer, earnings per hour, estimated time to destination, and an overall verdict on whether the ride is worth it.

> 🇧🇷 [Leia em português](README.pt-BR.md)

## Why

Delivery offers only stay on screen for a few seconds. That is not enough time to work out if an offer pays well after fuel costs. calculate-km does the math for you, so you can decide quickly.

The app **only shows information**. It never accepts or declines offers for you: the decision is always yours.

## Features (planned)
See the full [roadmap](ROADMAP.md)

- [ ] **Core calculations:** earnings per km, earnings per hour and net profit after fuel
- [ ] **Manual calculator:** type in the offer's value, distance and time to get a verdict
- [ ] **Settings:** fuel consumption, fuel price and your own minimum targets (per km and per hour)
- [ ] **Floating button:** open the calculator on top of the iFood app without switching apps
- [ ] **Automatic reading:** read the offer on screen and show a green or red verdict instantly
- [ ] **History:** save your rides and see daily and weekly summaries

Support for other platforms may come later.

## Status

🚧 Early development: the project setup is done and work on the core calculations is next.

## Tech stack

- Kotlin
- Android SDK with Views (no Jetpack Compose)
- Minimum Android version: 8.0 (API 26)

## Building

1. Clone the repository
2. Open it in Android Studio
3. Run the `app` configuration on a device or emulator

## License

This project is licensed under the [GNU General Public License v3.0](LICENSE).

## Disclaimer

calculate-km is an independent project and is not affiliated with, endorsed by or sponsored by iFood.