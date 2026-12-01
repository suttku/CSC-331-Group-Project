import java.io.File;
import java.util.Random;
import java.util.Scanner;

public class InvObjects {

    String id;
    String name;

    public String getId(){return this.id;}
    public String getName(){return this.name;}

    public String toString() {return "Item: " + this.name;}

    // This is where we get the list of possible weapons the player can equip
    // Static, so weapons aren't tied to an active player
    static Weapons[] weaponList;
    // Try to generate the list of weapons. This is the equivalent of the `throw Exception` bit in the constructor
    static {
        try {
            weaponList = Generate.loadWeapons();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Weapons getWeapon(int index) {return weaponList[index];}
    public static Weapons[] getWeaponList() {return weaponList;}

}

// -----------------------------------------------------------------------------------------------------------------
// -----------------------------------------------------------------------------------------------------------------

// Potions! handles their usage and creation
class Potions extends InvObjects {

    //defaults and declarations
    private final String HEALTH_ID = "health";
    private final String SHIELD_ID = "shield";
    private final int HEALING_AMOUNT = 20;
    private final float DAMAGE_REDUCTION = 0.5f;
    private final int DURATION = 3;


    // 1-arg constructor. Input ID. Currently has to be health or shield potion.
    public Potions(String id) {
        this.id = id;

        if (id.equals(HEALTH_ID)){
            this.name = "Health Potion";
        } else if (id.equals(SHIELD_ID)) {
            this.name = "Shield Potion";
        }

    }

    // use the potion. effect changes depending on potion id.
    public void use(Player player) {

        if (id.equals(HEALTH_ID)){

            //increase user's health. Make so it can be used by player or boss.
            // if the user's amount of lost health is more than [20], heal [20]
            if ((player.getHealthMax() - player.getHealth()) > HEALING_AMOUNT) {
                player.setHealth(player.getHealth() + HEALING_AMOUNT);
            }
            // if the user's health lost is less than the amount to be healed, heal to max health
            else if ((player.getHealthMax() - player.getHealth()) <= HEALING_AMOUNT) {
                player.setHealth(player.getHealthMax());
            }

            //If Shield potion is used, start the turn duration timer and divide incoming damage by DAMAGE_REDUCTION.
        } else if (id.equals(SHIELD_ID)) {

            player.shieldActivate(DURATION, DAMAGE_REDUCTION);

        }


    }


    @Override
    public String toString() {return "Potion: " + this.name;}

}

// -----------------------------------------------------------------------------------------------------------------
// -----------------------------------------------------------------------------------------------------------------

// VERY IMPORTANT CLASS!!!
// Not only creates the weapons, but also handles attacking and dealing damage
class Weapons extends InvObjects {

    //defaults/declarations
    private int damageMin;
    private int damageMax;
    private double accuracy;
    private double critChance;

    static Random rand = new Random();

    private final static int CRIT_MULTIPLIER = 2;
    private final static int MISS_MULTIPLIER = 0;


    // create the weapon by passing in each of it's attributes
    public Weapons(String id, String name, int damageMin, int damageMax, double accuracy, double critChance) {

        //the "this." means the attribute for this specific instance (or individual weapon)
        //the non "this." versions are the inputs passed into the method
        this.id = id;
        this.name = name;
        this.damageMin = damageMin;
        this.damageMax = damageMax;
        this.accuracy = accuracy;
        this.critChance = critChance;


    }

    // generates an int value using our specific weapon's hit chance and crit chance.
    // returns an integer damage value. Misses return 0 damage.
    public static int attack(Weapons weapon) {
        boolean hit;
        boolean crit;

        // generate a damage value between the weapon's min and max damage
        int damage = rand.nextInt(weapon.damageMin, weapon.damageMax+1);


        // generates random float between 0 and 1
        double hitChance = rand.nextDouble();
        double critChance = rand.nextDouble();

        // if the random generated number is greater than our accuracy threshold, the attack will miss
        // so values from 0 to [accuracy] will hit. Numbers above [accuracy] will miss.
        if (hitChance > weapon.accuracy) {
            hit = false;
        } else {
            hit = true;
        }

        // similar to the hit chance, different generated number is used.
        // values from 0 to [critChance] will crit. Numbers above [critChance] hit normally.
        if (critChance > weapon.critChance) {
            crit = false;
        } else {
            crit = true;
        }

        // if the accuracy roll missed, deal damage * miss multiplier (unless changed, results in 0)
        if (!hit) {
            damage *= MISS_MULTIPLIER;
            // System.out.printf("you missed. ");
        }

        // if the crit roll HITS, AND accuracy HITS, deal damage * crit multiplier
        if (crit && hit) {
            damage *= CRIT_MULTIPLIER;
            // System.out.printf("you got a critical hit! ");
        }

        // this prints to the console how much damage was dealt. Might change/remove later.
        // System.out.printf("you did %d damage!\n", damage);
        return damage;
    }



    // trying to print out a weapon will output the weapon name
    @Override
    public String toString() {return "Weapon: " + this.name;}

}

// -----------------------------------------------------------------------------------------------------------------
// -----------------------------------------------------------------------------------------------------------------

// Generate is used to create the list of weapons in the game.
class Generate {

    // how many lines in the weapons.txt file are used per weapon.
    // a value per line, the file is formatted: weapon id, name, min damage, max damage, accuracy, crit chance.
    final static int LINES_PER_WEAPON = 6;

    // File path for the weapons file
    final static String WEAPONS_FILE_PATH = "CSC-331-Group-Project-master/weapons.txt";

    // given the file path, will read the list-of-weapons file and stores each weapon object in an array
    public static Weapons[] loadWeapons() throws Exception{
        File file = new File("src/weapons.txt");
        if (!file.exists()) {
            file = new File("CSC-331-Group-Project-master/weapons.txt");
        }
        if (!file.exists()) {
            System.out.println("weapons.txt not found (checked src/weapons.txt and weapons.txt). Using fallback weapon.");

            //create a fallback weapon
            Weapons fallback = new Weapons("sword", "AJD Sword", 8, 10, 0.9, 0.1);

            Weapons[] weaponList = {fallback};
        
        }

        //else, if the file DOES exist:
        else{
            Scanner inFile = new Scanner(file);
            // count how many lines are in the file
            int lineCount = 0;
            while (inFile.hasNextLine()) {
                lineCount++;
                //System.out.println(lineCount);
                inFile.nextLine();
            }
            inFile.close();
    
            // use the line count / lines per weapon to get the size to make our weapon list
            Weapons[] weaponList = new Weapons[lineCount / LINES_PER_WEAPON];
    
            // reset the scanner back to the top of the file
            inFile = new Scanner(file);
    
            // line by line, store the attributes of the weapons,
            //  create weapon object from attributes, then add to weapon list
            for (int i = 0; i < (lineCount / LINES_PER_WEAPON); i++) {
                // Read 6 consecutive lines in our exact strict order
                String id = inFile.nextLine().trim();
                String name = inFile.nextLine().trim();
    
                // Convert text lines into numbers
                int minDamage = Integer.parseInt(inFile.nextLine().trim());
                int maxDamage = Integer.parseInt(inFile.nextLine().trim());
                double accuracy = Double.parseDouble(inFile.nextLine().trim());
                double critChance = Double.parseDouble(inFile.nextLine().trim());
    
                // Create the object and store it in our weapon list
                Weapons weapon = new Weapons(id, name, minDamage, maxDamage, accuracy, critChance);
                weaponList[i] = weapon;
            }
            inFile.close();
        }

        return weaponList;
    }

}
