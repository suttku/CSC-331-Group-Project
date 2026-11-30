//utility for getting a random number
import java.util.Random;

//utility for using scanner for reading
import java.util.Scanner;

//parent class for rooms, with a constructor for name and description
public class Room {

    //Creates a string variable
    String name;

    //Creates a string variable
    String description;

    //constructor method for getting the setting the string type name and description
    public Room(String name, String description) {

        //sets this name variable
        this.name = name;

        //sets this description variable
        this.description = description;
    }

    //string method for getting the name
    public String getName() {

        //returns the name
        return name;
    }

    //string method for getting the description
    public String getDescription() {

        //returns the description
        return description;
    }

    //method for interacting with the player
    public void interact(Player player) {
        System.out.println("Nothing happens in this room");
    }
}

//class that extends room class for giving the player gold
class Gold extends Room {

    //creates a string variable for the name of the gold room
    static String name = "Gold room";

    //creates a string variable for the description of the gold room
    static String description = "You walk into a room and come across 5 gold coins";

    //method for using the parent class' constructor
    public Gold() {

        //calls the parent constructor with the gold room's name and description
        super(name, description);
    }
    //int variable for the gold amount
    int goldAmount = 5;

    //overrides the interact method
    @Override

    //method for interacting with the room and updating the players gold they carry
    public void interact(Player player) {

        //adds the gold amount to the player
        player.addGold(goldAmount);

        //tells the user they collected that amount of gold and how much gold they currently have
        System.out.println("You collected " + goldAmount + " gold. Total gold: " + player.getGold());
    }

}

//class that extends room, shows the name and description of the Chest, and interacts with the player,
// adding the chests item to the players inventory
class Chest extends Room {

    //string variable for the name of the chest room
    static String name = "Chest room";

    //string variable for the description of the chest room
    static String description = "You walk into the room and come across a mysterious wooden chest." +
            " You can smell the the muskiness of the wood as you approach the chest. Must be from " +
            "the moisture from the cave. The golden handles on it may mean there is something " +
            "that could be something useful inside. Open it?";

    //method for using the parent class' constructor
    public Chest() {

        //uses parent constructor with the chest class' name and description
        super(name, description);
    }

    //used to override the parent class' interact method
    @Override

    //method for interacting with the room, using player, and updating the player's inventory
    public void interact(Player player) {

        //random variable
        Random rand = new Random();

        //creates an InvObject type variable
        InvObjects reward;

        //if random boolean is true
        if (rand.nextBoolean()) {

            //if random boolean is true
            if (rand.nextBoolean()) {

                //sets reward to a health potion
                reward = new Potions("health");

                //else
            } else {

                //sets reward to a shield potion
                reward = new Potions("shield");
            }
            //else
        } else {

            //creates an array variable set the list of weapons available
            Weapons[] availableWeapons = InvObjects.getWeaponList();

            //interns a random index from the availableWeapons array
            int randIndex = rand.nextInt(availableWeapons.length);

            //sets the reward to the weapon of the random index
            reward = InvObjects.getWeapon(randIndex);
        }

        //adds the reward to the players inventory
        player.collect(reward);

        //tells the user that they obtained that weapon
        System.out.println("You opened the chest and obtained: " + reward.getName());

    }
}

//class that extends room for getting the name and description of the Shop, sets the costs,
// allows player to interact with the room and to purchase the item, and updates the player's
// inventory and gold amount
//can interact with the shop any amount of times until player decides to leave
class Shop extends Room {

    //string variable for the name
    static String name = "Shop room";

    //string variable for the description
    static String description = "You enter the shop and a goblin is sitting there. What would you " +
            "like to purchase? ";

    //int variable for the health potion cost
    private static final int HEALTH_POTION_COST = 5;

    //int variable for the shield potion cost
    private static final int SHIELD_POTION_COST = 7;

    //int variable for the weapon cost
    private static final int WEAPON_COST = 10;

    //method for updating constructor with the shop's name and description
    public Shop() {

        //uses parent constructor with the shop's name and description
        super(name, description);
    }

    //used to override the interact method in the parent class
    @Override

