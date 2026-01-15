package com.kogut.vod_client.controller;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.kogut.vod_client.IdTag;
import com.kogut.vod_client.utils.SceneUtils;
import com.kogut.vod_shared.Video;
import com.kogut.vod_client.service.ApiService;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.kogut.vod_client.model.UserSession;
import com.kogut.vod_client.controller.VideoDetailsController;
import javafx.scene.layout.FlowPane;
import org.springframework.boot.logging.StackTracePrinter;

@IdTag("251210194201183")
public class VideoCatalogController implements Initializable {

    @IdTag("251212210740639")
    private List<Video> videos;

    @FXML
    @IdTag("251212210745951")
    private Button loginButton;

    @FXML
    @IdTag("260107230617524")
    private Label welcomeLabel;

    @IdTag("260112222024888")
    @FXML
    private TextField searchBar;

    @Override
    @IdTag("251210211726443")
    public void initialize(URL location, ResourceBundle resources) {
        this.videos = ApiService.getInstance().getVideos();
        displayVideos(videos);
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            filtervideos(newValue);
        });
        updateLoginButton();
    }

    @FXML
    @IdTag("251212210751884")
    private FlowPane videoPane;

    @IdTag("260109194540374")
    public static final double poster_width = 280;

    @IdTag("260109194640821")
    public static final double poster_height = 420;

    @IdTag("260112205613523")
    @FXML
    private TextField Searchbar;

    @FXML
    @IdTag("251210202038902")
    public void displayVideos(List<Video> list) {
        videoPane.getChildren().clear();
        if (list != null && !list.isEmpty()) {
            for (Video video : list) {

                VBox tile = new VBox();
                tile.getStyleClass().add("video-tile");
                tile.getChildren().add(getPoster(video, poster_width, poster_height));
                videoPane.getChildren().add(tile);
                tile.setOnMouseClicked(event -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/details-view.fxml"));
                        Parent root = loader.load();
                        VideoDetailsController controller = loader.getController();
                        controller.setVideoDetails(video.getId());
                        SceneUtils.KeepSceneSize(event, root);

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                });

                tile.setStyle("-fx-cursor: hand;");
            }
        }
        else {
            System.out.println("No videos found");
        }
    }

    @IdTag("251216191434024")
    public void onVideoClick(ActionEvent event) {
        try {
            Node source = (Node) event.getSource();
            String videoId = source.getUserData().toString();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/details-view.fxml"));
            Parent root = loader.load();

            VideoDetailsController controller = loader.getController();
            controller.setVideoDetails(videoId);

            SceneUtils.KeepSceneSize(event, root);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    @IdTag("251210225437619")
    public void handleLoginButton(ActionEvent event) {

        if (UserSession.getInstance().isLoggedIn()) {
            UserSession.getInstance().logout();
            updateLoginButton();
        } else {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/view/login-view.fxml"));
                SceneUtils.KeepSceneSize(event, root);
                updateLoginButton();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @IdTag("260107214719661")
    private void updateLoginButton() {
        if (UserSession.getInstance().isLoggedIn()) {
            loginButton.setText("Logout");
            welcomeLabel.setText("Welcome, " + UserSession.getInstance().getUserName());
        } else {
            loginButton.setText("Login");
            welcomeLabel.setText("");
        }
    }

    @IdTag("260109225017321")
    public static ImageView getPoster(Video video, double width, double height) {
        String url = "http://localhost:8080/images/" + video.getPosterPath();
        Image posterImage = new Image(url);
        ImageView imageView = new ImageView(posterImage);
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        return imageView;
    }

    @IdTag("260112215539079")
    private void filtervideos(String search) {
        if (search == null || search.isEmpty()) {
            displayVideos(videos);
            return;
        }

        String query = search.toLowerCase();

        List<Video> filteredList = videos.stream()
                .filter(video -> {
                    boolean matchTitle = video.getTitle().toLowerCase().contains(query);
                    boolean matchTags = video.getTags().stream()
                            .anyMatch(tag -> tag.toLowerCase().contains(query));
                    return matchTitle || matchTags;
                })
                .collect(Collectors.toList());
        displayVideos(filteredList);
    }
}
