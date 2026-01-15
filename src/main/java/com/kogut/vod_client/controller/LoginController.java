package com.kogut.vod_client.controller;
import com.kogut.vod_client.service.ApiService;
import com.kogut.vod_client.IdTag;
import com.kogut.vod_client.service.ApiService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import org.springframework.web.bind.annotation.RestController;
import com.kogut.vod_client.utils.*;

import java.io.IOException;

@IdTag("251210171438151")
public class LoginController {

    @FXML
    @IdTag("251212210635401")
    private TextField nameField;

    @FXML
    @IdTag("251212210640204")
    private Button loginButton;

    @FXML
    @IdTag("251212210650893")
    private Label errorLabel;

    @FXML
    @IdTag("251210171617028")
    public void onLoginClick(ActionEvent event) throws IOException {
        String name = nameField.getText();
        if (name == null || "".equals(name)) {
            errorLabel.setText("Please enter your name.");
        }
        boolean result = ApiService.getInstance().login(name);

        if (result) {
            System.out.println("Login successful");
            switchToCatalog(event);
        } else {
            errorLabel.setText("Login failed.");
        }

    }

    @FXML
    @IdTag("251210234334690")
    public void onCatalogClick(ActionEvent event) throws IOException {
        switchToCatalog(event);

    }

    @FXML
    @IdTag("251211003657069")
    private void switchToCatalog(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/video-catalog.fxml"));
        SceneUtils.KeepSceneSize(event, root);
    }
}
