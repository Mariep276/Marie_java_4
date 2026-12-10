
package strategy;

import racehorse.Racehorse;

public class SpeedStrategy extends RacingStrategy {
    private int damageAmount = 70;
    private int dexterityCost = 30;
    private int pierceBonus = 10;

    public SpeedStrategy() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Spear");
    } // constructor

    public int strike(Racehorse player, RacingStrategy weapon, int attackChoice) {
        int damage = 0;
        int baseHitChance = 55;
        int finalHitChance = 
            baseHitChance + (weapon.getDexterityCost() / 9) 
            + (attackChoice * 2) 
            - player.getDexterity() / 9;
        int roll = randNum.nextInt(100) + 1; // 1... 100
        int damageAmount = weapon.getDamageAmount();

        if(roll >= finalHitChance) { // hit!
            damage = damageAmount + 
            (player.getStrength() / 8) + 
            (roll >= 90 ? pierceBonus : 0); // if the roll is greater 90, bonus damage
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class