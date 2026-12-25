# Catch The Fruits

[![CI](https://github.com/halilozel1903/CatchTheFruits/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/CatchTheFruits/actions/workflows/ci.yml)

A small reflex game for Android in Kotlin and Jetpack Compose. Fruits appear on a board of nine places for half a second each. Catch as many as you can in ten seconds.

## Screenshots

| Start | Playing | Result |
| :---: | :---: | :---: |
| <img src="docs/screenshots/start.png" width="220" alt="Start"> | <img src="docs/screenshots/playing.png" width="220" alt="Playing"> | <img src="docs/screenshots/result.png" width="220" alt="Result"> |

## How it works

- [`Game`](app/src/main/java/com/halil/ozel/catchthefruits/Game.kt) has the rules as plain Kotlin: a fruit counts once, and the same fruit never comes twice in a row
- [`GameViewModel`](app/src/main/java/com/halil/ozel/catchthefruits/GameViewModel.kt) runs a round as one coroutine, so a round goes on when the screen turns and stops when the app closes
- [`GameScreen`](app/src/main/java/com/halil/ozel/catchthefruits/GameScreen.kt) draws the board

The [tests](app/src/test/java/com/halil/ozel/catchthefruits/GameTest.kt) play a whole round in virtual time.

There is an iOS version too: [CatchTheFruitsApp](https://github.com/halilozel1903/CatchTheFruitsApp).

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/CatchTheFruits.git
cd CatchTheFruits
./gradlew installDebug
```

## License

MIT, see [LICENSE](LICENSE).
