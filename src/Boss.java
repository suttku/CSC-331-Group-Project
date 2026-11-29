import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Boss {

    //random
    Random rand = new Random();

    //constants
    final int WAIT_SLOT = 3;
    final int HEAVY_SLOT = 4;
    final int INITIAL_ATTACKS_LINEUP_LENGTH = 10;
    final int THRESHOLD_TO_GEN_NEW_ATTACKS = 8;

    //constants for the main [4] attacks
    final Weapons STANDARD_ATTACK = new Weapons("boss_attack_standard", "Claw Attack",
            7, 10, 0.75, 0.1);

    final Weapons ALTERNATE_ATTACK = new Weapons("boss_attack_alternate", "Tail Attack",
            10, 12, 0.75, 0.01);

    final Weapons WAITING_MOVE = new Weapons("boss_wait", "Wait",
            0, 0, 0.0, 0.00);

    final Weapons HEAVY_ATTACK = new Weapons("boss_attack_heavy", "Fire Breath",
            20, 25, 0.85, 0.05);


    // Group all standard attacks together to be used in random selection
    final Weapons[] STANDARD_ATTACKS = {STANDARD_ATTACK, ALTERNATE_ATTACK};

    // list to store attacks
    List<Weapons> attackPattern = new ArrayList<>();

    // defaults/declarations
    // id will be used to fetch sprites if we end up using it
    private String id;
    private String name;
    private int healthMax;
    private int health;

    //used for fetching weapons out of the attack pattern list
    int turn = 0;



    // 4-arg constructor. Requires id, name, max health, and current health.
    public Boss(String id, String name, int healthMax, int health){

        this.id = id;
        this.name = name;
        this.healthMax = healthMax;
        this.health = health;

        // generates the first [10] attacks that the boss will do
        this.attackPattern = generateAttackPattern();
        this.turn = 0;

    }


    // generate the first [10] attacks that the boss will do.
    // attacks 4, 9, 14, etc. will always be a wait move.
    // attacks 5, 10, 15, etc. will always be a strong attack.
    private List<Weapons> generateAttackPattern() {

        // Create a temporary list to hold the new attacks
        List<Weapons> newPattern = new ArrayList<>();


        for (int i = 0; i < INITIAL_ATTACKS_LINEUP_LENGTH; i++) {

            //put the waiting command in slots 4, 9, (etc. if extended)
            if (i % 5 == WAIT_SLOT) {
                newPattern.add(WAITING_MOVE);
            }
            //put the heavy hit move in slots 5, 10, (etc. if extended)
            else if (i % 5 == HEAVY_SLOT) {
                newPattern.add(HEAVY_ATTACK);
            }
            //for attacks 1-3, 6-8, (etc. if extended), randomly choose between standard and alt attacks
            else {

                // generates a random number from 0 to the amount of attacks (exclusive).
                // Using the array's length ensures it always matches the pool of standard attacks if more are added.
                int randomIndex = rand.nextInt(STANDARD_ATTACKS.length);

                // Fetch the attack using the random index and add it to our pattern
                newPattern.add(STANDARD_ATTACKS[randomIndex]);
            }
        }
        return newPattern;
    }//end generateAttackPattern

    // as to not just generate a hundred attacks all at once, only add more attacks to the list when needed.
    // this function generates a new pattern of another [10] attacks and adds it to the end of our current attack list
    private void extendAttackPattern() {

        // create another temp list and assign it a newly generated attack pattern
        List<Weapons> extendedPattern = generateAttackPattern();

        // add all items from the ext pattern list into our used attack pattern list
        this.attackPattern.addAll(extendedPattern);

        return;
    }

    // calls the Weapons class attack command.
    // Will pass the current boss attack from the attackPattern into it
    // returns an integer damage value. Misses return 0 damage.
    public int attack() {

        // extend our attack list when we get near the end of it (attack 9 of 10)
        if (this.turn % INITIAL_ATTACKS_LINEUP_LENGTH == THRESHOLD_TO_GEN_NEW_ATTACKS) {

            extendAttackPattern();
        }

        //attack with current weapon in the list for this turn
        return Weapons.attack(this.attackPattern.get(this.turn));
    }

    //used to tell the player what attack the boss is doing
    public Weapons getCurrentWeapon(){return this.attackPattern.get(this.turn);}

    //during combat, used to advance turn count
    public void turnAdvance(){this.turn++;}

    //at the start/end of combat, used to reset turn count
    public void turnReset(){this.turn = 0;}
    public int getTurn() {return this.turn;}

    // getter for Name and ID
    public String getId(){return this.id;}
    public String getName(){return this.name;}

    // getter and setter for Current Health
    public int getHealth(){return this.health;}
    public void setHealth(int value){this.health = value;}

    // getter and setter for MAX Health
    public int getHealthMax(){return this.healthMax;}
    public void setHealthMax(int value){this.healthMax = value;}

    public String toString() {return "Name: " + this.name + " Health: " + this.health + "/" + this.healthMax + "";}


}


