package model;

public class Rouge extends Character {
    private int extraAttackAmount;

    public Rouge(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int extraAttackAmount){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setExtraAttackAmount(extraAttackAmount);
    }

    public int getExtraAttackAmount() {
        return extraAttackAmount;
    }

    public void setExtraAttackAmount(int extraAttackAmount) {
        if(extraAttackAmount <= 0) throw new IllegalArgumentException("Extra attack amount can't be equal or smaller than zero");
        if(extraAttackAmount > 5) throw new IllegalArgumentException("Can't exceed maximum extra attack amount cap");
        this.extraAttackAmount = extraAttackAmount;
    }

    @Override
    public int calculateDamage(){
        return ((int)(Math.round(getAgility() * 0.7 + getStrength() * 0.2f + getIntelligence() * 0.1f) + getWeaponUsed().getBaseDamage())) * extraAttackAmount;
    }

    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getAgility() * 0.02;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }
}
