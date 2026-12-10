
package racehorse; // tells the compiler that we are in a package!

import java.util.Random; // a tool!

// abstract means: this class cannot be directly instantiated!
// it makes it a super/base/parent class
// it holds all the common elements for the children
public abstract class Racehorse {
    protected Random randNum = new Random();
    protected int health;
    protected int strength;
    protected int dexterity;
    protected String type;
    
    public Racehorse() {} // zero arg constructor

    //===============>>
    //== getters ==>>
    public int getHealth() {
        return this.health < 0 ? 0 : this.health;
        /*
            if(this.health < 0) {
                return 0;
            }
            else {
                return this.health;
            }
        */
    }

    public int getStrength() {
        return this.strength;
    }

    public int getDexterity() {
        return this.dexterity;
    }

    public String getType() {
        return this.type;
    }

    //===============>>
    //== setters ==>>
    public void setHealth(int health) {
        this.health = health;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public void setDexterity(int dexterity) {
        this.dexterity = dexterity;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void trauma(int damageAmount) {
        this.health -= damageAmount;
    } // trauma()

} // class