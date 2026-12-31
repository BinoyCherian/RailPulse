# Architecture

## Goals

RailPulse is an Android-first, free and ad-free public transport visualisation app for Île-de-France. Initial scope: RER A–E and Métro 1–14. The design must allow additional networks and providers without rewriting the UI.

## Android stack

- Kotlin and Jetpack Compose with Material 3.
- Single-activity UI.
- ViewModel, immutable UI state and unidirectional data flow.
- Kotlin Coroutines and Flow.
- Room for persistent network data, subject to provider licence and refresh policy.
- DataStore for user preferences.
- Retrofit/OkHttp or Ktor behind provider-specific adapters; choose after API contract tests.
- Dependency injection only when dependency complexity justifies it.

The initial UI scaffold intentionally uses no geographic map SDK. A schematic transit map is a graph/layout problem; a custom Compose Canvas or dedicated vector renderer is likely a better fit. A geographic mode can be evaluated separately.

## Layers

### Presentation
Compose screens, line/station/train components, navigation, accessibility and UI state. The UI never calls provider APIs directly.

### Domain
Provider-independent models and use cases: observe network, refresh network, observe service status, observe train positions, select line and resolve trip identity.

### Data
Repositories, Room DAOs, cache policies, source adapters, normalizers and data-quality checks.

### Tracking
A deterministic engine correlating trips, predictions and (where licensed and available) vehicle-monitoring observations. It outputs position estimates with provenance, timestamp and confidence.

## Provider boundary

Each provider adapter maps external schemas into internal canonical models. Provider-specific IDs are retained alongside canonical IDs. No provider-specific object leaks into Compose UI.

## Offline-first behaviour

- Show last successfully imported network data when offline.
- Display last refresh time and data-source status.
- Never imply cached predictions are current.
- Keep live observations ephemeral unless retention is permitted and useful.
- Bound caches and clean up expired observations.

## Backend decision

Start without a mandatory backend. Direct device access is acceptable only if provider terms, authentication, rate limits, credential distribution and expected traffic permit it. Never embed a secret API credential in the APK.

Introduce a lightweight proxy only if required for secret protection, aggregation, provider quotas or scheduled ingestion. Provider adapters must remain independent so a backend can be introduced without changing domain logic.

## Reliability and privacy

- No account or location permission for basic network viewing.
- Request device location only for an explicitly requested nearby-station feature.
- No background location tracking.
- Use bounded refresh intervals and exponential backoff.
- Expose stale/offline states visibly.
- Do not persist personal travel history by default.

## Testing

Unit tests for trip matching and position estimation; contract tests with licence-compliant fixtures; repository tests for cache freshness; Compose UI tests for filters and accessibility.
