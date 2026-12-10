
package strategy;

import racehorse.Racehorse;

public class BalancedStrategy extends RacingStrategy {
    private int damageAmount = 50;
    private int dexterityCost = 20;

    public BalancedStrategy() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Sword");
    } // constructor

    public int strike(Racehorse player, RacingStrategy weapon, int attackChoice) {
        int damage = 0;
        int baseHitChance = 50;
        int finalHitChance = 
            baseHitChance + (weapon.getDexterityCost() / 10) 
            + (attackChoice * 2) 
            - player.getDexterity() / 10;
        int roll = randNum.nextInt(100) + 1; // 1... 100

        if(roll >= finalHitChance) { // hit!
            damage = weapon.getDamageAmount() + player.getStrength() / 10;
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class