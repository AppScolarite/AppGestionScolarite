package Application.Controllers;

import Application.Navigator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class LandingController implements Initializable {

    @FXML
    private Button btnClose;

    @FXML
    private ProgressBar progressBar;

    public void goTologin() {
        Navigator.open("Login", StageStyle.UNDECORATED);
    }

    @FXML
    public void btnClose_Click() {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(progressBar.progressProperty(), 0)),
                new KeyFrame(Duration.seconds(10), e -> {
                    goTologin();
                    btnClose_Click();
                }, new KeyValue(progressBar.progressProperty(), 1))
        );
        timeline.play();
    }
}
