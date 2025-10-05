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

public class ManageCharactersController implements Initializable{

    private Party selectedParty;

    @FXML
    private Button removeSelectedCharacterFromPartyButton;

    @FXML
    private Button recruitSelectedCharacterToPartyButton;

    @FXML
    private Label partyName;

    @FXML
    private Label partyGoldLabel;

    @FXML
    private Label recruitmentCostLabel;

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
    private TableView<Character> unassignedCharacterInfoTable;

    @FXML
    private TableColumn<Character, String> unassignedNameColumn;

    @FXML
    private TableColumn<Character, String> unassignedClassColumn;

    @FXML
    private TableColumn<Character, Integer> unassignedLevelColumn;

    @FXML
    private TableColumn<Character, Integer> unassignedHPColumn;

    @FXML
    protected void onRemoveSelectedCharacterFromPartyButtonClick() throws IOException {
        selectedParty.removeCharacter(partyMemberInfoTable.getSelectionModel().getSelectedItem());
        ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
        recruitmentCostLabel.setText("Recruitment price: " + Character.getCostToRecruit(selectedParty));
        partyMemberInfoTable.getItems().clear();
        partyMemberInfoTable.getItems().addAll(selectedParty.getCharacters());
        partyMemberInfoTable.getSelectionModel().clearSelection();
        removeSelectedCharacterFromPartyButton.setDisable(true);
        unassignedCharacterInfoTable.getItems().clear();
        try {
            for(ObjectPlus o: ObjectPlus.getExtent(Character.class)){
                if(((Character)o).getParty() == null){
                    unassignedCharacterInfoTable.getItems().add((Character) o);
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void onRecruitSelectedCharacterToPartyButtonClick(ActionEvent event) throws IOException {
        if(selectedParty.getGold() >= Character.getCostToRecruit(selectedParty)){
            if(selectedParty.getCharacters().size() < Party.getPartyMemberCapacity()){
                selectedParty.setGold(selectedParty.getGold() - Character.getCostToRecruit(selectedParty));
                selectedParty.addCharacter(unassignedCharacterInfoTable.getSelectionModel().getSelectedItem());
                ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
                partyGoldLabel.setText("Owned gold: "+ selectedParty.getGold());
                recruitmentCostLabel.setText("Recruitment price: " + Character.getCostToRecruit(selectedParty));
                partyMemberInfoTable.getItems().clear();
                partyMemberInfoTable.getItems().addAll(selectedParty.getCharacters());
                recruitSelectedCharacterToPartyButton.setDisable(true);
                unassignedCharacterInfoTable.getItems().clear();
                unassignedCharacterInfoTable.getSelectionModel().clearSelection();
                try {
                    for(ObjectPlus o: ObjectPlus.getExtent(Character.class)){
                        if(((Character)o).getParty() == null){
                            unassignedCharacterInfoTable.getItems().add((Character) o);
                        }
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            else{
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-is-full.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Stage popupStage = new Stage();
                popupStage.initModality(Modality.WINDOW_MODAL);
                Stage originalStage = (Stage)((Node) event.getSource()).getScene().getWindow();
                popupStage.initOwner(originalStage);
                popupStage.setTitle("Error");
                popupStage.setScene(scene);
                popupStage.showAndWait();
            }
        }else{
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-doesn't-have-enough-gold.fxml"));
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
    protected void onBackButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("party-selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Party selection");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onGenerateCharacterButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("generate-character.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        GenerateCharacterController generateCharacterController = fxmlLoader.getController();
        generateCharacterController.setManageCharactersController(this);
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.WINDOW_MODAL);
        Stage originalStage = (Stage)((Node) event.getSource()).getScene().getWindow();
        popupStage.initOwner(originalStage);
        popupStage.setTitle("Generate character");
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    protected void setSelectedParty(Party selectedParty){
        this.selectedParty = selectedParty;
        partyMemberInfoTable.getItems().addAll(selectedParty.getCharacters());
        partyName.setText(selectedParty.getName());
        partyGoldLabel.setText("Owned gold: "+ selectedParty.getGold());
        recruitmentCostLabel.setText("Recruitment price: " + Character.getCostToRecruit(selectedParty));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameColumn.setCellValueFactory(new PropertyValueFactory<Character, String>("name"));
        classColumn.setCellValueFactory(cell ->{
            if(cell.getValue() != null)
                return new SimpleStringProperty(cell.getValue().getClass().getSimpleName());
            else
                return new SimpleStringProperty("");
        });
        levelColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("level"));
        HPColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("HP"));
        if(selectedParty != null)
            partyMemberInfoTable.getItems().addAll(selectedParty.getCharacters());
        unassignedNameColumn.setCellValueFactory(new PropertyValueFactory<Character, String>("name"));
        unassignedClassColumn.setCellValueFactory(cell ->{
            if(cell.getValue() != null)
                return new SimpleStringProperty(cell.getValue().getClass().getSimpleName());
            else
                return new SimpleStringProperty("");
        });
        unassignedLevelColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("level"));
        unassignedHPColumn.setCellValueFactory(new PropertyValueFactory<Character, Integer>("HP"));
        try {
            for(ObjectPlus o: ObjectPlus.getExtent(Character.class)){
                if(((Character)o).getParty() == null){
                    unassignedCharacterInfoTable.getItems().add((Character) o);
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        partyMemberInfoTable.setOnMouseClicked(mouseEvent -> {
            unlockRemoveButton();
        });
        unassignedCharacterInfoTable.setOnMouseClicked(mouseEvent -> {
            unlockRecruitButton();
        });
    }
    protected void unlockRemoveButton(){
        if(partyMemberInfoTable.getSelectionModel().getSelectedItem() != null)
            removeSelectedCharacterFromPartyButton.setDisable(false);
    }
    protected void unlockRecruitButton(){
        if(unassignedCharacterInfoTable.getSelectionModel().getSelectedItem() != null)
            recruitSelectedCharacterToPartyButton.setDisable(false);
    }
    protected void refreshUnassignedTable(){
        unassignedCharacterInfoTable.getItems().clear();
        unassignedCharacterInfoTable.getSelectionModel().clearSelection();
        try {
            for(ObjectPlus o: ObjectPlus.getExtent(Character.class)){
                if(((Character)o).getParty() == null){
                    unassignedCharacterInfoTable.getItems().add((Character) o);
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}