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

    //constructor method for getting the string 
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
        player.addGold(goldAmount);
        System.out.println("You collected " + goldAmount + " gold. Total gold: " + player.getGold());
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
        Random rand = new Random();
        InvObjects reward;

        if (rand.nextBoolean()) {
            if (rand.nextBoolean()) {
                reward = new Potions("health");
            } else {
                reward = new Potions("shield");
            }
        } else {
            Weapons[] availableWeapons = InvObjects.getWeaponList();
            int randIndex = rand.nextInt(availableWeapons.length);
            reward = InvObjects.getWeapon(randIndex);
        }

        player.collect(reward);
        System.out.println("You opened the chest and obtained: " + reward.getName());

    }
}

class Shop extends Room {
    static String name = "Shop room";
    static String description = "You enter the shop and a goblin is sitting there. What would you " +
            "like to purchase? ";

    private static final int HEALTH_POTION_COST = 5;
    private static final int SHIELD_POTION_COST = 7;
    private static final int WEAPON_COST = 10;

    public Shop() {super(name, description); }

    @Override
    public void interact(Player player) {
    Scanner scanner = new Scanner(System.in);
    Weapons[] weapons = InvObjects.getWeaponList();
    Random shopRand = new Random();
    InvObjects shopWeapon = null;
        if (weapons != null && weapons.length > 0) {
            int randIndex = shopRand.nextInt(weapons.length);
            shopWeapon = weapons[randIndex];
        }

    boolean shopping = true;
    while (shopping) {

        System.out.println("Your gold: " + player.getGold());
        System.out.println("Goblin's wares:");
        System.out.println(" 1. Health Potion (" + HEALTH_POTION_COST + " gold");
        System.out.println(" 2. Shield Potion (" + SHIELD_POTION_COST + " gold");
        if (shopWeapon != null) {
            System.out.println(" 3. " + shopWeapon.getName() + " (" + WEAPON_COST + " gold)");
        }
        System.out.println(" 0. Leave shop");
        System.out.print("Enter your choice: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. You step away from the goblin.");
            return;
        }

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                buyItem(player, new Potions("health"), HEALTH_POTION_COST);
                break;
            case 2:
                buyItem(player, new Potions("shield"), SHIELD_POTION_COST);
                break;
            case 3:
                if (shopWeapon != null) {
                    buyItem(player, shopWeapon, WEAPON_COST);
                } else {
                    System.out.println("No weapons available right now.");
                }
                break;
            case 0:
                System.out.println("You decide to leave the shop.");
                shopping = false;
                break;
            default:
                System.out.println("That's not an option. Try again or enter 0 to leave.");
                break;
            }
        }
    }

    private void buyItem(Player player, InvObjects item, int cost) {
        if (player.getGold() < cost) {
            System.out.println("Not enough gold. You have " + player.getGold() + " gold, need " + cost + ".");
            return;
        }

        player.addGold(-cost);
        player.collect(item);
        System.out.println("Purchased " + item.getName() + " for " + cost + " gold: " + player.getGold());

    }
}

class BossRoom extends Room {
    static String name = "Smaug";
    static String description = "You finally reach the end, you walk around the room to search for" +
            "the exit, yet you find a monster the is standing between you and your only way out. " +
            "Now is the time to fight.";
    public BossRoom(Player player) {super(name, description); }
}
