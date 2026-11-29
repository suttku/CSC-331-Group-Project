// This class is where all the combat stuff will be called from.
// Combat methods in a neat place. GUI icon will call fight options from this class.
public class CombatManager {

    private final Boss boss;
    private final Player player;

    private final String HEALTH_POTION_ID = "health";
    private final String SHIELD_POTION_ID = "shield";
    private int hPotsRemaining = 0;
    private int sPotsRemaining = 0;

    //Hello GUI Manager!
    /* This class is where you're gonna be assigning most the gui buttons to.
       Each method isn't gonna output much to the screen. I don't know how you want to do that.
       But I'm making it so in the combat screen, many of these methods are what the player will click on a GUI.
       There will likely be a GUI button for the methods of each of these actions:
       playerAttack (returns int value of damage),
       playerInventory (lists the items in the inventory, including weapons. Also counts potion amounts),
       playerUseHealPotion and playerUseShieldPotion (will show how many the player has after they see their inventory)
       I don't know if you want to just have each potion button on screen or if you want to have
        to open the inventory first. I don't know how the GUI software works, so that's up to you :)
       Oh, and there's a gameOver() method. You should make that display a game over screen. (maybe have it display a
        score or something? Like gold count maybe?)
     */

    /*turn sequence HAS TO be:
        Player choose action (attack/potion)
        Player action resolves (apply damage or appy potion effect)
        CHECK IF BOSS DIED!!!
        Boss Attacks (attack pattern predetermined)
        Boss action resolves (damage player)
        HERE Tick up turn count and lower shield potion duration.
        then check if player died. If dead, game over
     */

    // 2-arg constructor. Player and BOSS
    public CombatManager(Player player, Boss boss){

        this.player = player;
        this.boss = boss;

        // SWING! can you display this number next to the potion name on the ui?
        // like "Health Potion (1)" if there's 1
        hPotsRemaining = this.player.countItemById(HEALTH_POTION_ID);
        sPotsRemaining = this.player.countItemById(SHIELD_POTION_ID);


    }

    // Method to be called a GUI button to make the player attack with their equipped weapon
    public int playerAttack(){

        //attack with the player's currently equipped weapon
        int damage = this.player.attack();

        //take that damage out of the boss's health
        this.boss.setHealth(this.boss.getHealth() - damage);

        return damage;
    }

    // Method to be called by a GUI button to
    //  make the player use a health potion. returns if this action would consume the player's turn or not.
    public boolean playerUseHealthPotion(){
        boolean usedTurn = false;

        // if true, potion was used. False, nothing happened.
        if (player.useItemById(HEALTH_POTION_ID)) {

            // if a potion was used, get a quick recount
            hPotsRemaining = this.player.countItemById(HEALTH_POTION_ID);

            // SWING!! maybe put some text on the screen or something?
            System.out.println("You drank a Health Potion! Health is now " +
                    player.getHealth() + "/" + player.getHealthMax());
            usedTurn = true;
        }
        else {
            System.out.println("You have no healing potions");
        }

        return usedTurn;
    }

    // Method to be called by a GUI button to
    //  make the player use a shield potion. returns if this action would consume the player's turn or not.
    public boolean playerUseShieldPotion(){
        boolean usedTurn = false;

        // if true, potion was used. False, nothing happened.
        if (player.useItemById(SHIELD_POTION_ID)) {

            // if a potion was used, get a quick recount
            sPotsRemaining = getSPots();

            // SWING!! maybe put some text on the screen or something?
            System.out.println("You drank a Shield Potion! 3 turns of halved damage!");
            usedTurn = true;
        }
        else {
            System.out.println("You have no shield potions");
        }

        return usedTurn;
    }

    //CombatManager version of boss attacking. This all handles creating the boss's attack pattern,
    // extending it if needed, and returning an int value of damage the boss dealt for that turn.
    public int bossTurn() {

        /* SWING you can use this to display to the user through the GUI what attack the boss is hitting with.
         you could do something like
         (this.boss.getName + " used " + bossWeapon.getName() + "and dealt " + damage + " damage!")
         BE AWARE!!! there's a boss weapon with id "wait" that deals 0 damage.
         Please print out a different message for that weapon, thanks! */
        // this
        Weapons bossWeapon = this.boss.getCurrentWeapon();
        float damage = this.boss.attack();

        //multiply the damage by any possible reduction the player might have
        // no potion = 1x damage; yes potion = 0.5x damage
        damage *= this.player.getDamageReduction();

        //since damage is going to be all integers, round down the damage taken.
        int flooredDamage = (int) Math.floor(damage);

        //DAMAGE THE PLAYER!
        this.player.setHealth(this.player.getHealth() - flooredDamage);

        return flooredDamage;
    }

    // advances both the player's turn and the boss
    public void turnAdvance(){
        //player's turn advance also ticks down the shield potion timer
        this.player.turnAdvance();
        this.boss.turnAdvance();
    }
    
    //resets both the player's turn and the boss
    public void turnReset(){
        //player's turn reset also resets the shield reduction to 1 (none)
        player.turnReset();
        boss.turnReset();
    }

    public int getTurn(){
        int turn = 0;
        int pTurn = this.player.getTurn();
        int bTurn = this.boss.getTurn();

        //if both turns have advanced, use the advanced turn count
        if (pTurn == bTurn){
            turn = this.player.getTurn();
        }
        //if only one has advanced, use the earlier number (player goes first, so would have larger turn number)
        else {
            turn = this.boss.getTurn();
        }

        return turn;
    }

    // flag that controls whether combat is done or still ongoing.
    public boolean isBattleOver(){
        boolean gameDone = false;

        // if player died, game over
        if (this.player.getHealth() <= 0){
            gameDone = true;
            gameOver();
        }
        // if boss died and player still alive
        else if (this.boss.getHealth() <= 0 && this.player.getHealth() > 0){
            gameDone = true;
            //victory screen will be determined in the room
        }
        return gameDone;
    }

    // SWING change this to show a game over image or whatever it is you want to show
    public void gameOver(){
        int gold = this.player.getGold();
        System.out.println("YOU DIED! GAME OVER");
        System.out.println("Held gold: " + gold);
    }

    //getters for number of each potion in the player's inventory
    public int getSPots() {return this.player.countItemById(SHIELD_POTION_ID);}
    public int getHPots() {return this.player.countItemById(HEALTH_POTION_ID);}

}
