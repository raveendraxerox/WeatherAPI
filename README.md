# WeatherAPI

Simple Spring Boot weather finder API with static weather data for 10 famous Indian cities.

## Requirements

- JDK 21
- No system Maven installation required; the project includes Maven Wrapper

## Run

```powershell
.\mvnw.cmd spring-boot:run
```

The API starts on `http://localhost:8080`.

## Endpoints

- `GET /api/weather` - returns weather for all 10 cities
- `GET /api/weather/{city}` - returns weather for a city, for example `/api/weather/Mumbai`

City lookup is case-insensitive. Unknown cities return HTTP 404.
