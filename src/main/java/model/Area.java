package model;

import java.io.Serializable;
import java.lang.foreign.SegmentAllocator;
import java.util.ArrayList;
import java.util.List;

public class Area extends ObjectPlus {
    private String name;
    private int requiredLevelForEachCharacter;
    private int requiredPartySize;

    private final List<Party> parties = new ArrayList<Party>();
    private final List<EnemyType> enemyTypes = new ArrayList<EnemyType>();

    public Area(String name, int requiredLevelForEachCharacter, int requiredPartySize) throws ClassNotFoundException {
        super();
        setName(name);
        setRequiredLevelForEachCharacter(requiredLevelForEachCharacter);
        setRequiredPartySize(requiredPartySize);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws ClassNotFoundException {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name can't be empty or null");
        if(checkIfNameTaken(name)) throw new IllegalArgumentException("Area name already taken");
        this.name = name;
    }

    public int getRequiredLevelForEachCharacter() {
        return requiredLevelForEachCharacter;
    }

    public void setRequiredLevelForEachCharacter(int requiredLevelForEachCharacter) {
        if(requiredLevelForEachCharacter <= 0) throw new IllegalArgumentException("Required level can't be equal or smaller than zero");
        if(requiredLevelForEachCharacter > 99) throw new IllegalArgumentException("Can't exceed maximum level cap");
        this.requiredLevelForEachCharacter = requiredLevelForEachCharacter;
    }

    public int getRequiredPartySize() {
        return requiredPartySize;
    }

    public void setRequiredPartySize(int requiredPartySize) {
        if(requiredPartySize <= 0) throw new IllegalArgumentException("Required party size can't be equal or smaller than zero");
        if(requiredPartySize > Party.getPartyMemberCapacity()) throw new IllegalArgumentException("Can't exceed maximum party size");
        this.requiredPartySize = requiredPartySize;
    }
    private boolean checkIfNameTaken(String name) throws ClassNotFoundException {
        for(ObjectPlus a : ObjectPlus.getExtent(Area.class)){
            if(a != this)
                if(((Area) a).getName().equalsIgnoreCase(name))
                    return true;
        }
        return false;
    }

    public void addParty(Party newParty){
        if(newParty == null) throw new IllegalArgumentException("Party can't be null");
        if(parties.contains(newParty)) return;
        parties.add(newParty);
        newParty.setArea(this);
    }

    public void removeParty(Party oldParty){
        if(parties.contains(oldParty)){
            parties.remove(oldParty);
            oldParty.setArea(null);
        }
    }
    public List<Party> getParties(){
        return new ArrayList<>(parties);
    }

    public void addEnemyType(EnemyType newEnemyType){
        if(newEnemyType == null) throw new IllegalArgumentException("Enemy doesn't exist");
        if(newEnemyType.getArea() != this) throw new IllegalArgumentException("Enemy already part of a different area");
        if(!enemyTypes.contains(newEnemyType)) enemyTypes.add(newEnemyType);
    }

    public void removeEnemyType(EnemyType oldEnemyType){
        if(!enemyTypes.contains(oldEnemyType)) throw new IllegalArgumentException("Area doesn't contain this enemy");
        enemyTypes.remove(oldEnemyType);
        oldEnemyType.deleteEnemyType();
    }

    public List<EnemyType> getEnemyTypes(){
        return new ArrayList<>(enemyTypes);
    }

    @Override
    public String toString(){
        return getName();
    }
}
