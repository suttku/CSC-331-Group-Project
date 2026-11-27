import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class mapGenerator {
    final String chest = "C";
    final String gold = "G";
    final String shop = "S";
    final String bet = "B";
    final String boss = "Boss";
    final int mapLength = 10;
    final int mapWidth = 7;
    String[][] map = new String[mapLength][mapWidth];
    Random rand = new Random();

    public void mapInitializer() {
        for (int r = 0; r < mapLength; r++) {
            for (int c = 0; c < mapWidth; c++) {
                map[r][c] = "0 ";
            }
        }
        map[0][(mapWidth) / 2] = randRoom() + "*";
    }

    public void displayMap() {
        for (int r = mapLength - 1; r >= 0; r--) {
            for (int c = 0; c < mapWidth; c++) {
                System.out.print(map[r][c] + " ");
            }
            System.out.println();
        }
    }

    public String randRoom() {
        String[] roomTypes = {chest, gold, shop, bet};
        int randIndex = rand.nextInt(roomTypes.length);
        String pickedRoom = roomTypes[randIndex] + " ";
        return pickedRoom;
    }

    public int linkNum(int r, int c) {
        int num = rand.nextInt(3) + 1;
        return num;
    }

    public void moveOptions(int r, int c) {
        if (c == 0) {
            if (!map[r + 1][c].equals("0 ")) {
                System.out.print("Forward ");
            }
            if (!map[r + 1][c + 1].equals("0 ")) {
                System.out.print("Right )");
            }
        } else if (c == mapWidth - 1) {
            if (!map[r + 1][c - 1].equals("0 ")) {
                System.out.print("Left ");
            }
            if (!map[r + 1][c].equals("0 ")) {
                System.out.print("Forward ");
            }
        } else {
            if (!map[r + 1][c - 1].equals("0 ")) {
                System.out.print("Left ");
            }
            if (!map[r + 1][c].equals("0 ")) {
                System.out.print("Forward ");
            }
            if (!map[r + 1][c + 1].equals("0 ")) {
                System.out.print("Right ");
            }
        }
    }

    public void populator() {
        for (int r = 0; r < mapLength - 1; r++) {
            for (int c = 0; c < mapWidth; c++) {
                if (!map[r][c].equals("0 ")) {

                    if (c > 0 && map[r + 1][c - 1].equals("0 ")) {
                        if (rand.nextBoolean()) {
                            map[r + 1][c - 1] = randRoom();
                        }
                    }

                    if (map[r + 1][c].equals("0 ")) {
                        if (rand.nextBoolean()) {
                            map[r + 1][c] = randRoom();
                        }
                    }

                    if (c < mapWidth - 1 && map[r + 1][c + 1].equals("0 ")) {
                        if (rand.nextBoolean()) { // 50% chance to branch right
                            map[r + 1][c + 1] = randRoom();
                        }
                    }
                }
            }
        }

    }

    public void mapFinal(Player player) {
        mapInitializer();
        populator();
        displayMap();
        mapProgression(player);
    }

    private Room createRoom(String cellValue) {
        String code  = cellValue.replace("*", "").trim();

        switch (code) {
            case "G":
                return new Gold();
            case "C":
                return new Chest();
            case "S":
                return new Shop();
            case "B":
                return new Gamble();
            default:
                return new Room("Unknown Room", "An empty room.");
        }
    }

    public void mapProgression(Player player) {
        Scanner input = new Scanner(System.in);

        int pRow = 0;
        int pCol = mapWidth / 2;

        System.out.println("\n--- BEGIN YOUR DUNGEON RUN ---");

        Room startRoom = createRoom(map[pRow][pCol]);
        System.out.println("\n--- " + startRoom.getName() + " ---");
        System.out.println(startRoom.getDescription());
        startRoom.interact(Player player);
        
        while (pRow < mapLength - 1) {
            int nextRow = pRow + 1;

            boolean hasLeft = (pCol > 0 && !map[nextRow][pCol - 1].equals("0 "));
            boolean hasStraight = !map[nextRow][pCol].equals("0 ");
            boolean hasRight = (pCol < mapWidth - 1 && !map[nextRow][pCol + 1].equals("0 "));

            if (!hasLeft && !hasStraight && !hasRight) {
                System.out.println("No paths forward! Dead end.");
                break;
            }

            System.out.println("\nYou are currently at Row " + pRow + ", Col " + pCol);
            System.out.println("Available Paths:");

            if (hasLeft) {
                System.out.println("  -> Type 'left' to go to: " + map[nextRow][pCol - 1].trim());
            }
            if (hasStraight) {
                System.out.println("  -> Type 'straight' to go to: " + map[nextRow][pCol].trim());
            }
            if (hasRight) {
                System.out.println("  -> Type 'right' to go to: " + map[nextRow][pCol + 1].trim());
            }

            System.out.print("Which way would you like to go? ");
            String move = input.next().toLowerCase();

            boolean movedSuccessfully = false;

            if (move.equals("left") && hasLeft) {
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                pRow = nextRow;
                pCol = pCol - 1;

                map[pRow][pCol] = map[pRow][pCol].trim() + "*";
                movedSuccessfully = true;

            } else if (move.equals("straight") && hasStraight) {
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                pRow = nextRow;

                map[pRow][pCol] = map[pRow][pCol].trim() + "*";
                movedSuccessfully = true;

            } else if (move.equals("right") && hasRight) {
                map[pRow][pCol] = map[pRow][pCol].replace("*", "").trim() + " ";

                pRow = nextRow;
                pCol = pCol + 1;

                map[pRow][pCol] = map[pRow][pCol].trim() + "*";
                movedSuccessfully = true;
            }

            if (movedSuccessfully) {
                System.out.println("You moved " + move + "!");
                displayMap();

                Room currentRoom = createRoom(map[pRow][pCol]);
                System.out.println("\n--- " + currentRoom.getName() + " ---");
                System.out.println(currentRoom.getDescription());
                currentRoom.interact();
            } else {
                System.out.println("Invalid choice or path not available. Try typing 'left', 'straight', or 'right'.");
            }
        }

        System.out.println("\nYou have reached the end of the map! Ready for your boss logic here.");
        input.close();
    }
}