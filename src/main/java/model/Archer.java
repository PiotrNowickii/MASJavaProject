package model;

public class Archer extends Character {
    private float extraDodgeChanceValue;

    public Archer(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, float extraDodgeChanceValue){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setExtraDodgeChanceValue(extraDodgeChanceValue);
    }

    public float getExtraDodgeChanceValue() {
        return extraDodgeChanceValue;
    }

    public void setExtraDodgeChanceValue(float extraDodgeChanceValue) {
        if(extraDodgeChanceValue <= 0) throw new IllegalArgumentException("Extra dodge chance can't be equal or smaller than zero");
        if(extraDodgeChanceValue > 0.5f) throw new IllegalArgumentException("Can't exceed maximum extra dodge chance cap");
        this.extraDodgeChanceValue = extraDodgeChanceValue;
    }

    @Override
    public int calculateDamage(){
        return (int)(Math.round(getAgility() * 0.7 + getIntelligence() * 0.3f) + getWeaponUsed().getBaseDamage());
    }

    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getAgility() * 0.01;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        dodgeChance += extraDodgeChanceValue;
        return rolledValue <= dodgeChance;
    }
}
