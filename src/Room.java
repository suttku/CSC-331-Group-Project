public class Room {
    String name;
    String description;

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
        System.out.println("[Stub] Opening chest... giving item...");
        InvObjects reward = InvObjects.getWeapon(0);
        System.out.println("You opened the chest and obtained: " + reward.getName());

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
}
