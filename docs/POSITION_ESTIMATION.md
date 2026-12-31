# Train position and confidence model

## Position classes

1. **Verified vehicle position** — provider supplies a current vehicle coordinate or equivalent authoritative position, with reuse rights.
2. **Prediction-derived estimate** — position inferred from fresh real-time arrival/departure predictions and a valid route pattern.
3. **Schedule-derived estimate** — position inferred from timetable only. This is not live tracking and must not be shown as a live train marker by default.

## Estimation outline

1. Match the trip using stable provider identifiers where available.
2. Find consecutive stops with fresh observed or predicted times.
3. Resolve the corresponding route segment or shape.
4. Estimate progress only if the time interval and route segment are valid.
5. Attach source, observation time, confidence and uncertainty.
6. Reconcile later observations without allowing stale or out-of-order data to move a marker backwards.

## Quality rules

- Do not fabricate a train or trip identity.
- Do not extrapolate indefinitely beyond the last observation.
- Do not animate a marker as if its position were exact.
- Stop or fade markers when observations expire.
- Handle cancellations, skipped stops, turnbacks, short workings and branch variants.
- Keep direction and destination distinct from current physical location.
- Use a confidence threshold before showing a marker.
- When data is ambiguous, show service-level status rather than a train marker.

## UI treatment

- Verified position: solid marker and “Vehicle position”.
- Prediction-derived: visually distinct marker and “Estimated position”.
- Schedule-only: no moving marker; optionally show scheduled service information.
- Stale: remove or clearly mark unavailable; never leave a stale marker looking live.

The initial app does not implement this engine. This document defines its future contract.
