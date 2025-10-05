package controllers;

import com.example.mas_19c_nowicki_piotr_s24667.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Area;
import model.Character;
import model.EnemyType;
import model.ObjectPlus;
import model.Party;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ResourceBundle;

public class AreaSelectionController implements Initializable {

    private Party selectedParty;
    @FXML
    private Button fightButton;

    @FXML
    private ChoiceBox<ObjectPlus> areaChoiceBox;

    @FXML
    private TableView<EnemyType> enemiesTableView;

    @FXML
    private TableColumn<EnemyType, String> nameColumn;

    @FXML
    private TableColumn<EnemyType, Integer> DMGColumn;

    @FXML
    private TableColumn<EnemyType, Integer> HPColumn;

    @FXML
    private Label requiredLevelLabel;

    @FXML
    private Label requiredPartySizeLabel;

    //Checks if all requirements are met. If requirements are met, opens window with fight information, if not, shows error message.
    @FXML
    protected void onFightButtonClick(ActionEvent event) throws IOException {
        if(selectedParty.getCharacters().size() >= ((Area)areaChoiceBox.getValue()).getRequiredPartySize()){
            boolean allCharactersHighEnoughLevel = true;
            for(Character c: selectedParty.getCharacters()){
                if(c.getLevel() < ((Area) areaChoiceBox.getValue()).getRequiredLevelForEachCharacter()){
                    FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-not-leveled.fxml"));
                    Scene scene = new Scene(fxmlLoader.load());
                    Stage popupStage = new Stage();
                    popupStage.initModality(Modality.WINDOW_MODAL);
                    Stage originalStage = (Stage)((Node) event.getSource()).getScene().getWindow();
                    popupStage.initOwner(originalStage);
                    popupStage.setTitle("Error");
                    popupStage.setScene(scene);
                    popupStage.showAndWait();
                    allCharactersHighEnoughLevel = false;
                    break;
                }
            }
            if(allCharactersHighEnoughLevel){
                selectedParty.setArea((Area) areaChoiceBox.getValue());
                Party.setPreviouslyUsedParty(selectedParty);
                ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fight-beginning.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
                stage.setTitle("Fight");
                stage.setScene(scene);
                stage.show();
            }
        }else{
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-not-large-enough.fxml"));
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
    protected void onBackButtonClick(ActionEvent event) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Party selection");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onCancelButtonClick(ActionEvent event) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Main menu");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(ObjectPlus.checkIfExtentExists(Area.class)){
            try {
                for(ObjectPlus o: ObjectPlus.getExtent(Area.class)){
                    if(!areaChoiceBox.getItems().contains(o))
                        areaChoiceBox.getItems().add(o);
                }
                areaChoiceBox.setOnAction(this::refreshTable);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        nameColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, String>("name"));
        DMGColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, Integer>("attackDamage"));
        HPColumn.setCellValueFactory(new PropertyValueFactory<EnemyType, Integer>("HP"));
        if(areaChoiceBox.getValue() != null){
            enemiesTableView.getItems().addAll(((Area) areaChoiceBox.getValue()).getEnemyTypes());
            requiredLevelLabel.setText("Required party member level: " + ((Area) areaChoiceBox.getValue()).getRequiredLevelForEachCharacter());
            requiredPartySizeLabel.setText("Required party size: " + ((Area) areaChoiceBox.getValue()).getRequiredPartySize());
        }
        areaChoiceBox.setOnAction(this::refreshTable);
    }

    private void refreshTable(ActionEvent event){
        if(areaChoiceBox.getValue() != null){
            fightButton.setDisable(false);
            Area area = (Area) areaChoiceBox.getValue();
            requiredLevelLabel.setText("Required party member level: " + area.getRequiredLevelForEachCharacter());
            requiredPartySizeLabel.setText("Required party size: " + area.getRequiredPartySize());
            enemiesTableView.getItems().clear();
            enemiesTableView.getItems().addAll(((Area) areaChoiceBox.getValue()).getEnemyTypes());
        }else{
            requiredLevelLabel.setText("");
            requiredPartySizeLabel.setText("");
            enemiesTableView.getItems().clear();
            fightButton.setDisable(true);
        }
    }
    protected void setSelectedParty(Party selectedParty){
        this.selectedParty = selectedParty;
    }
}