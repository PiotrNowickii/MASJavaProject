package model;

import java.util.Random;

public abstract class Character extends ObjectPlus {
    private String name;
    private int level;
    private int EXP;
    private int HP;
    private int strength;
    private int intelligence;
    private int agility;
    private static int costToRecruit;
    private Weapon weaponUsed;
    private Party party;

    public Character(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed) {
        super();
        setName(name);
        setLevel(level);
        setEXP(EXP);
        setHP(HP);
        setStrength(strength);
        setIntelligence(intelligence);
        setAgility(agility);
        setWeaponUsed(weaponUsed);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name can't be empty or null");
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if(level <= 0) throw new IllegalArgumentException("Level can't be equal or smaller than zero");
        if(level > 99) throw new IllegalArgumentException("Can't exceed maximum level cap");
        this.level = level;
    }

    public int getEXP() {
        return EXP;
    }

    public void setEXP(int EXP) {
        if(EXP < 0) throw new IllegalArgumentException("EXP can't be smaller than zero");
        if(EXP > 999)
            this.EXP = 999;
        else
            this.EXP = EXP;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        if(HP <= 0) throw new IllegalArgumentException("HP can't be equal or smaller than zero");
        if(HP > 999)
            this.HP = 999;
        else
            this.HP = HP;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        if(strength <= 0) throw new IllegalArgumentException("Strength can't be equal or smaller than zero");
        if(strength > 99) throw new IllegalArgumentException("Can't exceed maximum strength cap");
        this.strength = strength;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        if(intelligence <= 0) throw new IllegalArgumentException("Intelligence can't be equal or smaller than zero");
        if(intelligence > 99) throw new IllegalArgumentException("Can't exceed maximum intelligence cap");
        this.intelligence = intelligence;
    }

    public int getAgility() {
        return agility;
    }

    public void setAgility(int agility) {
        if(agility <= 0) throw new IllegalArgumentException("Agility can't be equal or smaller than zero");
        if(agility > 99) throw new IllegalArgumentException("Can't exceed maximum agility cap");
        this.agility = agility;
    }

    public static int getCostToRecruit(Party party) {
        costToRecruit = calculateCostToRecruit(party);
        return costToRecruit;
    }

    public Weapon getWeaponUsed() {
        return weaponUsed;
    }

    public void setWeaponUsed(Weapon weaponUsed) {
        if(weaponUsed  == null) throw new IllegalArgumentException("Weapon can't be null");
        this.weaponUsed = weaponUsed;
    }

    public Party getParty() {
        return party;
    }

    public void setParty(Party newParty) {
        if(party == newParty) return;
        if(party != null) party.removeCharacter(this);
        party = newParty;
        if(newParty != null) newParty.addCharacter(this);
    }

    private static int calculateCostToRecruit(Party party) {
        return party.getCharacters().size() * 10;
    }

    //Generated character with random stats and weapon.
    public static void generateCharacter(String name, String characterClass) throws ClassNotFoundException {
        Random random = new Random();
        switch (characterClass){
            case "Archer":
                new Archer(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),0.1f);
                break;
            case "Fire mage":
                new Mage(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10,1,MageType.Fire);
                break;
            case "Water mage":
                new Mage(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10,1,MageType.Water);
                break;
            case "Warrior":
                new Warrior(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10);
                break;
            case "Cleric":
                new Cleric(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10);
                break;
            case "Paladin":
                String[] patrons = {"Jaya", "Grith", "Jacob"};
                new Paladin(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10,10,patrons[random.nextInt(patrons.length)]);
                break;
            case "Rouge":
                new Rouge(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),1);
                break;
            case "Berserker":
                new Berserker(name, 1, 0,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1,random.nextInt(10)+1, (Weapon) ObjectPlus.getExtent(Weapon.class).get(random.nextInt(ObjectPlus.getExtent(Weapon.class).size())),10);
                break;
        }
    }
    public abstract int calculateDamage();
    public boolean checkIfDodged(){
        return false;
    }
    @Override
    public String toString(){
        return this.getClass().getSimpleName() + ": " + getName() + ", " + getLevel();
    }

}
