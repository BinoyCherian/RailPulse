# Roadmap

## Milestone 0 — Repository and build foundation
- [x] Initialize Android project structure.
- [x] Add Compose-based network preview.
- [x] Add architecture and data strategy documents.
- [x] Add CI debug-build workflow.
- [ ] Verify first CI run and resolve build issues.

## Milestone 1 — Provider feasibility
- [ ] Create PRIM developer access and review current API terms.
- [ ] Download and validate static network data for RER and Métro.
- [ ] Probe real-time predictions and disruptions by line.
- [ ] Verify whether vehicle-monitoring feeds and vehicle IDs are available.
- [ ] Produce source coverage and licence matrix.
- [ ] Decide whether direct-device API access is permitted or a proxy is needed.

## Milestone 2 — Canonical network
- [ ] Implement importers and schema migrations.
- [ ] Build canonical line, station, stop-point and route-pattern graph.
- [ ] Validate branches, interchanges and direction patterns.
- [ ] Add offline cache and refresh metadata.

## Milestone 3 — Schematic map
- [ ] Design a legible official-style schematic inspired by transit cartography, without copying protected artwork.
- [ ] Render route geometry, interchange stations and line labels.
- [ ] Add pan, zoom, line filters and station selection.
- [ ] Add accessibility and small-screen tests.

## Milestone 4 — Real-time services
- [ ] Implement provider adapters and response normalizers.
- [ ] Add real-time departures, delays and service alerts.
- [ ] Implement trip identity matching.
- [ ] Add position estimator with provenance and confidence.
- [ ] Enable verified positions only where feeds support them.

## Milestone 5 — Quality and release
- [ ] Add fixture-based and integration tests.
- [ ] Measure refresh load, battery and memory usage.
- [ ] Verify attribution, licence, privacy policy and Play declarations.
- [ ] Add app icon, screenshots and store listing.
- [ ] Publish internal testing build.

## Release gate

No release description or UI may claim all RER and Métro trains are GPS-tracked unless this is demonstrated by authorised, reliable feeds across the claimed coverage.
