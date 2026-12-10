
package equipment;

public class StandardEquipment extends RacingEquipment {
    // attrs
    private int baseProtection = 50;
    private int dexterityCost = 30;
    private int critHit = 75;

    // constructor
    public StandardEquipment() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }
    
    public void setEquipmentDamage(int damage) {
        if(damage >= critHit) {
            this.baseProtection -= randNum.nextInt(10) + 5; // 5 - 14
        }
    }
} // class