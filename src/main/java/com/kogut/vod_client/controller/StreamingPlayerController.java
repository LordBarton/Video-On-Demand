package com.kogut.vod_client.controller;

import com.kogut.vod_client.service.ApiService;
import com.kogut.vod_client.utils.SceneUtils;
import com.kogut.vod_server.IdTag;
import com.kogut.vod_server.controller.VideoController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

@IdTag("251222232734890")
public class StreamingPlayerController {

    @IdTag("251228220006876")
    @FXML
    private MediaView mediaView;

    @IdTag("251228220107947")
    @FXML
    private Button btnPlay;

    @IdTag("251228220135295")
    @FXML
    private Label lblDuration;

    @IdTag("251228222152991")
    @FXML
    private Button btnBack;

    @IdTag("260107182614516")
    @FXML
    private Slider slider;

    @IdTag("260107234443509")
    private String videoId;

    @IdTag("260109203130331")
    @FXML
    private StackPane videoContainer;

    @IdTag("260109213657391")
    @FXML
    private Slider volumeSlider;

    @IdTag("251228222807540")
    @FXML
    void handleBack(MouseEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/details-view.fxml"));

            Parent root = loader.load();
            VideoDetailsController controller = loader.getController();
            controller.setVideoDetails(this.videoId);
            SceneUtils.KeepSceneSize(event, root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @IdTag("251228222841658")
    @FXML
    void handlePlay(MouseEvent event) {
        if (mediaPlayer == null) {
            return;
        }
        String status = mediaPlayer.getStatus().toString();
        if (mediaPlayer.getCurrentTime().toMillis() >= mediaPlayer.getTotalDuration().toMillis()) {
            mediaPlayer.seek(Duration.ZERO);
            mediaPlayer.play();
            btnPlay.setText("Pause");
        }
        else if (status.equals("PLAYING")) {
            mediaPlayer.pause();
            btnPlay.setText("Play");
        } else {
            mediaPlayer.play();
            btnPlay.setText("Pause");
        }
    }

    @IdTag("251228230444819")
    private MediaPlayer mediaPlayer;

    @IdTag("251228224057845")
    public void setupVideo(String id) {
        String url = ApiService.getInstance().getStream(id);
        try {
            Media media = new Media(url);
            this.mediaPlayer = new MediaPlayer(media);
            this.mediaView.setMediaPlayer(this.mediaPlayer);
            this.videoId = id;

            mediaPlayer.currentTimeProperty().addListener((observable, oldValue, newValue) -> {
                slider.setValue(newValue.toSeconds());
                lblDuration.setText(formattimestamp(newValue, mediaPlayer.getTotalDuration()));
            });
            mediaPlayer.setOnReady(() -> {
                Duration totalDuration = media.getDuration();
                slider.setValue(0);
                volumeSlider.setValue(0.5);
                slider.setMax(totalDuration.toSeconds());
                lblDuration.setText(formattimestamp(Duration.ZERO, mediaPlayer.getTotalDuration()));
            });
            mediaView.fitWidthProperty().bind(videoContainer.widthProperty());
            mediaView.fitHeightProperty().unbind();
            videoContainer.setMinHeight(200);

            Rectangle clip = new Rectangle();
            clip.widthProperty().bind(videoContainer.widthProperty());
            clip.heightProperty().bind(videoContainer.heightProperty());
            videoContainer.setClip(clip);

            if (volumeSlider != null) {
                volumeSlider.setMin(0.0);
                volumeSlider.setMax(1.0);
                mediaPlayer.setVolume(volumeSlider.getValue());

                volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
                    if (mediaPlayer != null) {
                        mediaPlayer.setVolume(newValue.doubleValue());
                    }
                });
            }
            mediaView.setPreserveRatio(true);
            mediaPlayer.setAutoPlay(true);

            mediaPlayer.setOnEndOfMedia(() -> {
                btnPlay.setText("Play");
            });

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @IdTag("260107175402140")
    @FXML
    private void sliderPressed(MouseEvent event) {
        mediaPlayer.seek(Duration.seconds(slider.getValue()));
    }

    @IdTag("260108210421829")
    private String formattimestamp(Duration elapsed, Duration total) {
        return String.format("Duration: %s / %s", timestamp(elapsed), timestamp(total));
    }

    @IdTag("260107192539033")
    private String timestamp(Duration elapsed) {
        if (elapsed == null) return "00:00";
        int intseconds = (int) (elapsed.toSeconds());
        int minutes = intseconds / 60;
        int seconds = intseconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
