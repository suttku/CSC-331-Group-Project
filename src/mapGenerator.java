//Used for generating random numbers
import java.util.Random;
//Used for scanning user inputs and reading
import java.util.Scanner;

/*
Overarching class for generating the map and going through the progression of the map.
 */
public class mapGenerator {
    //variable representing the letter you see on the map for the chest
    final String chest = "C";

    //variable representing the letter you see on the map for the gold

    final String gold = "G";

    //variable representing the letter you see on the map for the shop
    final String shop = "S";

    //variable representing the letter you see on the map
    final String boss = "Boss";

    //variable determining the map length
    final int mapLength = 10;

    //variable for determining the mao width
    final int mapWidth = 7;

    //creates an empty 2D array for map
    String[][] map = new String[mapLength][mapWidth];

    //creates the random variable
    Random rand = new Random();

    //method for populating the map for full of 0s
    public void mapInitializer() {

        //iterating over the rows
        for (int r = 0; r < mapLength; r++) {

            //iterating over the columns for each row
            for (int c = 0; c < mapWidth; c++) {

                //sets the cell to 0, this will for now be every cell
                map[r][c] = "0 ";
            }
        }

        //sets the starting point of the map marked with an asterisk,
        // this will let you know where you are
        map[0][(mapWidth) / 2] = randRoom() + "*";
    }

    //method for displaying the map to the user
    public void displayMap() {

        //iterates through rows in reverse order
        for (int r = mapLength - 1; r >= 0; r--) {

            //iterates over the columns
            for (int c = 0; c < mapWidth; c++) {

                //prints each cell separated by a space
                System.out.print(map[r][c] + " ");
            }

            //goes to the next line when done printing the cells in the row
            System.out.println();
        }
    }

    //method for generating a random room
    public String randRoom() {

        //creates an array of the rooms
        String[] roomTypes = {chest, gold, shop};

        //generates a random index in the roomTypes array
        int randIndex = rand.nextInt(roomTypes.length);

        //returns the room of the random index with a space
        return roomTypes[randIndex] + " ";
    }

    //method for populating the array filled with the rooms
    public void populator() {

        //iterates through the rows
        for (int r = 0; r < mapLength - 1; r++) {

            //iterates through the columns
            for (int c = 0; c < mapWidth; c++) {

                //if the selected cell does not equal 0
                if (!map[r][c].equals("0 ")) {

                    //sets boolean to false for default
                    boolean addedAny = false;
                    //if the cell up one and to the left 1 is 0
                    if (c > 0 && map[r + 1][c - 1].equals("0 ")) {

                        //if random boolean is true
                        if (rand.nextBoolean()) {

                            //populates the cell up one, left one to a random room
                            map[r + 1][c - 1] = randRoom();

                            //sets boolean addedAny to true if a room was generated
                            addedAny = true;
                        }
                    }

                    //if cell up one is 0
                    if (map[r + 1][c].equals("0 ")) {

                        //if random boolean is true
                        if (rand.nextBoolean()) {

                            //populates cell up one to a random room
                            map[r + 1][c] = randRoom();

                            //sets addedAny to true is a random room was generated
                            addedAny = true;
                        }
                    }

                    //if c is not the farthest to the right and the cell, up one right one is 0
                    if (c < mapWidth - 1 && map[r + 1][c + 1].equals("0 ")) {

                        //if random boolean is true
                        if (rand.nextBoolean()) {

                            //sets cell, up one, right one to a random room
                            map[r + 1][c + 1] = randRoom();

                            //sets addedAny to true if a random room was generated
                            addedAny = true;
                        }
                    }

                    /*
                    designed as a fail-safe so that if no rooms were generated, it forces a room to generate
                     */
                    //If addedAny is false
                    if (!addedAny) {
                        //if col directly above the current cell is "0 "
                        if (map[r+1][c].equals("0 ")) {
                            //sets room directly above it to a random room
                            map[r+1][c] = randRoom();
                        }
                        //if col is right of the beginning of the row and up one and to the left is "0 "
                        else if (c > 0 && map[r + 1][c - 1].equals("0 ")) {
                            //sets room up and left one to a random room
                            map[r+1][c-1] = randRoom();
                        }
                        //if col is left of the end of the row and up one and to the right is "0 "
                        else if (c < mapWidth - 1 && map[r + 1][c + 1].equals("0 ")) {
                            //sets room up one right one to a random room
                            map[r+1][c+1] = randRoom();
                        }
                    }
                }
            }
        }
    }

    //method for calling everything from the map creation to the map progression
    public void mapFinal(Player player) throws Exception {

        //creates the map full of 0s
        mapInitializer();

        //populates the map full of rooms
        populator();

        //displays the map to the user
        displayMap();

        //progresses the player through the map
        mapProgression(player);
    }

    //method for creating the room by calling the specific room class, extended from Rooms
    private Room createRoom(String cellValue) {

        //trims the cell so that it is just the letter that remains
        String code  = cellValue.replace("*", "").trim();

        //calls the room class for specific letter
        switch (code) {

            //in the case that it is G
            case "G":

                //calls the Gold class
                return new Gold();

            //in the case that it is C
            case "C":

                //calls the Chest class
                return new Chest();

            //in the case that it is S
            case "S":

                //calls the Shop class
                return new Shop();

            //default case is that the room in unknown and empty
            default:

                //calls Room with an unknown room as the name and description being that it is empty
                return new Room("Unknown Room", "An empty room.");
        }
    }

