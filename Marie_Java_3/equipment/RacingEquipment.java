
package equipment;

import java.util.Random;

public abstract class RacingEquipment {
    // attrs (is the data of the class)
    protected int baseProtection;
    protected int dexterityCost;
    protected Random randNum = new Random();

    // constructor
    public RacingEquipment() {}

    // getters
    public int getBaseProtection() {
        return this.baseProtection;
    } // getBaseProtection()
    public int getDexterityCost() {
        return this.dexterityCost;
    } // getDexterityCost()

    // setters
    public void setBaseProtection(int baseProtection) {
        this.baseProtection = baseProtection;
    } // setBaseProtection()
    public void setDexterityCost(int dexterityCost) {
        this.dexterityCost = dexterityCost;
    } // setDexterityCost()

    // another polymorphic example for the kids in the back!
    public abstract void setEquipmentDamage(int damage);
    
} // class