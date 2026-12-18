# Spatial Formulary

空间用药速查 —— a PICO spatial app for quick drug-interaction review, built for the
[PICO Space Program](https://pico-space-program.devpost.com/) with the PICO Spatial SDK.

The idea comes from ward-round reality: you are standing next to a patient, you need three
numbers and two interaction checks, and pulling out a phone breaks the conversation. A
floating card board you can glance at is a better fit than a 6-inch screen.

## What works today

- Six seeded formulary entries (warfarin, metformin, atorvastatin, levofloxacin, omeprazole,
  ibuprofen) with real interaction and caution text in Chinese.
- 2D card grid inside the volumetric window; tapping a card swaps the detail panel.
- A `SpatialView` anchor that loads the bundled `box.usdz` as a placeholder for the
  per-drug 3D model (molecule / dosage form) that comes next.

## Status

Scaffold plus first functional pass. It has not been built against a physical PICO device
yet; the next steps are running it in the PICO Emulator, replacing the placeholder USD asset
per drug, and moving the card selection into ECS so the 3D layer reacts without recomposition.

## Built with

- PICO Spatial SDK 6.3.4 (BOM), Kotlin 2.1.20, AGP 8.13.2, compileSdk 35
- Generated from `pico-cli project create --sdk-type spatial --template volumetric`

## Build

```bash
./gradlew assembleDebug
```

`local.properties` needs `sdk.dir` pointing at an Android SDK with API 35, and the PICO
SDK must be installed at `PICO_HOME` (the PICO CLI sets this up during `pico-cli setup`).

## License

MIT, see [LICENSE](LICENSE).