    //creates the method for progressing through the map
    public void mapProgression(Player player) throws Exception {

        //creates scanner variable for input
        Scanner input = new Scanner(System.in);

        //int variable for row set to 0
        int pRow = 0;

        //int variable for column set to the center of the row
        int pCol = mapWidth / 2;

        //Prints the prompt, letting the user know that the run begins
        System.out.println("\n--- BEGIN YOUR DUNGEON RUN ---");

        //creates a room variable and calls the room of the selected cell
        Room startRoom = createRoom(map[pRow][pCol]);

        //prints the name of the room
        System.out.println("\n--- " + startRoom.getName() + " ---");

        //prints the description the room
        System.out.println(startRoom.getDescription());

        //lets the player interact with the room and updates its inventory/gold
        startRoom.interact(player);

        //while the current row is less that the top row
        while (pRow < mapLength - 1) {

            //int variable for the row after the current row
            int nextRow = pRow + 1;

            //boolean variable determining if the column number is not 0, and it does not equal 0
            boolean hasLeft = (pCol > 0 && !map[nextRow][pCol - 1].equals("0 "));

            //boolean variable determining if the next cell directly above the current is not 0
            boolean hasStraight = !map[nextRow][pCol].equals("0 ");

            //boolean variable determining if the column is less than the furthest column, and
             //the next cell up one, over right is not 0
            boolean hasRight = (pCol < mapWidth - 1 && !map[nextRow][pCol + 1].equals("0 "));

            //if there is no path straight, left, or right
            if (!hasLeft && !hasStraight && !hasRight) {

                //tells user they have reached a dead end
                System.out.println("No paths forward! Dead end.");

                //ends the code
                break;
            }

            //tells user the current place they are at
            System.out.println("\nYou are currently at Row " + pRow + ", Col " + pCol);

            //tells user they are about to tell the user the possible paths forward
            System.out.println("Available Paths:");

            //if you can go left
            if (hasLeft) {

                //tells user that they can type left to go to the room
                System.out.println("  -> Type 'left' to go to: " + map[nextRow][pCol - 1].trim());
            }

            //if you can go straight
            if (hasStraight) {

                //tells the user that they can type straight to the room
                System.out.println("  -> Type 'straight' to go to: " + map[nextRow][pCol].trim());
            }

            //if you can go right
            if (hasRight) {

                //tells the user that they can type right to go to the room
                System.out.println("  -> Type 'right' to go to: " + map[nextRow][pCol + 1].trim());
            }

            //asks user what direction they want to go
            System.out.print("Which way would you like to go? ");

            //string variable for the direction the user decides to go
            String move = input.next().toLowerCase();

            //boolean variable set initially to false
            boolean movedSuccessfully = false;

            //if user types left and left is a path
            if (move.equals("left") && hasLeft) {

                //takes out the current cells curser indicator
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                //sets the row to the next row
                pRow = nextRow;

                //sets the column to the current column minus one
                pCol = pCol - 1;

                //sets your curser, the asterisk, to the current cell
                map[pRow][pCol] = map[pRow][pCol].trim() + "*";

                //sets the movedSuccessfully variable to true
                movedSuccessfully = true;

                //else if the user types straight and straight has a path
            } else if (move.equals("straight") && hasStraight) {

                //removes the asterisk of the current cell
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                //sets the row to the next row
                pRow = nextRow;

                //gives the current cell and asterisk
                map[pRow][pCol] = map[pRow][pCol].trim() + "*";

                //sets movedSuccessfully to true
                movedSuccessfully = true;

                //else if the user typed right and right has a path
            } else if (move.equals("right") && hasRight) {

                //removes the asterisk of the current cell
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                //sets row to the next row
                pRow = nextRow;

                //increments the column by one
                pCol = pCol + 1;

                //adds an asterisk to the current cell
                map[pRow][pCol] = map[pRow][pCol].trim() + "*";

                //sets movedSuccessfully to true
                movedSuccessfully = true;
            }

            //if movedSuccessfully is true
            if (movedSuccessfully) {

                //tells the user that they moved in that direction
                System.out.println("You moved " + move + "!");

                //displays the updated map
                displayMap();

                //creates a room variable set to calling the room associated with the new current room
                Room currentRoom = createRoom(map[pRow][pCol]);

                //prints out the current rooms name
                System.out.println("\n--- " + currentRoom.getName() + " ---");

                //prints the current room's description
                System.out.println(currentRoom.getDescription());

                //allows the player to interact with the room, updating the player's gold and/or inventory
                currentRoom.interact(player);

                //otherwise, tells user that there choice is invalid and to try typing any of the directions
            } else {
                System.out.println("Invalid choice or path not available. Try typing 'left', 'straight', or 'right'.");
            }
        }

        //tells the user that they have reached the end of the map
        System.out.println("\nYou have reached the end of the map! Entering the boss room.");

        //creates a Boss type variable to creat a new boss, sets it's id, name, max health and health
        Boss  boss = new Boss("boss_smaug", "Smaug", 100, 100);
    }
}
