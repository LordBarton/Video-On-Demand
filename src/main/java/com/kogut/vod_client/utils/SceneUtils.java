package com.kogut.vod_client.utils;

import com.kogut.vod_client.IdTag;
import javafx.event.Event;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

@IdTag("260108165450032")
public class SceneUtils {

    @IdTag("260108165545519")
    public static void KeepSceneSize(Event event, Parent root) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        double currentWidth = stage.getScene().getWidth();
        double currentHeight = stage.getScene().getHeight();

        Scene newScene = new Scene(root, currentWidth, currentHeight);
        KeepStyling(newScene);
        stage.setScene(newScene);
        stage.show();
    }

    @IdTag("260114182134146")
    public static void KeepStyling(Scene scene) {
        String css = SceneUtils.class.getResource("/css/style.css").toExternalForm();
        if (css != null) {
            scene.getStylesheets().add(css);
        }
    }
}
