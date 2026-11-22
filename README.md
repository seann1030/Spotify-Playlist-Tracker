# Spotify Playlist Tracker

A Java web application built with Spring Boot for exploring Spotify playlist and track information. The project integrates Spotify services with a server-rendered web interface.

> **Note:** The repository may include unused dependencies. MongoDB is not used by the application.

## Tech Stack

| Layer | Technologies |
| --- | --- |
| Backend | Java 17, Spring Boot 3.5.7, Spring MVC |
| Frontend | Thymeleaf, HTML, CSS, JavaScript |
| HTTP integration | Spring WebFlux / WebClient, Spotify Web API |
| Build | Gradle |
| Development and testing | Lombok, Spring Boot DevTools, Spring Boot Test, JUnit Platform, Reactor Test |

## Project Overview

Spotify Playlist Tracker is designed to provide a web-based way to interact with Spotify playlist data. It uses Spring Boot to handle application logic and HTTP requests, Thymeleaf to render pages, Spotify integration requires credentials from a Spotify Developer application.

## Getting Started

### Prerequisites

- Java 17
- Spotify Developer application credentials for Spotify API functionality

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/seann1030/Spotify-Playlist-Tracker.git
   cd Spotify-Playlist-Tracker
   ```

2. Configure Spotify API credentials using the configuration keys expected by the source code. **Do not commit client secrets or other credentials.**

3. Start the application using the included Gradle wrapper:

   **Windows (PowerShell):**
   ```powershell
   .\gradlew.bat bootRun
   ```

   **macOS / Linux:**
   ```bash
   ./gradlew bootRun
   ```

4. Open `http://localhost:8080` if the application uses Spring Boot's default port. Otherwise, use the configured server port.

## Testing

Run the project's configured tests with:

**Windows:**
```powershell
.\gradlew.bat test
```

**macOS / Linux:**
```bash
./gradlew test
```

## Architecture

- **Spring MVC:** Handles web routes and application requests.
- **Thymeleaf:** Renders server-side HTML views.
- **Spring WebFlux:** Provides HTTP client capabilities for external API calls.
- **Gradle:** Manages dependencies, builds, and tests.

## Future Improvements

- Document the exact Spotify authorization and callback configuration.
- Add screenshots of the application interface.
- Document implemented playlist features and data models.
- Expand automated tests and deployment instructions.

## Author

[Sean Nguyen](https://github.com/seann1030)

## Disclaimer

This is an independent project and is not affiliated with or endorsed by Spotify.
