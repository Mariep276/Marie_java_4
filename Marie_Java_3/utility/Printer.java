
package utility;
import racehorse.*;
import strategy.*;

public class Printer {
    public final String RESET = "\u001B[0m";
    public final String RED = "\u001B[31m";
    public final String GREEN = "\u001B[32m";
    public final String YELLOW = "\u001B[33m";
    public final String EMERALD = "\u001B[38;2;4;99;7m";
public final String GOLD = "\u001B[38;2;212;175;112m";
public final String IVORY = "\u001B[38;2;255;249;239m";


    public void welcome() {
        System.out.println(IVORY + """
                 ,--,
       _ ___/ /\\|
      ;( )__,  )
     ; //   '--;
       \\     |
        ^    ^
        """ + RESET);
System.out.printf(GOLD + "%44s%n" + RESET, "(Welcome to The Grand Derby - Race for the Golden Cup!)");
 
    } // welcome()

    public void thankYou(String winner) {
        System.out.println(GOLD + """
     _______________
      '._       _.'
    .-""|       |""-.
   |    |       |    |
    '-._|       |_.-'
        '-------'
           | |
           | |
        ___| |___
       |_________|
       GOLDEN CUP
       """ + RESET);
        System.out.printf("%n%s Wins the Golden Cup! Congratulations!%n", winner);
    } // thankYou()

    public void racehorseMenu() {
        System.out.println(GOLD + "\nSelect your racehorse:" + RESET);
        System.out.println("1) Thoroughbred");
        System.out.println("2) Arabian");
        System.out.println("3) Quarter Horse");
    } // warriorMenu()

    public void strategyMenu() {
        System.out.println(GOLD + "\nSelect your racing strategy:" + RESET);
        System.out.println("1) Speed");
        System.out.println("2) Endurance");
        System.out.println("3) Acceleration");
    } // weaponMenu()

    public void equipmentMenu() {
        System.out.println(GOLD + "\nSelect your racing gear:" + RESET);
        System.out.println("1) Lightweight Saddle");
        System.out.println("2) Balanced Saddle");
        System.out.println("3) Performance Saddle");
    } // armourMenu()

    public void raceActionMenu() {
        System.out.println(GOLD + "\n--------------------------------//");
        System.out.println("Select your racing action:");
        System.out.println(IVORY + "1) Steady Pace");
        System.out.println("2) Accelerate");
        System.out.println("3) Final Sprint");
         System.out.println(GOLD + "--------------------------------//\n" + RESET);
    } // attackMenu()

    public void stats(Racehorse player, RacingStrategy pWeapon, Racehorse enemy, RacingStrategy eWeapon) {
        // player stats
        System.out.println(GOLD + "--------------------------------->>");
        System.out.printf("Your Horse(%s) Stats:%n" + RESET, player.getType());
        System.out.printf("Stamina:          %12d%n", player.getHealth());
        System.out.printf("Power:        %12d%n", player.getStrength());
        System.out.printf("Agility:       %12d%n", player.getDexterity());
        System.out.printf("Racing Strategy %s%n", pWeapon.getType());
        System.out.printf("Base Performance:     %12d%n", pWeapon.getDamageAmount());
        System.out.printf("Energy Cost:  %12d%n", pWeapon.getDexterityCost());
        // enemy stats
        System.out.printf(GOLD + "%nRival Horse(%s) Stats:%n" + RESET, enemy.getType());
        System.out.printf("Stamina:          %12d%n", enemy.getHealth());
        System.out.printf("Power:        %12d%n", enemy.getStrength());
        System.out.printf("Agility:       %12d%n", enemy.getDexterity());
        System.out.printf("Racing Strategy:%s%n", eWeapon.getType());
        System.out.printf("Base Performance:     %12d%n", eWeapon.getDamageAmount());
        System.out.printf("Energy Cost:  %12d%n", eWeapon.getDexterityCost());
        System.out.println(GOLD + "--------------------------------->>\n" + RESET);
    } // stats()

    public void turnStats(Racehorse w, int damage) {
        if(damage > 0) {
            System.out.printf(GOLD + "Strong Performance! " + IVORY+ "for %d, opponent has %d Stamina left.%n" + RESET, 
            damage, w.getHealth());
        }
        else {
            System.out.println(RED + "No advantage gained!" + RESET);
        }
    } // turnStats()
    
} // class