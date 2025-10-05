package model;

enum MageType{
    Fire,
    Water
}

public class Mage extends Character {
    private int mana;
    private int currMana;
    private int manaCostPerAttack;
    private MageType mageType;
    private Float damageMultiplier;
    private Integer manaRegenerationPerAttack;


    public Mage(String name, int level, int EXP, int HP, int strength, int intelligence, int agility, Weapon weaponUsed, int mana, int manaCostPerAttack, MageType mageType){
        super(name, level, EXP, HP, strength, intelligence, agility, weaponUsed);
        setMana(mana);
        setManaCostPerAttack(manaCostPerAttack);
        currMana = mana;
        this.mageType = mageType;
        if(mageType == MageType.Fire){
            damageMultiplier = getLevel() * 0.01f;
        }
        if(mageType == MageType.Water){
            manaRegenerationPerAttack = 1 + Math.round(getManaCostPerAttack() * 0.6f);
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if(mana < 0) throw new IllegalArgumentException("Mana can't be smaller than zero");
        if(mana > 999) throw new IllegalArgumentException("Can't exceed maximum mana cap");
        this.mana = mana;
    }

    public int getManaCostPerAttack() {
        return manaCostPerAttack;
    }

    public void setManaCostPerAttack(int manaCostPerAttack) {
        if(mana < 0) throw new IllegalArgumentException("Mana cost can't be smaller than zero");
        if(mana > 99) throw new IllegalArgumentException("Can't exceed maximum mana cost cap");
        this.manaCostPerAttack = manaCostPerAttack;
    }

    public MageType getMageType() {
        return mageType;
    }

    public void switchMageType() {
        if(mageType == MageType.Fire){
            mageType = MageType.Water;
            manaRegenerationPerAttack = null;
            damageMultiplier = getLevel() * 0.01f;
        }else{
            mageType = MageType.Fire;
            damageMultiplier = null;
            manaRegenerationPerAttack = 1 + Math.round(getManaCostPerAttack() * 0.6f);
        }
    }

    public Float getDamageMultiplier() {
        if(mageType == MageType.Fire){
            damageMultiplier = getLevel() * 0.01f;
            return damageMultiplier;
        }
        else
        {
            throw new IllegalArgumentException("This character is not a fire mage!");
        }
    }

    public Integer getManaRegenerationPerAttack() {
        if(mageType == MageType.Water){
            manaRegenerationPerAttack = 1 + Math.round(getManaCostPerAttack() * 0.6f);
            return manaRegenerationPerAttack;
        }
        else
        {
            throw new IllegalArgumentException("This character is not a water mage!");
        }
    }

    public int getCurrMana() {
        return currMana;
    }

    public void setCurrMana(int currMana) {
        if(currMana < 0) throw new IllegalArgumentException("Mana can't be smaller than zero");
        if(currMana > getMana())
            this.currMana = getMana();
        else
            this.currMana = currMana;
    }

    @Override
    public int calculateDamage(){
        if(mageType == MageType.Fire){
            if(currMana >= manaCostPerAttack){
                setCurrMana(currMana - manaCostPerAttack);
                return (int)((Math.round(getIntelligence() * 0.7 + getStrength() * 0.2f + getAgility() * 0.1f) + getWeaponUsed().getBaseDamage()) * getDamageMultiplier());
            }else{
                return getWeaponUsed().getBaseDamage();
            }
        }
        else{
            if(currMana >= manaCostPerAttack){
                setCurrMana(currMana - manaCostPerAttack);
                setCurrMana(currMana + manaRegenerationPerAttack);
                return (int)(Math.round(getIntelligence() * 0.7 + getAgility() * 0.2f + getStrength() * 0.1f) + getWeaponUsed().getBaseDamage());
            }else{
                return getWeaponUsed().getBaseDamage();
            }
        }
    }

    @Override
    public boolean checkIfDodged(){
        if(mageType == MageType.Fire)
            return false;
        double rolledValue = Math.random();
        double dodgeChance = getIntelligence() * 0.02;
        if(dodgeChance > 0.3)
            dodgeChance = 0.3;
        return rolledValue <= dodgeChance;
    }

}
