package com.kogut.vod_client.controller;
import com.kogut.vod_client.IdTag;
import com.kogut.vod_client.utils.SceneUtils;
import com.kogut.vod_shared.Video;
import com.kogut.vod_client.service.ApiService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.kogut.vod_client.model.UserSession;
import com.kogut.vod_client.controller.VideoCatalogController.*;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import com.kogut.vod_client.controller.StreamingPlayerController;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

@IdTag("251216185351499")
public class VideoDetailsController {

    @IdTag("251216185458470")
    private Video video;

    @IdTag("251216185843988")
    private String id;

    @IdTag("251216203008090")
    @FXML
    private Label title;

    @IdTag("251216210116283")
    @FXML
    private Label description;

    @IdTag("251216210353193")
    @FXML
    private Label length;

    @IdTag("251216212854616")
    @FXML
    private Button play;

    @IdTag("260108154042790")
    @FXML
    private Button backbtn;

    @IdTag("260108161505908")
    @FXML
    private Label errorLabel;

    @IdTag("260109230539506")
    @FXML
    private StackPane posterVbox;

    @IdTag("260112225720539")
    @FXML
    private Label tags;

    @IdTag("260114215739365")
    @FXML
    private GridPane similar_videosPane;

    @IdTag("251216200406694")
    public void setVideoDetails(String id) {
        this.id = id;
        this.video = ApiService.getInstance().getVideoDetails(this.id);
        if (this.video != null) {
            this.displayDetails(this.video);
            this.showsimilar(this.video);
        } else {
            title.setText("Video Not Found");
        }
    }

    @IdTag("251216202415165")
    public void displayDetails(Video video) {
        ImageView poster = VideoCatalogController.getPoster(video, 300, 450);
        posterVbox.getChildren().add(poster);
        title.setText(video.getTitle());
        description.setText(video.getDescription());
        length.setText(video.getLength());
        if (video.getTags() != null) {
            tags.setText(String.join(", ", video.getTags()));
        }
    }


    @IdTag("251216212742883")
    public void onPlayClick(ActionEvent event) {
        if (UserSession.getInstance().isLoggedIn()) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/video-player.fxml"));
                Parent root = loader.load();

                StreamingPlayerController controller = loader.getController();
                controller.setupVideo(this.id);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                double width = stage.getScene().getWidth();
                Scene scene = new Scene(root, 1280, 720);
                SceneUtils.KeepStyling(scene);
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            errorLabel.setText("Login Required");
        }
    }

    @IdTag("260108154220757")
    public void handleBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/video-catalog.fxml"));
            Parent root = loader.load();
            SceneUtils.KeepSceneSize(event, root);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @IdTag("260114215344056")
    public void showsimilar(Video video1) {
        similar_videosPane.getChildren().clear();
        List<String> og_tags = video1.getTags();
        List<Video> videos = ApiService.getInstance().getVideos();

        List<Video> similarVideos = videos.stream()
                .filter(v -> !v.getId().equals(video1.getId()))
                .filter(v -> v.getTags().stream().anyMatch(og_tags::contains))
                .limit(3)
                .collect(Collectors.toList());

        int column = 0;
        for (Video video : similarVideos) {
            VBox tile = new VBox();
            ImageView poster = VideoCatalogController.getPoster(video, 100, 150);
            tile.getChildren().add(poster);

            tile.setOnMouseClicked(event -> {
                setVideoDetails(video.getId());
            });

            tile.getStyleClass().add("similar");
            similar_videosPane.add(tile, column, 0);
            column++;
        }
    }
}
