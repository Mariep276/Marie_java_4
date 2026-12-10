
package strategy;

import java.util.Random;

import racehorse.*;

public abstract class RacingStrategy {
    protected Random randNum = new Random();
    protected int damageAmount;
    protected int dexterityCost;
    protected String type;

    public RacingStrategy() {}

    //================>>
    //== getters ==>>
    public int getDamageAmount() {
        return this.damageAmount;
    } // getDamageAmount()

    public int getDexterityCost() {
        return this.dexterityCost;
    } // getDexterityCost

    public String getType() {
        return this.type;
    } // getType()

    // polymorphic = many forms
    public abstract int strike(Racehorse player, RacingStrategy weapon, int attackChoice); 

    //================>>
    //== setters ==>>
    public void setDamageAmount(int damageAmount) {
        this.damageAmount = damageAmount;
    } // setDamageAmount()

    public void setDexterityCost(int dexterityCost) {
        this.dexterityCost = dexterityCost;
    } // setDexterityCost()

    public void setType(String type) {
        this.type = type;
    } // setType()
    
} // class