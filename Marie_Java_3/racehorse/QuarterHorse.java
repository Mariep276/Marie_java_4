
package racehorse;

// extends tells the compiler that Quarterhorse 'is-a' Warrior
public class QuarterHorse extends Racehorse {
    private int minHealth = 250;
    private int bonusHealth = 75;
    private int minStrength = 175;
    private int bonusStrength = 70;
    private int minDexterity = 20;
    private int bonusDexterity = 20;

    public QuarterHorse() {
        super();
        setHealth(minHealth + randNum.nextInt(bonusHealth)); // 250 - 324
        setStrength(minStrength + randNum.nextInt(bonusStrength));
        setDexterity(minDexterity + randNum.nextInt(bonusDexterity));
        setType("Quarterhorse");
    } // constructor
    
} // class