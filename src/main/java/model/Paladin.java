package model;

public class Paladin extends Warrior implements ICleric {
    private int faith;
    private String patron;

    public Paladin(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int bonusDamage, int faith, String patron){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed, bonusDamage);
        setFaith(faith);
        setPatron(patron);
    }

    @Override
    public int getFaith() {
        return faith;
    }

    @Override
    public void setFaith(int faith) {
        if(faith <= 0) throw new IllegalArgumentException("Faith can't be equal or smaller than zero");
        if(faith > 99) throw new IllegalArgumentException("Can't exceed maximum faith cap");
        this.faith = faith;
    }

    public String getPatron() {
        return patron;
    }

    public void setPatron(String patron) {
        if(patron == null || patron.equals("")) throw new IllegalArgumentException("Patron can't be empty or null");
        this.patron = patron;
    }

    @Override
    public int calculateDamage(){
        return (int)(Math.round(getFaith() * 0.4 + getIntelligence() * 0.2f + getStrength() * 0.4f) + getBonusDamage() + getWeaponUsed().getBaseDamage());
    }
    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getFaith() * 0.01 + getStrength() * 0.01;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }
}
