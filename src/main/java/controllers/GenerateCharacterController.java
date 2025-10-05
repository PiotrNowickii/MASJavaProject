package controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Character;
import model.ObjectPlus;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ResourceBundle;

public class GenerateCharacterController implements Initializable {

    private ManageCharactersController manageCharactersController;
    @FXML
    private TextField nameTextField;
    @FXML
    private Button generateCharacterButton;
    @FXML
    private ChoiceBox<String> characterClassChoiceBox;

    @FXML
    protected void onGenerateCharacterButtonClick(ActionEvent event) throws ClassNotFoundException, IOException {
        Character.generateCharacter(nameTextField.getText(), characterClassChoiceBox.getSelectionModel().getSelectedItem());
        ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
        manageCharactersController.refreshUnassignedTable();
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void onCancelButtonClick(ActionEvent event) {
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String[] classes = {"Archer", "Fire mage", "Water mage", "Warrior", "Cleric", "Paladin", "Rouge", "Berserker"};
        characterClassChoiceBox.getItems().addAll(classes);
        characterClassChoiceBox.setOnAction(this::checkIfButtonShouldBeEnabled);
        nameTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String s, String t1) {
                if(characterClassChoiceBox.getSelectionModel().getSelectedItem() != null)
                    generateCharacterButton.setDisable(t1.isEmpty());
            }
        });
    }
    private void checkIfButtonShouldBeEnabled(ActionEvent event){
        if(!nameTextField.getText().isEmpty())
            generateCharacterButton.setDisable(false);
    }
    protected void setManageCharactersController(ManageCharactersController manageCharactersController){
        this.manageCharactersController = manageCharactersController;
    }
}