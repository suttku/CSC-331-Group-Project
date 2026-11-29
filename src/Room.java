import java.util.Scanner;

public class Room {
    String name;
    String description;

    Scanner input = new Scanner(System.in);

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public void interact(Player player) {
        System.out.println("Nothing happens in this room");
    }
}

class Gold extends Room {
    static String name = "Gold room";
    static String description = "You walk into a room and come across 5 gold coins";
    public Gold() {
        super(name, description);
    }
    int goldAmount = 5;

    @Override
    public void interact(Player player) {
        System.out.println("[Stub] adding gold to player...");
    }

}

class Chest extends Room {
    static String name = "Chest room";
    static String description = "You walk into the room and come across a mysterious wooden chest." +
            " You can smell the the muskiness of the wood as you approach the chest. Must be from " +
            "the moisture from the cave. The golden handles on it may mean there is something " +
            "that could be something useful inside. Open it?";
    public Chest() {
        super(name, description);
    }

    @Override
    public void interact(Player player) {
        System.out.println("[Stub] Opening chest... giving item...");
    }
}

class Shop extends Room {
    static String name = "Shop room";
    static String description = "You enter the shop and a goblin is sitting there. What would you " +
            "like to purchase? ";
    public Shop() {super(name, description); }

    @Override
    public void interact(Player player) {
        System.out.println("");
    }
}
class Gamble extends Room {
    static String name = "Gambling room";
    static String description = "You enter a room. The center has a table with a six sided dice. " +
            "you type your guess on if it is going to be more, less, or equal to three, " +
            "or you can guess a number. Guessing a specific number triples your bet, guessing more " +
            "less than three give you double your bet. ";
    public Gamble() {super(name, description); }

    @Override
    public void interact(Player player) {
        System.out.println("");
    }
}
class BossRoom extends Room {
    static String name = "Smaug";
    static String description = "You finally reach the end, you walk around the room to search for" +
            "the exit, yet you find a monster the is standing between you and your only way out. " +
            "Now is the time to fight.";
    public BossRoom(Player player) {super(name, description); }

    //BATTLE START!!!
    @Override
    public void interact(Player player) {

        // create the boss
        Boss boss = new Boss("boss", name, 100, 100);

        // initiate the fight!
        CombatManager fight = new CombatManager(player, boss);

        // resets the turn count and shield reduction (if applicable) for the player and boss
        fight.turnReset();

        // Keep the fight going until it's over (either side runs out of health)
        while (!fight.isBattleOver()) {

            /* SWING!!! here is where the player's health/healthMax, boss health/healthMax needs to be shown!
           the player also has a boolean for if the shield is active if you want to display that.
           There are methods to count how many of each potion remain `getSPots()` and `getHPots()` (returns int).
           I'll make some variables here for that if you want to use them. (otherwise they'll go unsused probably)
         */
            //update all these variables. Likely to be used for updating the GUI.
            int playerHealth = player.getHealth();
            int playerHealthMax = player.getHealthMax();
            int bossHealth = boss.getHealth();
            int bossHealthMax = boss.getHealthMax();
            int hPotsRemaining = fight.getHPots();
            int sPotsRemaining = fight.getSPots();

            //boolean for if the player has taken their turn. trying to use a potion when none exist keeps this false.
            boolean turnTaken = false;

            while (!turnTaken) {
            /* SWING! Right here is where we need the player to select their choice.
             basically, remove my java Scanner stuff and replace
              each "if choice [1/2/3]" blocks with your "if [atk/h/s] button pressed"
            */

                // for console version of fighting, print the menu
                System.out.println("\nChoose your action (type 1, 2, or 3):");
                System.out.println("1. Attack");
                System.out.println("2. Health Potion (" + fight.getHPots() + ")");
                System.out.println("3. Shield Potion (" + fight.getSPots() + ")");
                System.out.print("> ");

                // get the player's choice
                String choice = input.next().trim();

                // attack or use a potion depending on the player's choice.
                // Choice 1: attack (always counts as taking a turn)
                if (choice.contains("1")) {
                    int damage = fight.playerAttack();
                    System.out.println(player.getName() + " attacked for " + damage + " damage!");
                    turnTaken = true;
                }
                // Choice 2: Health Potion
                else if (choice.contains("2")) {
                    //this returns a boolean for whether to have the turn get taken or not
                    turnTaken = fight.playerUseHealthPotion();

                    // if the potion was drank
                    if (turnTaken) {
                        System.out.println("You drank a Health Potion!");
                    }
                    // if there are no potions
                    else {
                        System.out.println("You're out of Health Potions! Pick another action.");
                    }
                }
                // Choice 3: Shield Potion
                else if (choice.contains("3")) {
                    //this returns a boolean for whether to have the turn get taken or not
                    turnTaken = fight.playerUseShieldPotion();

                    // if the potion was drank
                    if (turnTaken) {
                        System.out.println("You drank a Shield Potion! Damage halved for 3 turns.");
                    }
                    // if there are no potions
                    else {
                        System.out.println("You're out of Shield Potions! Pick another action.");
                    }

                    //make the person choose again.
                } else {
                    System.out.println("Invalid choice. Type 1, 2, or 3.\n> ");
                }
            }//end while !turnTaken


            //if the player has made a valid turn
            if (turnTaken){
                //and if the fight is not yet over:
                if (!fight.isBattleOver()){
                    //the boss gets to attack
                    int bDamage = fight.bossTurn();

                    System.out.println(boss.getName() + " attacked for " + bDamage + " damage!");
                }
            }

            //advance the turn number (boss attack depends on turn number) + potion timer
            fight.turnAdvance();

        }//end while !isBattleOver()

        // SWING
        // if the player hasn't died, print that the fight is over. Maybe make this a win screen
        if (player.getHealth() > 0){
            System.out.println("FIGHT OVER!");
        }
    }
}

