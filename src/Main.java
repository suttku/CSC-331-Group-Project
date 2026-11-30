
import java.util.Scanner;

//main class for running the game
public class Main {

    //start the game running logic
    public static void main(String[] args) throws Exception {

        //creates the player named Hero
        Player player = new Player("Hero");

        //sets its starting gold to 20
        player.addGold(20);

        //creates the mao generator
        mapGenerator generator = new mapGenerator();

        //sets the final map
        generator.mapFinal(player);

        //creates a scanner variable for input
        Scanner scanner = new Scanner(System.in);

        //creates a weapon array type for getting the weapon list
        Weapons[] weapons = InvObjects.getWeaponList();

        //if weapons is not null and length is greater than 0
        if (weapons != null && weapons.length > 0) {

            //prompts user to choose weapon to fight with
            System.out.println("\nEquip a weapon before the boss? (0 for none)");

            //iterates through weapons
            for (int i = 0; i < weapons.length; i++) {
                //prints the weapons options
                System.out.println(" " + (i + 1) + ". " + weapons[i].getName());
            }

            //if user inputs a valid integer
            if (scanner.hasNextInt()) {

                //int variable for storing user input
                int pick = scanner.nextInt();

                //if the choice is greater than or equal to 1 and is less than or equal to the length
                if (pick >= 1 && pick <= weapons.length) {

                    //boolean variable for the weapon equipped
                    boolean equipped = player.useItemById(weapons[pick - 1].getId());

                    //if equipped is false
                    if (!equipped) {

                        //tells the user it is not in the inventory along with what the active weapon is
                        System.out.println("Not in inventory; keeping " + player.getActiveWeapon().getName() + ".");
                    }
                }

                //else
            } else {
                scanner.next();
            }
        }

        //allows player to interact with the boss room
        new BossRoom(player).interact(player);
    }
}
