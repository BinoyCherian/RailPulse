# RailPulse documentation

Source of truth for product and engineering decisions.

- [Architecture](ARCHITECTURE.md)
- [Data sources and API investigation](DATA_SOURCES.md)
- [Canonical data model](DATA_MODEL.md)
- [Position estimation](POSITION_ESTIMATION.md)
- [Roadmap](ROADMAP.md)

## Non-negotiable rules

1. A timetable prediction is not a GPS position.
2. Every displayed position exposes provenance and freshness.
3. No train marker appears when evidence is too weak.
4. Provider data is cached only within its licence and retention constraints.
5. The app remains useful when live services are unavailable.
