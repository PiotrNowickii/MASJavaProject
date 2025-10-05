package model;

import java.util.ArrayList;
import java.util.List;

public class EnemyType extends ObjectPlus {
    private String name;
    private int attackDamage;
    private int HP;
    private Area area;

    private final List<FightHistory> fights = new ArrayList<FightHistory>();

    private EnemyType(String name, int attackDamage, int HP, Area area){
        super();
        setName(name);
        setAttackDamage(attackDamage);
        setHP(HP);
        this.area = area;
    }

    public static EnemyType createEnemyType(String name, int attackDamage, int HP, Area area){
        if(area == null) throw new IllegalArgumentException("Area does not exist");
        EnemyType enemyType = new EnemyType(name, attackDamage, HP, area);
        area.addEnemyType(enemyType);
        return enemyType;
    }

    public void deleteEnemyType() {
        if(area != null){
            if(area.getEnemyTypes().contains(this)) area.removeEnemyType(this);
            area = null;
            ObjectPlus.deleteObjectFromExtent(this);
        }

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name can't be empty or null");
        this.name = name;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        if(attackDamage < 0) throw new IllegalArgumentException("Attack damage can't be smaller than zero");
        this.attackDamage = attackDamage;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        if(HP <= 0) throw new IllegalArgumentException("HP can't be equal or smaller than zero");
        if(HP > 9999) throw new IllegalArgumentException("Can't exceed enemy maximum HP cap");
        this.HP = HP;
    }

    public Area getArea(){
        return area;
    }

    public List<FightHistory> getFights(){
        return new ArrayList<>(fights);
    }

    public void addFight(FightHistory newFight){
        if(newFight == null) throw new IllegalArgumentException("Fight can't be null");
        if(newFight.getEnemyType() != this) throw new IllegalArgumentException("Fight doesn't include the right enemy");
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
}
