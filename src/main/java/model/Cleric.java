package model;

public class Cleric extends Character implements ICleric {
    private int faith;

    public Cleric(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int faith){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setFaith(faith);
    }

    public int getFaith() {
        return faith;
    }

    public void setFaith(int faith) {
        if(faith <= 0) throw new IllegalArgumentException("Faith can't be equal or smaller than zero");
        if(faith > 99) throw new IllegalArgumentException("Can't exceed maximum faith cap");
        this.faith = faith;
    }
    @Override
    public int calculateDamage(){
        return (int) (Math.round(getFaith() * 0.5 + getIntelligence() * 0.3f + getStrength() * 0.2f) + getWeaponUsed().getBaseDamage());
    }
    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getFaith() * 0.01 + getIntelligence() * 0.01;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }
}
