# RailPulse

**Live train map for Île-de-France — RER and Métro.**

RailPulse is a free, ad-free Android application concept for exploring the Île-de-France rail network through an official-style schematic map and, when supported by authoritative data, tracking individual train movements.

> **Data honesty:** the initial app foundation contains a clearly labelled schematic preview. It does not claim to show live train positions. Real-time vehicle-position coverage and API permissions must be verified before live tracking is enabled.

## Project status

The repository is being bootstrapped. See [the documentation](docs/README.md) for the architecture, data strategy, API investigation, and roadmap.

## Planned scope

- RER A–E and Métro lines 1–14.
- Interactive schematic network map.
- Station and line selection.
- Live service information and disruptions where official feeds permit.
- Train markers with explicit position provenance: verified vehicle position or estimated position.
- Offline access to cached network data.

## Android stack

- Kotlin
- Jetpack Compose
- Material 3
- Room (planned for persistent network and observation data)
- Kotlin Coroutines and Flow
- Gradle Kotlin DSL

## Build

Open the `android/` directory in Android Studio, or run:

```bash
./gradlew -p android assembleDebug
```

The first implementation milestone is a buildable Android shell with a schematic network preview. Live data integration follows only after source coverage, licensing, authentication, and rate limits have been validated.

## Principles

- Free, no advertisements.
- Lightweight and battery-conscious.
- No fabricated GPS positions.
- Modular data-source adapters; no mandatory backend unless evidence requires one.
- Keep the interface simple and uncluttered.

## Data and trademarks

RailPulse is an independent project and is not affiliated with RATP, SNCF, or Île-de-France Mobilités. Transport data remains subject to the terms and licences of its respective providers. See `docs/DATA_SOURCES.md` before integrating provider data.
