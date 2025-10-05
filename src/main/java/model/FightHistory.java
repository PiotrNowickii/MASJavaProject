package model;

public class FightHistory extends ObjectPlus {
    private boolean partyWon;
    private int expPerCharacterGained;
    private int goldGained;

    private EnemyType enemyType;
    private Party party;
    public FightHistory(boolean partyWon, int expPerCharacterGained, int goldGained, EnemyType enemyType, Party party) {
        super();
        setPartyWon(partyWon);
        setExpPerCharacterGained(expPerCharacterGained);
        setGoldGained(goldGained);
        setEnemyType(enemyType);
        setParty(party);
    }

    public boolean getPartyWon() {
        return partyWon;
    }

    private void setPartyWon(boolean partyWon) {
        this.partyWon = partyWon;
    }

    public int getExpPerCharacterGained() {
        return expPerCharacterGained;
    }

    private void setExpPerCharacterGained(int expPerCharacterGained) {
        if(expPerCharacterGained < 0) throw new IllegalArgumentException("EXP can't be smaller than zero");
        if(expPerCharacterGained > 999)
            this.expPerCharacterGained = 999;
        else
            this.expPerCharacterGained = expPerCharacterGained;
    }

    public int getGoldGained() {
        return goldGained;
    }

    private void setGoldGained(int goldGained) {
        if(goldGained < 0) throw new IllegalArgumentException("Gold can't be smaller than zero");
        if(goldGained > 999)
            this.goldGained = 999;
        else
            this.goldGained = goldGained;
    }

    public EnemyType getEnemyType(){
        return enemyType;
    }

    private void setEnemyType(EnemyType newEnemyType){
        if(newEnemyType != null){
            enemyType = newEnemyType;
            newEnemyType.addFight(this);
        }else {
            throw new IllegalArgumentException("Enemy type can't be null");
        }
    }

    public Party getParty() {
        return party;
    }
    private void setParty(Party newParty){
        if(newParty != null){
            party = newParty;
            newParty.addFight(this);
        }else{
                throw new IllegalArgumentException("Enemy type can't be null");
        }
    }
    public void deleteFight(){
        if(enemyType != null){
            if(enemyType.getFights().contains(this))
                enemyType.removeFight(this);
            enemyType = null;
        }
        if(party != null){
            if(party.getFights().contains(this))
                party.removeFight(this);
            party = null;
        }
        ObjectPlus.deleteObjectFromExtent(this);
    }

    @Override
    public String toString(){
        return party.getName() + " " + enemyType.getName();
    }
}
