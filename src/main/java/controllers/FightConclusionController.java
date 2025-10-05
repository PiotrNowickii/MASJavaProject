package controllers;

import com.example.mas_19c_nowicki_piotr_s24667.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.Character;
import model.EnemyType;
import model.FightHistory;
import model.ObjectPlus;
import model.Party;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class FightConclusionController {

    private EnemyType enemyType;
    @FXML
    private Label fightLabel;

    @FXML
    private Label goldLabel;

    @FXML
    private Label EXPLabel;

    @FXML
    protected void onOkButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Main menu");
        stage.setScene(scene);
        stage.show();
    }


    protected void setEnemyType(EnemyType enemyType) throws IOException {
        this.enemyType = enemyType;
        FightHistory fight = Party.getPreviouslyUsedParty().fightEnemy(enemyType);
        Party.getPreviouslyUsedParty().setGold(Party.getPreviouslyUsedParty().getGold() + fight.getGoldGained());
        for(Character c: Party.getPreviouslyUsedParty().getCharacters()){
            c.setEXP(c.getEXP()+fight.getExpPerCharacterGained());
        }
        ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream("save.txt")));
        if(fight.getPartyWon())
            fightLabel.setText("The party has won!");
        else
            fightLabel.setText("The party has lost...");
        goldLabel.setText("Earned gold: " + fight.getGoldGained());
        EXPLabel.setText("Earned EXP per party member: " + fight.getExpPerCharacterGained());



    }
}