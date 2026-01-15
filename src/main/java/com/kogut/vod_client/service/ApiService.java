package com.kogut.vod_client.service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kogut.vod_client.IdTag;
import com.kogut.vod_client.model.UserSession;
import com.kogut.vod_shared.Video;

import java.util.List;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@IdTag("251209184007931")
public class ApiService {

    @IdTag("251212210849187")
    private static ApiService instance;

    @IdTag("251212210856091")
    private ApiService() {}

    @IdTag("251211015119780")
    public static ApiService getInstance() {
        if (instance == null) {
            instance = new ApiService();
        }
        return instance;
    }

    @IdTag("251212210911183")
    private final HttpClient client = HttpClient.newHttpClient();

    @IdTag("251212210917349")
    private final String url = "http://localhost:8080";

    @IdTag("260112203937821")
    private final ObjectMapper mapper = new ObjectMapper();

    @IdTag("251209230047907")
    public boolean login(String name) {
            String jsonString = "{\"name\": \"" + name + "\"}";
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url + "/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonString))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                UserSession.getInstance().setUserName(name);
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @IdTag("251210194425856")
    public List<Video> getVideos() {
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<Video>> typeRef = new TypeReference<List<Video>>() {};

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url + "/videos"))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                List<Video> videos = mapper.readValue(response.body(), typeRef);
                return videos;
            } else {
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @IdTag("251216183823762")
    public Video getVideoDetails(String id) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url + "/videos/" + id))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return mapper.readValue(response.body(), Video.class);
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @IdTag("251222162010049")
    public String getStream(String id) {
        Video video = getVideoDetails(id);
        if (video != null) {
            String videourl = url + "/videos/" + "stream/" + video.getId();
            return videourl;
        }
        return null;
    }
}
