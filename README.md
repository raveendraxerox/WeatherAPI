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


## Mutagen guardrail checks

The project includes a Mutagen registry that verifies the secret scanner and Terraform policy guardrail against synthetic mutations. Mutagen scans a temporary copy of WeatherAPI, so the generated test credentials and Terraform violations do not enter the source tree.

From a local clone of the public `raveendraxerox/scaops` repository, run:

```powershell
$weatherApi = 'C:\Setup\Workspaces\AI\WeatherAPI'
python -m mutagen run --config "$weatherApi\mutagen.toml" --target "$weatherApi" --out "$weatherApi\.mutagen-out"
```

The GitHub Actions workflow runs on pull requests to `main` and pushes to `main`. This WeatherAPI repository currently has a `main` branch; if you add a `development` branch, update the workflow branch filters to match.

For New Relic export, add `NEW_RELIC_LICENSE_KEY` as a repository Actions secret and `MUTAGEN_OTLP_LOGS_ENDPOINT` as a repository Actions variable in WeatherAPI.
