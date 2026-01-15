package com.kogut.vod_client;
import com.kogut.vod_client.IdTag;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;

@IdTag("251209160243751")
public class ClientApplication extends Application {

    @IdTag("251209164812927")
    public void start(Stage stage) throws Exception {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/video-catalog.fxml"));
            Scene scene = new Scene(root, 1280, 720);
            stage.setTitle("VOD Client");
            stage.setScene(scene);
            stage.setMinWidth(800);
            stage.setMinHeight(600);
            try {
                String css = getClass().getResource("/css/style.css").toExternalForm();
                scene.getStylesheets().add(css);
            } catch (Exception e) {
                System.out.println("Failed to load Stylesheet: " + e.getMessage());
            }
            stage.show();
        } catch (IOException e) {
            System.out.println("failed to load FXML: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    @IdTag("251209165408002")
    public static void main(String[] args) {
        launch(args);
    }
}