
# ⚽ PlayerStats — Soccer Analytics Platform

PlayerStats is a full-stack soccer analytics application that allows users to search for real soccer players, explore season statistics, and analyze individual performance through an interactive web interface.

The application integrates API-Football with a Java Spring Boot backend to retrieve real-world soccer data.

## Features

- Real-time player profile lookup through API-Football
- Player photographs and club logos
- Player biographical information
- Season-based performance statistics
- Club and competition information
- Goals, assists, appearances, and minutes played
- Goals per 90 minutes calculation
- Responsive user interface
- Secure server-side API credential configuration
- Error handling for unavailable data and API limitations

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Application framework |
| Spring Data JPA | Database management |
| REST API | Client-server communication |
| JavaScript | Dynamic frontend functionality |
| HTML5 | Website structure |
| CSS3 | Responsive interface design |
| H2 | Local database |
| PostgreSQL | Optional persistent database |
| Maven | Build and dependency management |
| API-Football | External soccer data provider |
| Git & GitHub | Version control |

## Application Architecture

```text
Frontend (HTML, CSS, JavaScript)
              |
              v
    Spring Boot REST API
              |
              v
        API-Football
              |
              v
    Player & Season Statistics
```

The backend communicates with the external soccer data provider while keeping API credentials separate from the frontend.

## Getting Started

### Prerequisites

- Java JDK 17 or newer (compatible with the configured Spring Boot version)
- IntelliJ IDEA or another Java IDE
- API-Football account and API key

### 1. Clone the Repository

```bash
git clone https://github.com/Sulabh192/PlayerStats.git
cd PlayerStats
```

### 2. Configure the API Key

Create an account at:

https://dashboard.api-football.com/

In IntelliJ IDEA:

1. Navigate to Run > Edit Configurations.
2. Select PlayerStatsApplication.
3. Locate Environment Variables.
4. Add the following variable:

```text
FOOTBALL_API_KEY=your_api_key
```

Never commit your actual API key to version control.

### 3. Run the Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

macOS/Linux:

```bash
./mvnw spring-boot:run
```

When running from a terminal, set FOOTBALL_API_KEY in that terminal's environment first.

Open the application at:

http://localhost:8080

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/football/search?name=Messi | Search player profiles |
| GET | /api/football/stats?id=154&season=2024 | Retrieve season statistics |

## Performance Metrics

PlayerStats calculates goals per 90 minutes using:

Goals per 90 = (Total Goals × 90) / Minutes Played

This metric helps evaluate scoring performance relative to playing time.

## Testing

Run the existing automated tests:

Windows:

```powershell
.\mvnw.cmd test
```

macOS/Linux:

```bash
./mvnw test
```

## Future Improvements

- Real-player head-to-head comparisons
- Interactive performance charts
- Advanced player filtering
- League standings and team statistics
- Search result pagination
- Favorite players and watchlists
- API response caching
- Cloud deployment
- Authentication and rate limiting

## Data and Limitations

Soccer data is provided by API-Football. Available players,
seasons, and statistics depend on API coverage and subscription limits.

Search results currently display the first page of matching profiles.
Season statistics are displayed by club and competition.

The backend also retains a separate fictional dataset for local
database demonstrations and testing. This dataset is not displayed
in the live player lookup interface.

## Author

**Sulabh Pant**

Computer Science Student | George Mason University

GitHub: https://github.com/Sulabh192
