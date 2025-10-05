package controllers;

import com.example.mas_19c_nowicki_piotr_s24667.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.EnemyType;
import model.Party;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuController implements Initializable {



    @FXML
    private Label partyNameLabel;

    @FXML
    private Label areaLabel;

    @FXML
    private Label levelLabel;

    @FXML
    private Label sizeLabel;

    @FXML
    private TableView<EnemyType> enemiesTableView;

    @FXML
    private TableColumn<EnemyType, String> nameColumn;

    @FXML
    private TableColumn<EnemyType, Integer> DMGColumn;

    @FXML
    private TableColumn<EnemyType, Integer> HPColumn;


    @FXML
    protected void onPrepareForFightButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Party selection");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onQuickFightButtonClick(ActionEvent event) throws IOException {
        if(Party.getPreviouslyUsedParty() != null){
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fight-beginning.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Fight");
            stage.setScene(scene);
            stage.show();
        }else{
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("no-previous-party.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.WINDOW_MODAL);
            Stage originalStage = (Stage)((Node) event.getSource()).getScene().getWindow();
            popupStage.initOwner(originalStage);
            popupStage.setTitle("Error");
            popupStage.setScene(scene);
            popupStage.showAndWait();
        }
    }
    @FXML
    protected void onQuitButtonClick(ActionEvent event) {
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, String>("name"));
        DMGColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, Integer>("attackDamage"));
        HPColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, Integer>("HP"));
        if(Party.getPreviouslyUsedParty() != null){
            partyNameLabel.setText(Party.getPreviouslyUsedParty().getName());
            areaLabel.setText("Party's current area: " + Party.getPreviouslyUsedParty().getArea().getName());
            levelLabel.setText("Required party member level: " + Party.getPreviouslyUsedParty().getArea().getRequiredLevelForEachCharacter());
            sizeLabel.setText("Required party size: " + Party.getPreviouslyUsedParty().getArea().getRequiredPartySize());
            enemiesTableView.getItems().addAll(Party.getPreviouslyUsedParty().getArea().getEnemyTypes());
        }
    }
}