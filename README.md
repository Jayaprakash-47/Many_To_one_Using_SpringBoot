# Player-Team Management System

A Spring Boot REST API demonstrating Many-to-One relationship between Players and Teams using JPA/Hibernate.

## Features

- Add players with or without teams
- Add teams with multiple players
- Retrieve all players/teams
- Retrieve player/team by ID
- Delete players

## Technologies

- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## Setup

1. Clone the repository
2. Create MySQL database: `player_team_db`
3. Copy `src/main/resources/application.yaml.example` to `application.yaml`
4. Update database credentials in `application.yaml`
5. Run: `mvn spring-boot:run`

## API Endpoints

### Players
- `POST /players` - Add player
- `GET /players` - Get all players
- `GET /players/{id}` - Get player by ID
- `DELETE /players/{id}` - Delete player

### Teams
- `POST /teams` - Add team
- `GET /teams` - Get all teams
- `GET /teams/{id}` - Get team by ID

## Example Requests

**Add Player with Team:**
```json
POST http://localhost:8080/players
{
    "fname": "Virat",
    "lname": "Kohli",
    "team": {
        "teamName": "RCB"
    }
}
```

**Add Team with Players:**
```json
POST http://localhost:8080/teams
{
    "teamName": "RCB",
    "players": [
        {"fname": "Virat", "lname": "Kohli"},
        {"fname": "AB", "lname": "de Villiers"}
    ]
}
```
