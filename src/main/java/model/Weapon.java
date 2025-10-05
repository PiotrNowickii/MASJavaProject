package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Weapon extends ObjectPlus {
    private String name;
    private int baseDamage;

    public Weapon(String name, int baseDamage) throws ClassNotFoundException {
        super();
        setName(name);
        setBaseDamage(baseDamage);
    }
    private boolean checkIfNameTaken(String name) throws ClassNotFoundException {
        for(ObjectPlus w : ObjectPlus.getExtent(Weapon.class)){
            if(w != this)
                if(((Weapon) w).getName().equalsIgnoreCase(name))
                    return true;
        }
        return false;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        if(baseDamage <= 0) throw new IllegalArgumentException("Base damage can't be equal or smaller than zero");
        this.baseDamage = baseDamage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws ClassNotFoundException {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name can't be empty or null");
        if(checkIfNameTaken(name)) throw new IllegalArgumentException("Weapon name already taken");
        this.name = name;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " " + name + " " + baseDamage;
    }
}
