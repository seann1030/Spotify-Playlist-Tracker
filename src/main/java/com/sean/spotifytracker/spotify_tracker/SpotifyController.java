package com.sean.spotifytracker.spotify_tracker;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.*;

@Controller
public class SpotifyController {

    @Value("${spotify.client.id}")
    private String clientId;

    @Value("${spotify.client.secret}")
    private String clientSecret;

    @Value("${spotify.redirect.uri}")
    private String redirectUri;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    @GetMapping("/login")
    public ResponseEntity<Void> login() {
        String scope = "playlist-read-private playlist-read-collaborative streaming user-modify-playback-state";
        String url = "https://accounts.spotify.com/authorize" +
                "?response_type=code" +
                "&client_id=" + clientId +
                "&scope=" + scope.replace(" ", "%20") +
                "&redirect_uri=" + redirectUri;

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(java.net.URI.create(url));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @GetMapping("/callback")
    public String callback(@RequestParam("code") String code, Model model, HttpSession session) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            // Basic Auth
            String auth = clientId + ":" + clientSecret;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            headers.set("Authorization", "Basic " + encodedAuth);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("grant_type", "authorization_code");
            body.add("code", code);
            body.add("redirect_uri", redirectUri);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            ResponseEntity<SpotifyTokenResponse> response = restTemplate.postForEntity(
                    "https://accounts.spotify.com/api/token",
                    request,
                    SpotifyTokenResponse.class
            );

            // ✅ Store tokens in session
            session.setAttribute("accessToken", response.getBody().getAccess_token());
            session.setAttribute("refreshToken", response.getBody().getRefresh_token());

            return "redirect:/playlists";

        } catch (Exception e) {
            model.addAttribute("error", "Failed to get access token: " + e.getMessage());
            return "error";
        }
    }

    @GetMapping("/playlists")
    public String getPlaylists(Model model, HttpSession session) {
        String accessToken = (String) session.getAttribute("accessToken");
        if (accessToken == null) {
            model.addAttribute("error", "You must log in first via /login");
            return "error";
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    "https://api.spotify.com/v1/me/playlists",
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            JsonNode root = mapper.readTree(response.getBody());
            JsonNode items = root.get("items");
            List<Map<String,Object>> playlists = mapper.convertValue(
                    items, new TypeReference<List<Map<String,Object>>>() {}
            );

            model.addAttribute("playlists", playlists);
            return "playlists"; // playlists.html
        } catch (Exception e) {
            model.addAttribute("error", "Failed to fetch playlists: " + e.getMessage());
            return "error";
        }
    }

    @GetMapping("/playlist/{id}")
    public String getPlaylistTracks(@PathVariable("id") String playlistId, Model model, HttpSession session) {
        String accessToken = (String) session.getAttribute("accessToken");
        if (accessToken == null) {
            model.addAttribute("error", "You must log in first via /login");
            return "error";
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            List<Map<String,String>> tracks = new ArrayList<>();
            String url = "https://api.spotify.com/v1/playlists/" + playlistId + "/tracks";

            // Loop through paginated results
            while (url != null) {
                ResponseEntity<String> response = restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        String.class
                );

                JsonNode root = mapper.readTree(response.getBody());
                JsonNode items = root.get("items");

                for (JsonNode item : items) {
                    JsonNode trackNode = item.get("track");
                    if (trackNode != null) {
                        Map<String,String> trackMap = new HashMap<>();
                        trackMap.put("name", trackNode.get("name").asText(""));
                        trackMap.put("uri", trackNode.get("uri").asText(""));
                        trackMap.put("artist", trackNode.has("artists") && trackNode.get("artists").size() > 0
                                ? trackNode.get("artists").get(0).get("name").asText("")
                                : "Unknown");
                        tracks.add(trackMap);
                    }
                }

                JsonNode nextNode = root.get("next");
                url = (nextNode.isNull() || nextNode.asText().isEmpty()) ? null : nextNode.asText();
            }

            model.addAttribute("tracks", tracks);
            model.addAttribute("accessToken", accessToken);
            return "tracks"; // tracks.html
        } catch (Exception e) {
            model.addAttribute("error", "Failed to fetch tracks: " + e.getMessage());
            return "error";
        }
    }

    @GetMapping("/player")
    public String showPlayer(@RequestParam(value = "uri", required = false) String trackUri, Model model, HttpSession session) {
        String accessToken = (String) session.getAttribute("accessToken");
        if (accessToken == null) {
            model.addAttribute("error", "You must log in first via /login");
            return "error";
        }

        model.addAttribute("accessToken", accessToken);
        model.addAttribute("trackUri", trackUri != null ? trackUri : "");
        return "player"; // player.html
    }
}
