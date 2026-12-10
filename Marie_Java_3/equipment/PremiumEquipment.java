
package equipment;

public class PremiumEquipment extends RacingEquipment {
    // attrs
    private int baseProtection = 70;
    private int dexterityCost = 40;
    private int critHit = 95;

    // constructor
    public PremiumEquipment() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }
    
    public void setEquipmentDamage(int damage) {
        if(damage >= critHit) {
            this.baseProtection -= randNum.nextInt(12) + 6; // 6 - 17
        }
    }
} // class