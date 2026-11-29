import java.util.ArrayList;
import java.util.List;

public class Player {

    // constants
    final int DEFAULT_HEALTH_MAX = 100;
    // if we make sprites, id will be used to get character sprite.
    final String DEFAULT_PLAYER_SPRITE_ID = "player";


    // defaults/declarations
    private String id = DEFAULT_PLAYER_SPRITE_ID;
    private String name;
    private int healthMax = DEFAULT_HEALTH_MAX;
    private int health = DEFAULT_HEALTH_MAX;

    private int turn = 0;
    private boolean shieldActive = false;
    private int shieldTurnsRemaining = 0;
    private float damageReduction = 1;
    private List<InvObjects> inventory = new ArrayList<>();
    private int gold = 0;

    // The default weapon that the player has equipped at the start of the game: The Fist
    private final Weapons DEFAULT_WEAPON = new Weapons("fists", "Fists",
            1, 2, 1.0, 0.1);
    private InvObjects activeWeapon = DEFAULT_WEAPON;



    // 1 arg constructor. Input name.
    public Player (String name) throws Exception {
        this.name = name;
    }

    // prints out the inventory
    public void seeInventory() {
        System.out.println("You are currently holding:\n" + this.inventory);
    }

    // simply adds a given item to the inventory
    public void collect(InvObjects item) {
        this.inventory.add(item);
    }

    // Handles consuming potions and equipping weapons
    public void use(InvObjects item) {

        // first, check if the inventory even has that item in it
        if (this.inventory.contains(item)){

            // If the item was a Potion
            if (item instanceof Potions) {

                // print "Consumed [Item]"
                System.out.println("Consumed " + item.getName());

                //actually use the item.
                // (casting to Potions class shouldn't error because it already had to be a potion to get this far)
                ((Potions) item).use(this);

                //remove it from the inventory
                this.inventory.remove(item);

            // If the item selected was a weapon:
            } else if (item instanceof Weapons) {

                // print "Equipped [Item]"
                System.out.println("Equipped " + item.getName());

                // set that weapon as the currently active weapon
                setActiveWeapon(item);

            }

        // If the inventory doesn't have the item, make that known.
        } else{

            //item doesn't exist
            System.out.println("item no existo");
        }
    }//end use

    //This method looks for an item by its ID and uses it if found. If not, returns false.
    public boolean useItemById(String id){
        boolean found = false;

        //check through item in the inventory until found is true
        for (int i = 0; i < this.inventory.size() && !found; i++){

            //if current item is the one we're looking for by id:
            if (this.inventory.get(i).getId().equals(id)){
                //use the item and mark that we found it
                this.use(this.inventory.get(i));
                found = true;
            }
        }

        return found;
    }

    //similar to the last method,
    //searches for all instances of an item matching a given id and returns how many exist
    public int countItemById(String id){
        int count = 0;

        //check through inventory for item matching the id
        for (InvObjects item: this.inventory){

            //if found, add 1 to the count
            if (item.getId().equals(id)){
                count++;
            }
        }

        return count;
    }

    //Activates the damage reduction from the potion.
    public void shieldActivate(int duration, float reduction){

        //set the shield to 3 turns remaining and the reduction to half
        this.shieldTurnsRemaining = duration;

        //if there are still more turns left in on the shield, reduce damage
        // (shield timer ticks down when player advances turn)
        if (this.shieldTurnsRemaining > 0) {
            this.damageReduction = reduction;
            this.shieldActive = true;
        }
        //if shield turns remaining is 0 or negative, revert the damage reduction
        else {
            this.damageReduction = 1;
            this.shieldActive = false;
        }
    }



    // Attack with currently equipped weapon
    public int attack() {
        int damage = 0;

        // try to cast the InvObject weapon as a Weapons weapon
        try {
            // if successful, attack and return damage from that weapon
            damage = Weapons.attack((Weapons) this.activeWeapon);

        // if cast failed, then a Weapons weapon isn't equipped. Print that and deal no damage.
        // This shouldn't actually come into play unless the user *somehow* equips a potion in their weapon slot
        } catch (ClassCastException e) {
            System.out.println("You don't have a weapon equipped.");
        }

        return damage;
    }



    //during combat, used to advance turn count
    public void turnAdvance(){
        this.turn++;

        //tick down shield timer
        if (this.shieldTurnsRemaining > 0) {
            this.shieldTurnsRemaining--;

            //just double make sure that the damage reduction goes back to normal
            if (this.shieldTurnsRemaining <= 0){
                this.damageReduction = 1;
                this.shieldActive = false;
            }
        }
    }
    //at the start/end of combat, used to reset turn count and shield reduction
    public void turnReset(){this.turn = 0; this.damageReduction = 1;}
    public int getTurn(){return this.turn;}

    //get the damage reduction (for when the shield is active vs not)
    public float getDamageReduction() {return this.damageReduction;}

    // getter for Name and ID
    public String getId(){return this.id;}
    public String getName(){return this.name;}

    // getter and setter for Current Health
    public int getHealth(){return this.health;}
    public void setHealth(int value){this.health = value;}

    // getter and setter for MAX Health
    public int getHealthMax(){return this.healthMax;}
    public void setHealthMax(int value){this.healthMax = value;}

    // getter and setter for Weapon
    public InvObjects getActiveWeapon(){return this.activeWeapon;}
    public void setActiveWeapon(InvObjects item){this.activeWeapon = item;}

    // getter and setter(s) for gold
    public int getGold(){return this.gold;}
    public void setGold(int value){this.gold = value;}
    public void addGold(int value){this.gold += value;}



    public String toString() {return "Name: " + this.name + " Health: " + this.health + "/" + this.healthMax + "";}

}
