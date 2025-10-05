package com.example.mas_19c_nowicki_piotr_s24667;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.*;
import model.Character;

import java.io.*;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Main menu");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) throws ClassNotFoundException, IOException {
        File save = new File("save.txt");
        if (!save.exists()) {
            Weapon weapon1 = new Weapon("Sword", 7);
            Weapon weapon2 = new Weapon("Axe", 8);
            Weapon weapon3 = new Weapon("Hammer", 9);
            Weapon weapon4 = new Weapon("Bow", 6);
            Weapon weapon5 = new Weapon("Crossbow", 7);
            Weapon weapon6 = new Weapon("Knife", 3);
            Weapon weapon7 = new Weapon("Stick", 1);
            Weapon weapon8 = new Weapon("Wand", 2);
            Weapon weapon9 = new Weapon("Great sword", 9);
            Weapon weapon10 = new Weapon("Halberd", 7);
            Party p1 = new Party("Band of the Eagle", 84);
            Warrior w1 = new Warrior("Greg", 7, 1, 57, 13, 6, 8, weapon1, 10);
            Archer a1 = new Archer("Isaak", 3, 9, 26, 3, 4, 8, weapon4, 0.1f);
            Archer a2 = new Archer("Milo", 5, 12, 37, 1, 2, 10, weapon5, 0.1f);
            Berserker b1 = new Berserker("Reed", 11, 1, 55, 20, 1, 4, weapon2, 10);
            Paladin pa1 = new Paladin("Elle", 10, 71, 65, 17, 9, 4, weapon3, 5, 15, "Jaya");
            Cleric c1 = new Cleric("Fifson", 4, 13, 26, 4, 14, 6, weapon6, 15);
            Rouge r1 = new Rouge("Dilan", 98, 1, 989, 98, 98,98,weapon9,4);
            Area area1 = new Area("Forest", 1, 1);
            Area area2 = new Area("Desert", 5, 3);
            Area area3 = new Area("Hills", 10, 3);
            EnemyType e1 = EnemyType.createEnemyType("Orc", 32, 100, area1);
            EnemyType e2 = EnemyType.createEnemyType("Troll", 12, 56, area1);
            EnemyType e3 = EnemyType.createEnemyType("Slime", 2, 10, area1);
            EnemyType e4 = EnemyType.createEnemyType("Goblin", 6, 21, area1);
            EnemyType e5 = EnemyType.createEnemyType("Dragon", 87, 200, area3);
            EnemyType e6 = EnemyType.createEnemyType("CactiMan", 41, 111, area2);
            EnemyType e7 = EnemyType.createEnemyType("Rat", 1, 2, area2);
            w1.setParty(p1);
            a1.setParty(p1);
            a2.setParty(p1);
            ObjectPlus.writeExtents(new ObjectOutputStream(new FileOutputStream(save)));
        }
        else{
            ObjectPlus.readExtents(new ObjectInputStream(new FileInputStream(save)));
            if(ObjectPlus.checkIfExtentExists(FightHistory.class)){
                Party.setPreviouslyUsedParty(((FightHistory)(ObjectPlus.getExtent(FightHistory.class).getLast())).getParty());
            }
        }
        launch();
    }
}