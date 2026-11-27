// This class is where all the combat stuff will be called from.
// Combat methods in a neat place. GUI icon will call fight options from this class.
public class CombatManager {

    private final Boss boss;
    private final Player player;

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

    }

    public int playerAttack(){
        // SWING you can use this to display to the user through the GUI what weapon the user is hitting with
        // you could do something like
        //  (this.player.getName() + " used " + playerWeapon.getName() + " and dealt " + damage + " damage!")
        InvObjects playerWeapon = this.player.getActiveWeapon();
        int damage = this.boss.attack();

        return damage;
    }

    public void playerUseHealthPotion(){


    }

    public void playerUseShieldPotion(){


    }

    //CombatManager version of boss attacking. This all handles creating the boss's attack pattern,
    // extending it if needed, and returning an int value of damage the boss dealt for that turn.
    public int bossTurn() {

        /* SWING you can use this to display to the user through the GUI what attack the boss is hitting with.
         you could do something like
         (this.boss.getName + " used " + bossWeapon.getName() + "and dealt " + damage + " damage!")
         BE AWARE!!! there's a boss weapon with id "wait" that deals 0 damage.
         Please print out a different message for that weapon, thanks! */
        Weapons bossWeapon = this.boss.getCurrentWeapon();
        float damage = this.boss.attack();

        //multiply the damage by any possible reduction the player might have
        damage *= player.getDamageReduction();

        //since damage is going to be all integers, round down the damage taken.
        return (int) Math.floor(damage);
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

}
