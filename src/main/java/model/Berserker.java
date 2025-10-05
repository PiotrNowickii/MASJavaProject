package model;

public class Berserker extends Character {
    private int healedPerAttack;

    public Berserker(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int healedPerAttack){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setHealedPerAttack(healedPerAttack);
    }

    public int getHealedPerAttack() {
        return healedPerAttack;
    }

    //sets value healed per each of the Berserkers attack
    public void setHealedPerAttack(int healedPerAttack) {
        if(healedPerAttack <= 0) throw new IllegalArgumentException("Healed per attack can't be equal or smaller than zero");
        if(healedPerAttack > 999) throw new IllegalArgumentException("Can't exceed maximum HP cap");
        this.healedPerAttack = healedPerAttack;
    }

    @Override
    public int calculateDamage(){
        return (int)(Math.round(getStrength() * 0.7 + getAgility() * 0.3f) + getWeaponUsed().getBaseDamage());
    }

    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getStrength() * 0.01;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }
}
