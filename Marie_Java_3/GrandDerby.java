
import racehorse.*;
import strategy.*;
import utility.*;
import java.util.Random;

import equipment.*;

public class GrandDerby {
    // player objects
    private static Racehorse player;
    private static RacingStrategy pStrategy;
    private static RacingEquipment pEquipment;

    // enemy objects
    private static Racehorse enemy;
    private static RacingStrategy eStrategy;
    private static RacingEquipment eEquipment;

    // game objects
    private static Printer ink = new Printer();
    private static Validator vlad = new Validator();
    private static Random randNum = new Random();

    // game vars
    private static boolean gameOver = false;
    private static String turn = "Player";
    private static int attackChoice;
    private static int damage;
    private static String winner;
    private static int choice;
    private static boolean isGood = false;
    private static final int MIN = 1;
    private static final int MAX = 3;

    public static void main(String[] args) {
        int playAgain;

        do {
            playRace();

            do {
                System.out.println("\nWould you like to race again?");
                System.out.println("1) Yes");
                System.out.println("2) No");

                playAgain = vlad.validate(1, 2);
            } while (playAgain == 0);

        } while (playAgain == 1);

        System.out.println("\nThank you for visiting The Grand Derby!");
    }

    private static void playRace() {
        gameOver = false;
        turn = "Player";
        isGood = false;
        winner = null;
        ink.welcome(); // prints the welcome message!

        // =====================>>
        // == Player Setup ==>>

        // racehorse ==>>
        while (!isGood) {
            ink.racehorseMenu(); // print the racehorse choices menu (ask nicely)
            choice = vlad.validate(MIN, MAX); // call vlad to confirm
            if (choice != 0) {
                createRacehorse(choice, turn); // call a helper method
                isGood = true;
            } else {
                isGood = false;
            }
        } // while
        isGood = false; // reset for next object

        // strategy ==>>
        while (!isGood) {
            ink.strategyMenu(); // print the weapon choices menu (ask nicely)
            choice = vlad.validate(MIN, MAX); // call vlad to confirm
            if (choice != 0) {
                createStrategy(choice, turn); // call a helper method
                isGood = true;
            } else {
                isGood = false;
            }
        } // while
        isGood = false;

        // equipment ==>>
        while (!isGood) {
            ink.equipmentMenu(); // print the armour choices menu (ask nicely)
            choice = vlad.validate(MIN, MAX); // call vlad to confirm
            if (choice != 0) {
                createEquipment(choice, turn); // call a helper method
                isGood = true;
            } else {
                isGood = false;
            }
        } // while
        isGood = false;

        // end player turn
        turn = "Enemy";

        // ====================>>
        // == Enemy Setup ==>>

        // enemy racehorse
        choice = randNum.nextInt(3) + 1; // 1, 2 or 3
        createRacehorse(choice, turn);

        // enemy weapon
        choice = randNum.nextInt(3) + 1; // 1, 2 or 3
        createStrategy(choice, turn);

        // enemy armour
        choice = randNum.nextInt(3) + 1; // 1, 2 or 3
        createEquipment(choice, turn);

        // =========================>>
        // == print some stats ==>>
        ink.stats(player, pStrategy, enemy, eStrategy);

        // end Enemy
        turn = "Player";

        // main game loop
        while (!gameOver) {
            if (turn == "Player") { // player turn
                do {
                    ink.raceActionMenu();
                    attackChoice = vlad.validate(MIN, MAX);
                } while (attackChoice == 0);

               damage = pStrategy.strike(player, pStrategy, attackChoice);
                damage -= eEquipment.getBaseProtection() / 10;
                eEquipment.setEquipmentDamage(damage);

                if (damage > 0) {
                    enemy.trauma(damage); // take health away
                    ink.turnStats(enemy, damage);
                    if (enemy.getHealth() <= 0) {
                        winner = "Player";
                        gameOver = true;
                    }
                } else {
                    ink.turnStats(enemy, damage);
                }
                turn = "Enemy";
            } else { // enemy turn
                attackChoice = randNum.nextInt(3) + 1;

              damage = eStrategy.strike(enemy, eStrategy, attackChoice);
                damage -= pEquipment.getBaseProtection() / 10;
                pEquipment.setEquipmentDamage(damage);

                if (damage > 0) {
                    player.trauma(damage); // take health away
                    ink.turnStats(player, damage);
                    if (player.getHealth() <= 0) {
                        winner = "Enemy";
                        gameOver = true;
                    }
                } else {
                    ink.turnStats(player, damage);
                }
                turn = "Player";
            }
        } // while()

        // prints the thank you message!
        // after the game is over
        ink.thankYou(winner);
    } // main()

    // helper methods
    private static void createRacehorse(int pick, String turn) {
        switch (pick) {
            case 1: // new thoroughbred!
                if (turn == "Player")
                    player = new Thoroughbred();
                else
                    enemy = new Thoroughbred();
                break;
            case 2: // new Arabian!
                if (turn == "Player")
                    player = new Arabian();
                else
                    enemy = new Arabian();
                break;
            case 3: // new Quarter Horse!
                if (turn == "Player")
                    player = new QuarterHorse();
                else
                    enemy = new QuarterHorse();
                break;
            default:
                System.out.println("oops!");
                break;
        } // switch
    } // createWarrior()

    private static void createStrategy(int pick, String turn) {
        switch (pick) {
            case 1: // new sword!
                if (turn == "Player")
                    pStrategy = new BalancedStrategy();
                else
                    eStrategy = new BalancedStrategy();
                break;
            case 2: // new spear!
                if (turn == "Player")
                    pStrategy = new SpeedStrategy();
                else
                    eStrategy = new SpeedStrategy();
                break;
            case 3: // new axe!
                if (turn == "Player")
                    pStrategy = new PowerStrategy();
                else
                    eStrategy = new PowerStrategy();
                break;
            default:
                System.out.println("oops!");
                break;
        } // switch
    } // createStrategy()

    private static void createEquipment(int pick, String turn) {
        switch (pick) {
            case 1: // new leather
                if (turn == "Player")
                    pEquipment = new LightEquipment();
                else
                    eEquipment = new LightEquipment();
                break;
            case 2: // new chainmail!
                if (turn == "Player")
                    pEquipment = new StandardEquipment();
                else
                    eEquipment = new StandardEquipment();
                break;
            case 3: // new platemail!
                if (turn == "Player")
                    pEquipment = new PremiumEquipment();
                else
                    eEquipment = new PremiumEquipment();
                break;
            default:
                System.out.println("oops!");
                break;
        } // switch
    } // createEquipment()
} // class