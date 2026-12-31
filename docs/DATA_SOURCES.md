# Data sources and API investigation

## Primary candidate: Île-de-France Mobilités PRIM

Official portal: https://prim.iledefrance-mobilites.fr/

PRIM is the primary candidate for regional network and real-time transport information. Review current API documentation and terms, then test actual responses for every target network.

Investigate these product families separately:

1. Static network / GTFS: routes, trips, stops, stop times, shapes and calendars.
2. Real-time departures and arrivals (SIRI Lite or equivalent).
3. Service alerts and disruption messages.
4. Vehicle monitoring / vehicle positions, if offered and authorised for the required operators and lines.

## Important distinction

A next-passage estimate or timetable update does not, by itself, reveal a vehicle's GPS coordinates. The app must not describe interpolated positions as GPS or verified vehicle positions.

For each line, record:
- Feed/API and endpoint.
- Authentication and subscription requirements.
- Licence and attribution requirements.
- Update cadence and rate limits.
- Availability of stable trip and vehicle identifiers.
- Availability of actual vehicle coordinates.
- Coverage gaps and known latency.

## Other possible sources

- RATP open data / operator feeds: investigate coverage, access and reuse terms.
- SNCF / Transilien open data: investigate relevant RER and operator-specific feeds.
- OpenStreetMap: potentially useful for geographic context, but not a substitute for official operational real-time data. Observe attribution and tile usage policies if used.

## Licensing checklist

Do not bundle or redistribute source datasets until the licence permits it. Preserve required attribution and source metadata. Review derivative databases, commercial use, redistribution, offline storage and caching permissions. Record licence version and access date in the implementation decision.

## Validation matrix

| Network | Static route | Real-time stop predictions | Vehicle ID | Actual vehicle position | Disruption feed |
|---|---|---|---|---|---|
| RER A–E | To verify | To verify | To verify | To verify | To verify |
| Métro 1–14 | To verify | To verify | To verify | To verify | To verify |

Do not assume uniform coverage across lines or operators.
