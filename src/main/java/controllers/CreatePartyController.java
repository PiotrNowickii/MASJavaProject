package controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.ObjectPlus;
import model.Party;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ResourceBundle;

public class CreatePartyController implements Initializable {

    private PartySelectionController partySelectionController;
    @FXML
    private TextField nameTextField;
    @FXML
    private Button createPartyButton;

    @FXML
    protected void onCreatePartyButtonClick(ActionEvent event) throws ClassNotFoundException, IOException {
        Party.createNewParty(nameTextField.getText());
        ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
        partySelectionController.refreshChoiceBox();
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void onCancelButtonClick(ActionEvent event){
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    protected void setPartySelectionController(PartySelectionController partySelectionController) {
        this.partySelectionController = partySelectionController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String s, String t1) {
                createPartyButton.setDisable(t1.isEmpty());
            }
        });
    }
}