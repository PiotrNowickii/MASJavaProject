package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Party extends ObjectPlus {
    private String name;
    private int gold;
    private final static int partyMemberCapacity = 5;
    private static Party previouslyUsedParty = null;

    private final List<Character> characters = new ArrayList<Character>();
    private Area area;
    private final List<FightHistory> fights = new ArrayList<FightHistory>();

    public Party(String name, int gold) {
        super();
        setName(name);
        setGold(gold);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name can't be empty or null");
        this.name = name;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        if(gold < 0) throw new IllegalArgumentException("Gold can't be smaller than zero");
        if(gold > 999)
            this.gold = 999;
        else
            this.gold = gold;
    }

    public static int getPartyMemberCapacity() {
        return partyMemberCapacity;
    }

    public static Party getPreviouslyUsedParty() {
        return previouslyUsedParty;
    }

    public static void setPreviouslyUsedParty(Party previouslyUsedParty) {
        Party.previouslyUsedParty = previouslyUsedParty;
    }

    public void addCharacter(Character newCharacter) {
        if(newCharacter == null) throw new IllegalArgumentException("Character can't be null");
        if(characters.contains(newCharacter)) return;
        if(characters.size() >= partyMemberCapacity) throw new IllegalArgumentException("Party is full!");
        characters.add(newCharacter);
        newCharacter.setParty(this);
    }

    public void removeCharacter(Character oldCharacter) {
        if(characters.contains(oldCharacter)){
            characters.remove(oldCharacter);
            oldCharacter.setParty(null);
        }
    }
    public List<Character> getCharacters() {
        characters.sort((firstCharacter, secondCharacter) -> {
            if(firstCharacter == secondCharacter) return 0;
            int tmp = Integer.compare(((Character) firstCharacter).getLevel(), (((Character) secondCharacter).getLevel()));
            if(tmp != 0){
                if(tmp == 1)
                    return -1;
                if (tmp == -1)
                    return 1;
            }
            return ((Character) firstCharacter).getName().compareTo(((Character) secondCharacter).getName());
        });
        return new ArrayList<>(characters);
    }

    public Area getArea(){
        return area;
    }

    public void setArea(Area newArea){
        if(area == newArea) return;
        if(area != null) area.removeParty(this);
        area = newArea;
        if(newArea != null) newArea.addParty(this);
    }

    public List<FightHistory> getFights(){
        return new ArrayList<>(fights);
    }

    public void addFight(FightHistory newFight){
        if(newFight == null) throw new IllegalArgumentException("Fight can't be null");
        if(newFight.getParty() != this) throw new IllegalArgumentException("Fight doesn't include the right party");
        if(!fights.contains(newFight)) fights.add(newFight);
    }

    public void removeFight(FightHistory oldFight){
        if(fights.contains(oldFight)){
            fights.remove(oldFight);
            oldFight.deleteFight();
        }else{
            throw new IllegalArgumentException("Fight doesn't exist");
        }
    }
    public static void createNewParty(String name){
        new Party(name, 0);
    }
    public void deleteParty(){
        setArea(null);
        for(FightHistory fight: getFights()){
            removeFight(fight);
        }
        if(Party.getPreviouslyUsedParty() == this)
            Party.setPreviouslyUsedParty(null);
        ObjectPlus.deleteObjectFromExtent(this);
    }

    //Fight continues until either the enemy or all of the party members are dead. If enemy dies at the same time as all the party member, it still counts as a victory for the party.
    public FightHistory fightEnemy(EnemyType enemyType){
        int currEnemyHP = enemyType.getHP();
        int currCharacterHP;
        for(Character c: getCharacters()){
            currCharacterHP = c.getHP();
            while(currCharacterHP > 0 && currEnemyHP > 0){
                currEnemyHP -= c.calculateDamage();
                if(!c.checkIfDodged()) currCharacterHP -= enemyType.getAttackDamage();
                if(c.getClass() == Berserker.class){
                    currCharacterHP+=((Berserker) c).getHealedPerAttack();
                }
            }
            if(currEnemyHP <= 0)
                break;
        }
        for(Character c: getCharacters()) {
            if(c.getClass() == Mage.class){
                ((Mage) c).setCurrMana(((Mage) c).getMana());
            }
        }
        if(currEnemyHP <= 0){
            return new FightHistory(true, enemyType.getAttackDamage(), (int)Math.ceil((double) enemyType.getHP() /4),enemyType, this);
        }
        else{
            return new FightHistory(false,0,0,enemyType,this);
        }
    }

    @Override
    public String toString(){
        return getName();
    }
}
