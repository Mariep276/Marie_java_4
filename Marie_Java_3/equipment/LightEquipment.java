
package equipment;

public class LightEquipment extends RacingEquipment {
    // attrs
    private int baseProtection = 30;
    private int dexterityCost = 20;

    // constructor
    public LightEquipment() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }

    public void setEquipmentDamage(int damage) {
        // reduce the armour prot by 1 or 2 each turn
        this.baseProtection -= damage / 20; 
    } // setEquipmentDamage()
    
} // class