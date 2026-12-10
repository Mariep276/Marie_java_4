
package strategy;

import racehorse.Racehorse;

public class PowerStrategy extends RacingStrategy {
    private int damageAmount = 110;
    private int dexterityCost = 50;
    private int bluntForceTrauma = 20;

    public PowerStrategy() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Axe");
    } // constructor

    public int strike(Racehorse player, RacingStrategy weapon, int attackChoice) {
        int damage = 0;
        int baseHitChance = 58;
        int finalHitChance = 
            baseHitChance + (weapon.getDexterityCost() / 8) 
            + (attackChoice * 2) 
            - player.getDexterity() / 8;
        int roll = randNum.nextInt(100) + 1; // 1... 100

        if(roll >= finalHitChance) { // hit!
            damage = weapon.getDamageAmount() + 
            (player.getStrength() / 7) +
            (bluntForceTrauma >= 95 ? bluntForceTrauma : 0);
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class