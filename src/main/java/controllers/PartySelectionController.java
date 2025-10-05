package controllers;

import com.example.mas_19c_nowicki_piotr_s24667.MainApplication;
import javafx.beans.property.SimpleStringProperty;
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
import model.Character;
import model.ObjectPlus;
import model.Party;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ResourceBundle;

public class PartySelectionController implements Initializable {

    @FXML
    private Label partyName;

    @FXML
    private Label goldLabel;

    @FXML
    private ChoiceBox<ObjectPlus> partySelectionChoiceBox;

    @FXML
    private TableView<Character> partyMemberInfoTable;

    @FXML
    private TableColumn<Character, String> nameColumn;

    @FXML
    private TableColumn<Character, String> classColumn;

    @FXML
    private TableColumn<Character, Integer> levelColumn;

    @FXML
    private TableColumn<Character, Integer> HPColumn;

    @FXML
    private Button deletePartyButton;

    @FXML
    private Button manageCharactersButton;

    @FXML
    private Button continueButton;

    @FXML
    protected void onCreatePartyButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-creation.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.WINDOW_MODAL);
        CreatePartyController createPartyController = fxmlLoader.getController();
        createPartyController.setPartySelectionController(this);
        Stage originalStage = (Stage)((Node) event.getSource()).getScene().getWindow();
        popupStage.initOwner(originalStage);
        popupStage.setTitle("Error");
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    @FXML
    protected void onDeletePartyButtonClick(ActionEvent event) throws IOException, ClassNotFoundException {
        if(partySelectionChoiceBox.getValue() != null){
            Party party = (((Party)partySelectionChoiceBox.getValue()));
            if(party.getCharacters().isEmpty()) {
                party.deleteParty();
                ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
                refreshChoiceBox();
            }
            else{
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-has-members.fxml"));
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
    }

    @FXML
    protected void onManageCharactersButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("manage-characters.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        ManageCharactersController manageCharactersController = fxmlLoader.getController();
        if(partySelectionChoiceBox.getValue() != null){
            Party party = ((Party) partySelectionChoiceBox.getValue());
            manageCharactersController.setSelectedParty(party);
        }
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Manage characters");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onContinueButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("area-selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        AreaSelectionController areaSelectionController = fxmlLoader.getController();
        if(partySelectionChoiceBox.getValue() != null){
            Party party = ((Party) partySelectionChoiceBox.getValue());
            areaSelectionController.setSelectedParty(party);
        }
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Area selection");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onCancelButtonClick(ActionEvent event) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Main Menu");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(ObjectPlus.checkIfExtentExists(Party.class)){
            try {
                for(ObjectPlus o: ObjectPlus.getExtent(Party.class)){
                    if(!partySelectionChoiceBox.getItems().contains(o))
                        partySelectionChoiceBox.getItems().add(o);
                }
                partySelectionChoiceBox.setOnAction(this::refreshTable);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        nameColumn.setCellValueFactory(new PropertyValueFactory<Character, String>("name"));
        classColumn.setCellValueFactory(cell ->{
                if(cell.getValue() != null)
                    return new SimpleStringProperty(cell.getValue().getClass().getSimpleName());
                else
                    return new SimpleStringProperty("");
                });
        levelColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("level"));
        HPColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("HP"));
        if(partySelectionChoiceBox.getValue() != null){
            partyMemberInfoTable.getItems().addAll(((Party)partySelectionChoiceBox.getValue()).getCharacters());
            partyName.setText(((Party) partySelectionChoiceBox.getValue()).getName());
            goldLabel.setText("Owned gold: " + ((Party)partySelectionChoiceBox.getValue()).getGold());
        }
        partySelectionChoiceBox.setOnAction(this::refreshTable);
    }
    protected void refreshTable(ActionEvent event){
        if(partySelectionChoiceBox.getValue() != null){
            deletePartyButton.setDisable(false);
            manageCharactersButton.setDisable(false);
            continueButton.setDisable(false);
            ObjectPlus selectedParty = partySelectionChoiceBox.getValue();
            partyName.setText(((Party) selectedParty).getName());
            goldLabel.setText("Owned gold: " + ((Party)selectedParty).getGold());
            partyMemberInfoTable.getItems().clear();
            partyMemberInfoTable.getItems().addAll(((Party)partySelectionChoiceBox.getValue()).getCharacters());
        }
        else{
            partyMemberInfoTable.getItems().clear();
            deletePartyButton.setDisable(true);
            manageCharactersButton.setDisable(true);
            continueButton.setDisable(false);
        }
    }

    protected void refreshChoiceBox() throws ClassNotFoundException {
        for(ObjectPlus o: ObjectPlus.getExtent(Party.class)){
            if(!partySelectionChoiceBox.getItems().contains(o))
                partySelectionChoiceBox.getItems().add(o);

        }
        for(ObjectPlus o: partySelectionChoiceBox.getItems()){
            if(!ObjectPlus.getExtent(Party.class).contains(o)){
                partyName.setText("");
                goldLabel.setText("");
                partySelectionChoiceBox.getSelectionModel().clearSelection();
                partySelectionChoiceBox.getItems().remove(o);
                break;
            }
        }
    }
}