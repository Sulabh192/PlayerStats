# PlayerStats — Soccer Analytics
A Java 17 / Spring Boot soccer analytics dashboard with Spring Data JPA, a REST API, and a responsive vanilla JavaScript frontend.

## Run locally
Install JDK 17 or newer. From this directory on Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux: `./mvnw spring-boot:run`. Open http://localhost:8080. The Maven wrapper needs internet access on first run. The default H2 database is in memory and is seeded with fictional demo players each restart.

## PostgreSQL (optional)
Create a database named `playerstats` and set these environment variables before starting (PowerShell example):

```powershell
$env:DB_URL='jdbc:postgresql://localhost:5432/playerstats'
$env:DB_USER='postgres'
$env:DB_PASSWORD='your-local-password'
.\mvnw.cmd spring-boot:run
```

Never commit real credentials. Hibernate creates/updates the schema for local development.

## API
- `GET /api/players` — all players, ranked by goals by default
- `GET /api/players?search=Brazil&position=Forward&sort=goalsPer90` — filter and rank
- `GET /api/players/1` — individual player (404 if missing)
- Sort options: goals, assists, goalsPer90, minutes.

Goals per 90 = goals × 90 / minutes played (zero when minutes are zero). Assists per 90 uses the same calculation.

## Tests
Windows: `.\mvnw.cmd test`. Linux/macOS: `./mvnw test`.

## Limitations and next steps
All included data is fictional, not live or historical match data. Add a licensed soccer data provider, pagination, season filters, integration tests, and deployment before presenting this as a production application. No authentication or write endpoints are exposed in this version.

## Real soccer data
Register at https://dashboard.api-football.com/ and obtain an API key. In IntelliJ, open Run > Edit Configurations, select PlayerStatsApplication, and set environment variable `FOOTBALL_API_KEY` to your key. Restart the application. Never commit the key. Open http://localhost:8080, search by surname (minimum four characters), select the correct profile and load a season (2024 is the initial example; available seasons depend on your plan). The lookup shows first-page profile results and separate competition/team records, not career totals. Missing statistics are shown as dashes. The original comparison and rankings dashboard remains fictional and separate. Provider quotas and coverage apply. Live lookup is not persisted to the database. Before public deployment add authentication/rate limiting to protect your quota and review provider terms.