    //method for player interacting with the room, being able to purchase items getting user input
    //for choosing the item, updating the player's gold amount and inventory, and creating the shop.
    //The shop should have a shield potion, health potion, and a random weapon.
    public void interact(Player player) {

        //scanner variable allowing user to type
        Scanner scanner = new Scanner(System.in);

        //weapons array variable for creating an array of the weapons list
        Weapons[] weapons = InvObjects.getWeaponList();

        //random variable
        Random shopRand = new Random();

        //InvObjects variable set to null
        InvObjects shopWeapon = null;

        //if weapons is not null and the length is greater than 0
        if (weapons != null && weapons.length > 0) {

            //int variable for getting a random index in weapons array
            int randIndex = shopRand.nextInt(weapons.length);

            //set shop weapon to the weapon at the random index of the array
            shopWeapon = weapons[randIndex];
        }

        //boolean variable set to true
        boolean shopping = true;

        //while shopping is true
        while (shopping) {

            //prints your gold amount
            System.out.println("Your gold: " + player.getGold());

            //prints Goblin's wares:
            System.out.println("Goblin's wares:");

            //Prints the health potion and its cost and the number associated with it
            System.out.println(" 1. Health Potion (" + HEALTH_POTION_COST + " gold");

            //Prints the shield potion, its cost, and the number associated with it
            System.out.println(" 2. Shield Potion (" + SHIELD_POTION_COST + " gold");

            //if shop weapon is not null
            if (shopWeapon != null) {

                //prints the shop weapons name, its cost, and the number associated with it
                System.out.println(" 3. " + shopWeapon.getName() + " (" + WEAPON_COST + " gold)");
            }

            //print leave shop with 0 associated with it
            System.out.println(" 0. Leave shop");

            //Prompts the user to enter the number associated with the item that the player would like
            // to purchase
            System.out.print("Enter your choice: ");

            //if the user types anything other than an int
            if (!scanner.hasNextInt()) {

                //tells the user that the input is invalid and that you are stepping away from the goblin
                System.out.println("Invalid input. You step away from the goblin.");

                //returns nothing
                return;
            }

            //int variable set to the users input
            int choice = scanner.nextInt();

            //switch for going to the specific number the user put in and uses buy helper method for
            // updating the users gold and inventory
            switch (choice) {

                //in the case that the user typed one
                case 1:

                    //calls buyItem and adds a health potion to the users inventory and updates
                    // the players gold
                    buyItem(player, new Potions("health"), HEALTH_POTION_COST);

                    //breaks out of the switch
                    break;

                //in the case that the user typed two
                case 2:

                    //calls buyItem and adds a shield potion to the users inventory and updates
                    // the player's gold amount.
                    buyItem(player, new Potions("shield"), SHIELD_POTION_COST);

                    //breaks out of the switch
                    break;

                //in the case that the user typed 3
                case 3:

                    //if the shop weapon is not null
                    if (shopWeapon != null) {

                        //calls buyItem, adds weapon to the player's inventory and updates the player's
                        // gold amount
                        buyItem(player, shopWeapon, WEAPON_COST);

                        //else
                    } else {

                        //tells the user that there are no weapons available
                        System.out.println("No weapons available right now.");
                    }

                    //breaks out of the switch
                    break;

                //in the case that the user types 0
                case 0:

                    //lets the user know that they decided to leave the shop
                    System.out.println("You decide to leave the shop.");

                    //sets shopping to false
                    shopping = false;

                    //breaks out of the switch
                    break;

                //default case
                default:

                    //lets the player know that the user typed an incorrect choice, and tells the user
                    // to either try another item or to leave
                    System.out.println("That's not an option. Try again or enter 0 to leave.");

                    //breaks out of the switch
                    break;
            }
        }
    }

    //helper method used for the item purchasing logic, adding the item to the inventory and
    // updating the player's gold amount
    private void buyItem(Player player, InvObjects item, int cost) {

        //if the player's gold is less than the cost of the item the user wanted to purchase
        if (player.getGold() < cost) {

            //tells the user they do not have enough gold, reminds them how much gold they have, and how
            // much they need to purchase the item
            System.out.println("Not enough gold. You have " + player.getGold() + " gold, need " + cost + ".");

            //returns nothing
            return;
        }

        //decreases the players total gold by the cost of the item they purchased
        player.addGold(-cost);

        //adds the item the user purchased to the players inventory
        player.collect(item);

        //tells the user that they purchase the specific item for the amount it costs,
        // and lets the user know how much gold they have after purchasing the item.
        System.out.println("Purchased " + item.getName() + " for " + cost + " gold: " + player.getGold());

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
        Scanner input = new Scanner(System.in);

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
