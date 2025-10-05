package controllers;

import com.example.mas_19c_nowicki_piotr_s24667.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.EnemyType;
import model.Party;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class FightBeginningController implements Initializable {

    private EnemyType enemyType;
    @FXML
    private Label encounteredLabel;

    @FXML
    protected void onContinueButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fight-conclusion.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        FightConclusionController fightConclusionController = fxmlLoader.getController();
        fightConclusionController.setEnemyType(enemyType);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Fight");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Random random = new Random();
        enemyType = Party.getPreviouslyUsedParty().getArea().getEnemyTypes().get(random.nextInt(Party.getPreviouslyUsedParty().getArea().getEnemyTypes().size()));
        encounteredLabel.setText("The party has encountered: " + enemyType.getName());
    }
}