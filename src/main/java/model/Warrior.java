package model;

public class Warrior extends Character {
    private int bonusDamage;

    public Warrior(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int bonusDamage){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setBonusDamage(bonusDamage);
    }

    public int getBonusDamage() {
        return bonusDamage;
    }

    public void setBonusDamage(int bonusDamage) {
        if(bonusDamage <= 0) throw new IllegalArgumentException("Bonus damage can't be equal or smaller than zero");
        if(bonusDamage > 999) throw new IllegalArgumentException("Can't exceed maximum bonus damage cap");
        this.bonusDamage = bonusDamage;
    }

    @Override
    public String toString() {
        return "Warrior{" +getName() + " " +getLevel()+ " bonusDamage=" + bonusDamage + '}';
    }

    @Override
    public int calculateDamage(){
        return (int)(Math.round(getStrength() * 0.5 + getAgility() * 0.4f + getIntelligence() * 0.1f) + getBonusDamage() + getWeaponUsed().getBaseDamage());
    }

    @Override
    public boolean checkIfDodged(){
        double rolledValue = Math.random();
        double dodgeChance = getStrength() * 0.02;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }
}
