
# Spotify Playlist Tracker

A web application built with Java and Spring Boot that integrates with the Spotify Web API to access and interact with a user's Spotify account, playlists, and music playback.

The application uses Spotify OAuth 2.0 for authentication, Thymeleaf for rendering dynamic web pages, and ngrok to provide a public HTTPS URL for Spotify authentication callbacks during local development.

## Technologies Used

| Category | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3.5.7, Spring MVC |
| Frontend | HTML, CSS, JavaScript, Thymeleaf |
| API Integration | Spotify Web API, Spring WebClient |
| Authentication | Spotify OAuth 2.0 |
| Development Tools | Gradle, ngrok |
| Version Control | Git, GitHub |

## Features

- **Spotify Authentication:** Authenticate users through Spotify using OAuth 2.0.
- **Playlist Management:** Retrieve and display playlists associated with a user's Spotify account.
- **Track Information:** Access and display information about tracks within Spotify playlists.
- **Music Playback:** Integrate with Spotify's Web Playback SDK to support music playback and device registration.
- **Dynamic Web Interface:** Render pages using Spring Boot and Thymeleaf.
- **Spotify API Integration:** Communicate with Spotify's REST API to retrieve user and music information.

## Project Architecture

The application follows a Spring Boot MVC architecture.

- **Frontend:** Thymeleaf templates, HTML, CSS, and JavaScript provide the user interface.
- **Backend:** Spring Boot handles application logic, HTTP requests, and Spotify API communication.
- **Authentication:** Spotify OAuth 2.0 authorizes access to the user's Spotify account.
- **API Integration:** Spring WebClient communicates with Spotify's Web API.
- **Local Development:** ngrok exposes the application running on localhost:8080 through a public HTTPS URL.

### Application Flow

1. A user opens the application through the ngrok HTTPS URL.
2. The application redirects the user to Spotify for authentication.
3. Spotify authenticates the user and redirects them to the configured callback URI.
4. The application processes the OAuth authorization response.
5. The application communicates with the Spotify Web API to retrieve authorized user data.
6. The frontend displays Spotify information through Thymeleaf templates.

## Getting Started

### Prerequisites

Before running the application, make sure you have:

- Java 17 or later
- Git
- A Spotify account
- A Spotify Developer application
- ngrok installed and configured
- An internet connection

The project includes a Gradle wrapper, so a separate Gradle installation is not required.

### 1. Clone the Repository

```bash
git clone https://github.com/seann1030/Spotify-Playlist-Tracker.git
cd Spotify-Playlist-Tracker
```

### 2. Configure Spotify API Credentials

1. Visit the [Spotify Developer Dashboard](https://developer.spotify.com/dashboard).
2. Log in with your Spotify account.
3. Create a new application or select an existing application.
4. Locate the application's Client ID and Client Secret.
5. Configure the application's Spotify credentials using the configuration mechanism expected by the source code.

**Important:** Never commit your Spotify Client Secret, access tokens, or refresh tokens to GitHub.

### 3. Start the Spring Boot Application

Open a terminal in the project directory.

On Windows:

```bash
gradlew.bat bootRun
```

On Linux or macOS:

```bash
./gradlew bootRun
```

By default, the application runs locally at:

```text
http://localhost:8080
```

However, Spotify authentication requires a properly configured redirect URI. This project uses ngrok to provide an HTTPS URL for local development.

### 4. Configure ngrok

ngrok creates a secure tunnel between a public HTTPS URL and the locally running Spring Boot application.

Install ngrok from:

https://ngrok.com/download

After installing ngrok, configure your authentication token according to the ngrok documentation.

Start the tunnel in a separate terminal:

```bash
ngrok http 8080
```

ngrok will provide a forwarding address similar to:

```text
https://example.ngrok-free.app
```

Requests sent to this HTTPS address will be forwarded to the Spring Boot application running on port 8080.

### 5. Configure the Spotify Redirect URI

Spotify OAuth requires the redirect URI registered in the Spotify Developer Dashboard to match the redirect URI used by the application.

1. Open the Spotify Developer Dashboard.
2. Select your application.
3. Navigate to the application's settings.
4. Add the HTTPS ngrok URL followed by the application's actual OAuth callback path.

For example:

```text
https://example.ngrok-free.app/callback
```

**Note:** `/callback` is an example. Use the callback route implemented in the application.

Update the application's OAuth configuration so that it uses the same redirect URI.

If ngrok generates a different URL when restarted, update the redirect URI in both the Spotify Developer Dashboard and the application's configuration.

### 6. Run the Application

Make sure:

1. The Spring Boot application is running on port 8080.
2. The ngrok tunnel is active.
3. Spotify API credentials are configured.
4. The registered Spotify redirect URI matches the application's OAuth configuration.

Open the ngrok HTTPS URL in your browser.

You should then be able to authenticate through Spotify and access the application's implemented features.

## Spotify API Integration

The application integrates with Spotify's Web API to access authorized Spotify account information.

Spotify OAuth 2.0 is used to request permission from the user before accessing account data.

Depending on the requested OAuth scopes and the user's Spotify account permissions, the application can access features such as:

- User profile information
- Playlist information
- Track metadata
- Playback information
- Playback device functionality

Some playback functionality may require Spotify Premium or additional Spotify API permissions.

For more information, visit the [Spotify Web API Documentation](https://developer.spotify.com/documentation/web-api).

## Development Notes

### Why ngrok?

During development, the application ran locally on port 8080.

Spotify OAuth authentication required an accepted redirect URI, so ngrok was used to provide a public HTTPS address that forwards requests to the local Spring Boot server.

This allowed Spotify's authentication flow to redirect users back to the application without deploying the project to a hosting service.

ngrok does not host the application itself. The Spring Boot server must remain running locally for the tunnel to work.

### Database

The application does not use MongoDB for its implemented functionality.

Although MongoDB dependencies may exist in the Gradle configuration, they are not part of the application's active technology stack.

## Testing

Run the project's configured tests using the Gradle wrapper.

On Windows:

```bash
gradlew.bat test
```

On Linux or macOS:

```bash
./gradlew test
```

## Troubleshooting

### Spotify Redirect URI Mismatch

If Spotify reports a redirect URI mismatch:

- Verify that the registered redirect URI matches the application's configured redirect URI exactly.
- Confirm that the URL uses HTTPS.
- Verify that the callback path is correct.
- Update the configuration if the ngrok URL has changed.

### Application Not Accessible Through ngrok

If the ngrok URL does not load:

- Confirm that Spring Boot is running on port 8080.
- Verify that the ngrok tunnel is active.
- Check the terminal for Spring Boot startup errors.
- Confirm that ngrok is forwarding requests to the correct local port.

### Spotify Authentication Issues

If authentication fails:

- Verify the Spotify Client ID and Client Secret.
- Confirm that the correct OAuth scopes are requested.
- Check the Spotify Developer Dashboard configuration.
- Review the application logs for authentication errors.

## Future Improvements

Potential improvements include:

- Deploying the application to a hosting platform.
- Adding more advanced playlist management features.
- Improving the user interface and responsiveness.
- Expanding playback controls and device support.
- Improving error handling and authentication session management.
- Adding additional automated tests.

## Author

**Sean Nguyen**

GitHub: [seann1030](https://github.com/seann1030)

## Acknowledgments

- [Spotify Web API](https://developer.spotify.com/documentation/web-api)
- [Spotify Web Playback SDK](https://developer.spotify.com/documentation/web-playback-sdk)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Thymeleaf](https://www.thymeleaf.org/)
- [ngrok](https://ngrok.com/)
