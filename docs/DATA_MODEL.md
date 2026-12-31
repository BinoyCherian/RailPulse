# Canonical data model

The internal model is provider-neutral. External identifiers are retained for traceability and correlation.

## Core entities

### NetworkLine
Canonical ID, public name, network type, display colour, operators and source references.

### Station
Canonical stop-area ID, name, normalized name, coordinates (nullable until sourced), accessibility attributes and source references.

### StopPoint
Platform or boarding point belonging to a station: ID, station ID, name, platform code, coordinates and source references.

### RoutePattern
ID, line ID, direction ID, ordered stop-point IDs, optional licensed shape geometry and source references.

### ScheduledTrip
ID, route-pattern ID, service calendar, destination/headsign, scheduled stop times and source references.

### RealtimePrediction
ID, nullable trip ID, stop-point ID, expected arrival/departure, observed-at time, source, freshness and cancellation/skipped-stop status when provided.

### VehicleObservation
ID, nullable provider vehicle ID, nullable trip ID, line ID, observation time, nullable coordinates, nullable along-route progress, observation kind, confidence, source and freshness.

### ServiceAlert
ID, affected line and stop IDs, cause, effect, header, description, validity interval, updated-at time and source.

## Identity and provenance

Never assume a train can be uniquely identified from line and direction alone. Prefer a provider trip ID or vehicle ID. If correlation is ambiguous, keep the observation anonymous and avoid merging it with another train.

Every position-like observation must contain:
- Provenance: verified vehicle position, prediction estimate or schedule estimate.
- Observation timestamp and age.
- Confidence or quality classification.
- Source/provider reference.

## Retention

Static network data may be cached according to its licence. Real-time observations should have a short configurable TTL and be purged after expiry. Do not retain passenger journeys or infer individual passenger movements.
