import java.io.*;
import java.util.Date;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

public class Main implements Gameboard, Serializable {

    Random random = new Random(new Date().getTime());
    String logs = "";
    static boolean darkmode = true;

    static Player Player1;
    static Player Player2;
    static Player Player3;
    static Player Player4;
    Portal Portal1;
    Portal Portal2;
    Win win1;
    Win win2;
    Win win3;
    Win win4;

    public static final String WHITE_BACKGROUND = "\033[0;107m";
    public static final String YELLOW = "\033[0;93m";
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\033[1;90m";
    public static final String RED = "\033[0;91m";
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[34m";
    public static final String PURPLE = "\033[35m";
    public static final String LIGHTBLUE = "\033[36m";
    public static final String DARK_BACKGROUND = "\033[0;100m";
    public static final String DARK_TEXT = "\033[0;30m";

    static int Turn = 1;
    static String choice;
    static Entity[][] Gametiles = new Entity[10][20];

    public static void main(String[] args) {
        Main game = new Main();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println(PURPLE + "1. Two player game?" + RESET);
            System.out.println(PURPLE + "2. four player game?" + RESET);
            System.out.println(PURPLE + "Enter your choice: " + RESET);
            choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    while (true) {
                        System.out.println(LIGHTBLUE + "1. Start a Game?" + RESET);
                        System.out.println(LIGHTBLUE + "2. Load a Game?" + RESET);
                        System.out.println(LIGHTBLUE + "Enter your choice: " + RESET);
                        String Option = scanner.nextLine();
                        switch (Option) {
                            case "1":
                                while (true) {
                                    System.out.println(GREEN + "1. With dark mode?" + RESET);
                                    System.out.println(GREEN + "2. With light mode?" + RESET);
                                    System.out.println(GREEN + "Enter your choice: " + RESET);
                                    String Op = scanner.nextLine();
                                    switch (Op) {
                                        case "1":
                                            darkmode = true;
                                            game.startGame1();
                                            break;
                                        case "2":
                                            darkmode = false;
                                            game.startGame1();
                                            break;
                                        default:
                                            System.err.println("Invalid input!");
                                    }
                                }
                            case "2":
                                game.loadGame();
                                game.loadPlayer1();
                                game.startGame1();
                                 break;
                            default:
                                System.err.println("Invalid input!");
                        }
                    }
                case "2":
                    while (true) {
                        System.out.println(LIGHTBLUE + "1. Start a Game?" + RESET);
                        System.out.println(LIGHTBLUE + "2. Load a Game?" + RESET);
                        System.out.println(LIGHTBLUE + "Enter your choice: " + RESET);
                        String option = scanner.nextLine();
                        switch (option) {
                            case "1":
                                while (true) {
                                    System.out.println(GREEN + "1. With dark mode?" + RESET);
                                    System.out.println(GREEN + "2. With light mode?" + RESET);
                                    System.out.println(GREEN + "Enter your choice: " + RESET);
                                    String Op = scanner.nextLine();
                                    switch (Op) {
                                        case "1":
                                            darkmode = true;
                                            game.startGame2();
                                            break;
                                        case "2":
                                            darkmode = false;
                                            game.startGame2();
                                            break;
                                        default:
                                            System.err.println("Invalid input!");
                                    }
                                }
                            case "2":
                                game.loadGame();
                                game.loadPlayer2();
                                game.startGame2();
                                break;
                            default:
                                System.err.println("Invalid input!");
                        }
                    }
                default:
                    System.err.println("Invalid input!");
            }
        }

    }

    private void startGame1() {
        boolean Gameover = false;
        System.out.print(BLUE + "Game has just Started." + RESET);
        if (Player1 == null || Player2 == null) {
            Player1 = new Player(19, 0, "PL1", false, 0, 5, 6, 3, 3);
            Player2 = new Player(0, 9, "PL2", false, 0, 5, 6, 3, 3);
            Gametiles[0][19] = Player1;
            Gametiles[9][0] = Player2;

            addWallsAndTraps();
            placeRandomEntities();

            Portal1 = new Portal(2, 0, "PRT", false);
            Portal2 = new Portal(17, 9, "PRT", false);
            Gametiles[0][2] = Portal1;
            Gametiles[9][17] = Portal2;

            win1 = new Win(9, 4, "WIN", false);
            win2 = new Win(10, 4, "WIN", false);
            win3 = new Win(9, 5, "WIN", false);
            win4 = new Win(10, 5, "WIN", false);
            Gametiles[4][9] = win1;
            Gametiles[4][10] = win2;
            Gametiles[5][9] = win3;
            Gametiles[5][10] = win4;

        }

        while (!Gameover) {
            if (Turn % 2 == 1) {
                System.out.println(Player2.getLastTurnAction());
                logs += Player2.getLastTurnAction() + "\n";
                saveLogs();
                print(Player1);
                Player1.play(Gametiles);
                Turn++;
            } else if (Turn % 2 == 0) {
                System.out.println(Player1.getLastTurnAction());
                logs += Player1.getLastTurnAction() + "\n";
                saveLogs();
                print(Player2);
                Player2.play(Gametiles);
                Turn++;
            }
            if (Player1.getHP() <= 0 || Player2.getHP() <= 0 || Player1.getScore() >= 100 || Player2.getScore() >= 100) {
                Gameover = true;
                if (Player1.getHP() <= 0) {
                    System.out.println("PL1 died. PL2 Victory.");
                    System.exit(0);
                } else if (Player1.getScore() >= 100) {
                    System.out.println("PL1 reached +100 scores. PL1 Victory");
                    System.exit(0);
                }
                if (Player2.getHP() <= 0) {
                    System.out.println("PL2 died. PL1 Victory.");
                    System.exit(0);
                } else if (Player2.getScore() >= 100) {
                    System.out.println("PL2 reached +100 scores. PL2 Victory");
                    System.exit(0);
                }
            }
            saveGame();
            savePlayer1();
        }
    }

    private void startGame2() {
        boolean Gameover = false;
        System.out.print(BLUE + "Game has just Started." + RESET);
        if (Player1 == null || Player2 == null || Player3 == null || Player4 == null) {
            Player1 = new Player(19, 0, "PL1", false, 0, 5, 6, 3, 3);
            Player2 = new Player(0, 9, "PL2", false, 0, 5, 6, 3, 3);
            Player3 = new Player(0, 0, "PL3", false, 0, 5, 6, 3, 3);
            Player4 = new Player(19, 9, "PL4", false, 0, 5, 6, 3, 3);
            Gametiles[0][19] = Player1;
            Gametiles[9][0] = Player2;
            Gametiles[0][0] = Player3;
            Gametiles[9][19] = Player4;

            addWallsAndTraps();
            placeRandomEntities();

            Portal1 = new Portal(2, 0, "PRT", false);
            Portal2 = new Portal(17, 9, "PRT", false);
            Gametiles[0][2] = Portal1;
            Gametiles[9][17] = Portal2;

            win1 = new Win(9, 4, "WIN", false);
            win2 = new Win(10, 4, "WIN", false);
            win3 = new Win(9, 5, "WIN", false);
            win4 = new Win(10, 5, "WIN", false);
            Gametiles[4][9] = win1;
            Gametiles[4][10] = win2;
            Gametiles[5][9] = win3;
            Gametiles[5][10] = win4;

        }

        // شرط های باخت و برد بازیکنان.
        while (!Gameover) {

            if (Turn % 4 == 1) {
                if (Gametiles[Player1.getY()][Player1.getX()] != null) {
                    System.out.println(Player4.getLastTurnAction());
                    logs += Player4.getLastTurnAction() + "\n";
                    saveLogs();
                    print(Player1);
                    Player1.play(Gametiles);
                    if (Player1.getHP() <= 0) {
                        Gametiles[Player1.getY()][Player1.getX()] = null;
                    }
                }
                Turn++;
            } else if (Turn % 4 == 2) {
                if (Gametiles[Player2.getY()][Player2.getX()] != null) {
                    System.out.println(Player1.getLastTurnAction());
                    logs += Player1.getLastTurnAction() + "\n";
                    saveLogs();
                    print(Player2);
                    Player2.play(Gametiles);
                    if (Player2.getHP() <= 0) {
                        Gametiles[Player2.getY()][Player2.getX()] = null;
                    }
                }
                Turn++;
            }
            if (Turn % 4 == 3) {
                if (Gametiles[Player3.getY()][Player3.getX()] != null) {
                    System.out.println(Player2.getLastTurnAction());
                    logs += Player2.getLastTurnAction() + "\n";
                    saveLogs();
                    print(Player3);
                    Player3.play(Gametiles);
                    if (Player3.getHP() <= 0) {
                        Gametiles[Player3.getY()][Player3.getX()] = null;
                    }
                }
                Turn++;
            } else if (Turn % 4 == 0) {
                if (Gametiles[Player4.getY()][Player4.getX()] != null) {
                    System.out.println(Player3.getLastTurnAction());
                    logs += Player3.getLastTurnAction() + "\n";
                    saveLogs();
                    print(Player4);
                    Player4.play(Gametiles);
                    if (Player4.getHP() <= 0) {
                        Gametiles[Player4.getY()][Player4.getX()] = null;
                    }
                }
                Turn++;
            }

            if (Gametiles[Player2.getY()][Player2.getX()] == null && Gametiles[Player3.getY()][Player3.getX()] == null && Gametiles[Player4.getY()][Player4.getX()] == null) {
                Gameover = true;
                System.out.println("PL1 Victory.");
                System.exit(0);
            }
            if (Gametiles[Player1.getY()][Player1.getX()] == null && Gametiles[Player3.getY()][Player3.getX()] == null && Gametiles[Player4.getY()][Player4.getX()] == null) {
                Gameover = true;
                System.out.println("PL2 Victory.");
                System.exit(0);
            }
            if (Gametiles[Player2.getY()][Player2.getX()] == null && Gametiles[Player1.getY()][Player1.getX()] == null && Gametiles[Player4.getY()][Player4.getX()] == null) {
                Gameover = true;
                System.out.println("PL3 Victory.");
                System.exit(0);
            }
            if (Gametiles[Player1.getY()][Player1.getX()] == null && Gametiles[Player3.getY()][Player3.getX()] == null && Gametiles[Player2.getY()][Player2.getX()] == null) {
                Gameover = true;
                System.out.println("PL4 Victory.");
                System.exit(0);
            }
            if (Player1.getScore() >= 100) {
                System.out.println("PL1 reached +100 scores. PL1 Victory");
                break;
            }
            if (Player2.getScore() >= 100) {
                System.out.println("PL2 reached +100 scores. PL2 Victory");
                break;
            }
            if (Player3.getScore() >= 100) {
                System.out.println("PL3 reached +100 scores. PL3 Victory");
                break;
            }
            if (Player4.getScore() >= 100) {
                System.out.println("PL4 reached +100 scores. PL4 Victory");
                break;
            }

            saveGame();
            savePlayer2();
        }
    }

    //قرار دادن تله ها و دیوار ها بصورت رندوم در جدول.
    private void addWallsAndTraps() {
        int wallSpaces = 40;
        int trapSpaces = 50;

        while (wallSpaces > 0 || trapSpaces > 0) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(20);
            if (Gametiles[randomx][randomy] == null) {
                if (wallSpaces > 0) {
                    Gametiles[randomx][randomy] = getRandomWall(randomx, randomy);
                    wallSpaces--;
                } else if (trapSpaces > 0) {
                    Gametiles[randomx][randomy] = getRandomTrap(randomx, randomy);
                    trapSpaces--;
                }
            }
        }
    }

    private void placeRandomEntities() {
        while (true) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(20);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Treasure(randomx, randomy, "TSR", false);
                break;
            }
        }
        while (true) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(20);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Spin(randomx, randomy, "SPN", false);
                break;
            }
        }
    }

    // گرفتن دیوار های رندوم در جدول.
    private Entity getRandomWall(int x, int y) {
        int randomWall = random.nextInt(2);
        switch (randomWall) {
            case 0:
                return new Wall(x, y, "BWL", true);
            case 1:
                return new Wall(x, y, "UWL", true);
            default:
                return null;
        }
    }

    // گرفتن تله های رندوم در جدول.
    private Entity getRandomTrap(int x, int y) {
        int randomTrap = random.nextInt(3);
        switch (randomTrap) {
            case 0:
                return new Trap(x, y, "MST", true);
            case 1:
                return new Trap(x, y, "BMB", true);
            case 2:
                return new Trap(x, y, "TNT", true);
            default:
                return null;
        }
    }

    //بخش مربوط به جدول و توضیحات نوشته های زیر جدول.
    @Override
    public void print(Player player) {
        int playerX = player.getX();
        int playerY = player.getY();

        System.out.println("╔═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╗");
        for (int i = 0; i < Gametiles.length; i++) {
            System.out.print("║");
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (darkmode == true) {
                    if (Math.abs(i - playerY) <= 4 && Math.abs(j - playerX) <= 4) {
                        if (Gametiles[i][j] == null) {
                            System.out.print("     ║");
                        } else {
                            String tag = Gametiles[i][j].getClass().getSimpleName();
                            switch (tag) {
                                case "Player":
                                    System.out.print(" " + WHITE_BACKGROUND + BLACK + ((Player) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Treasure":
                                    System.out.print(" " + GREEN + ((Treasure) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Win":
                                    System.out.print(" " + LIGHTBLUE + ((Win) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Spin":
                                    System.out.print(" " + BLUE + ((Spin) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Portal":
                                    System.out.print(" " + PURPLE + ((Portal) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Wall":
                                    System.out.print(" " + YELLOW + ((Wall) Gametiles[i][j]) + RESET + " ║");
                                    break;
                                case "Trap":
                                    System.out.print(" " + RED + ((Trap) Gametiles[i][j]) + RESET + " ║");
                                    break;
                            }
                        }
                    } else {
                        System.out.print(" " + DARK_BACKGROUND + DARK_TEXT + "???" + RESET + " ║");
                    }
                } else if (darkmode == false) {
                    if (Gametiles[i][j] == null) {
                        System.out.print("     ║");
                    } else {
                        String tag = Gametiles[i][j].getClass().getSimpleName();
                        switch (tag) {
                            case "Player":
                                System.out.print(" " + WHITE_BACKGROUND + BLACK + ((Player) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Treasure":
                                System.out.print(" " + GREEN + ((Treasure) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Win":
                                System.out.print(" " + LIGHTBLUE + ((Win) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Spin":
                                System.out.print(" " + BLUE + ((Spin) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Portal":
                                System.out.print(" " + PURPLE + ((Portal) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Wall":
                                System.out.print(" " + YELLOW + ((Wall) Gametiles[i][j]) + RESET + " ║");
                                break;
                            case "Trap":
                                System.out.print(" " + RED + ((Trap) Gametiles[i][j]) + RESET + " ║");
                                break;
                        }
                    }
                }
            }
            System.out.println();
            if (i < Gametiles.length - 1) {
                System.out.println("╠═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╣═════╣═════╣═════╣═════╣═════╣═════╣═════╣═════╣═════╣═════╣");
            }
        }
        System.out.println("╚═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╝");

        if (Objects.equals(choice, "2")) {
            System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore() + " | " + "PL3" + " Score: " + Player3.getScore() + " | " + "PL4" + " Score: " + Player4.getScore());
            System.out.println("PL1" + " HP: " + Player1.getHP() + " | " + "PL2" + " HP: " + Player2.getHP() + " | " + "PL3" + " HP: " + Player3.getHP() + " | " + "PL4" + " HP: " + Player4.getHP());
            System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities() + "\nPL3" + " Abilities -> " + Player3.getAbilities() + "\nPL4" + " Abilities -> " + Player4.getAbilities());
            System.out.println("------------- Turn: " + Turn + " " + player + "'s Turn , Choose an action -------------");
            System.out.println("W. Move Up - A. Move Left - S. Move Down - D. Move Right - D. Destruction - J. Long Jump - T. Spawn Trap");
            System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., DT)");
            System.out.println("Enter E. Save and Quit 4 player game.");
            System.out.println("Enter L. View Logs.");
        } else if (Objects.equals(choice, "1")) {
            System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore());
            System.out.println("PL1" + " HP: " + Player1.getHP() + " | " + "PL2" + " HP: " + Player2.getHP());
            System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities());
            System.out.println("------------- Turn: " + Turn + " " + player + "'s Turn , Choose an action -------------");
            System.out.println("W. Move Up - A. Move Left - S. Move Down - D. Move Right - D. Destruction - J. Long Jump - T. Spawn Trap");
            System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., DT)");
            System.out.println("Enter Q. Save and Quit 2 player game.");
            System.out.println("Enter L. View Logs.");
        }
    }

    //این بخش مربوط به قسمت سیو و لود کردن بازی است که بازیکنان را جدا جدا ذخیره میکند.
    static void savePlayer1() {
        try {
            File myFile = new File("Player.txt");
            FileWriter myFileWriter = new FileWriter(myFile);
            if (myFile.exists()) {

                myFileWriter.write(Player1.getX() + "\n" + Player1.getY() + "\n" + Player1.getScore() + "\n" + Player1.getHP() + "\n" + Player1.getLongJumpCount() + "\n" + Player1.getDestructionCount() + "\n" + Player1.getSpawnTrapCount() + "\n");

                myFileWriter.write(Player2.getX() + "\n" + Player2.getY() + "\n" + Player2.getScore() + "\n" + Player2.getHP() + "\n" + Player2.getLongJumpCount() + "\n" + Player2.getDestructionCount() + "\n" + Player2.getSpawnTrapCount() + "\n" + Turn + "\n");

                myFileWriter.close();
            } else {
                myFile.createNewFile();
                savePlayer1();
                myFileWriter.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    static void savePlayer2() {
        try {
            File myFile = new File("Player.txt");
            FileWriter myFileWriter = new FileWriter(myFile);
            if (myFile.exists()) {

                myFileWriter.write(Player1.getX() + "\n" + Player1.getY() + "\n" + Player1.getScore() + "\n" + Player1.getHP() + "\n" + Player1.getLongJumpCount() + "\n" + Player1.getDestructionCount() + "\n" + Player1.getSpawnTrapCount() + "\n");

                myFileWriter.write(Player2.getX() + "\n" + Player2.getY() + "\n" + Player2.getScore() + "\n" + Player2.getHP() + "\n" + Player2.getLongJumpCount() + "\n" + Player2.getDestructionCount() + "\n" + Player2.getSpawnTrapCount() + "\n");

                myFileWriter.write(Player3.getX() + "\n" + Player3.getY() + "\n" + Player3.getScore() + "\n" + Player3.getHP() + "\n" + Player3.getLongJumpCount() + "\n" + Player3.getDestructionCount() + "\n" + Player3.getSpawnTrapCount() + "\n");

                myFileWriter.write(Player4.getX() + "\n" + Player4.getY() + "\n" + Player4.getScore() + "\n" + Player4.getHP() + "\n" + Player4.getLongJumpCount() + "\n" + Player4.getDestructionCount() + "\n" + Player4.getSpawnTrapCount() + "\n" + Turn + "\n");
                myFileWriter.close();
            } else {
                myFile.createNewFile();
                savePlayer2();
                myFileWriter.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    // این بخش صفحه بازی و محتویات داخل ان را ذخیره میکند.
    static void saveGame() {
        try {
            File myFile = new File("GameBoard.txt");
            FileWriter myFileWriter = new FileWriter(myFile);
            if (myFile.exists()) {
                for (int i = 0; i < 20; i++) {
                    for (int j = 0; j < 10; j++) {
                        if (Gametiles[j][i] == null)
                            myFileWriter.write("null" + "\n");
                        else
                            myFileWriter.write(Gametiles[j][i].toString() + "\n");
                    }
                }
                myFileWriter.close();
            } else {
                myFile.createNewFile();
                saveGame();
                myFileWriter.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public void loadPlayer1() {
        try {
            File myFile = new File("Player.txt");
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                while (myFileReader.hasNextLine()) {
                    int x1 = Integer.parseInt(myFileReader.nextLine());
                    int y1 = Integer.parseInt(myFileReader.nextLine());
                    int score1 = Integer.parseInt(myFileReader.nextLine());
                    int hp1 = Integer.parseInt(myFileReader.nextLine());
                    int l1 = Integer.parseInt(myFileReader.nextLine());
                    int d1 = Integer.parseInt(myFileReader.nextLine());
                    int s1 = Integer.parseInt(myFileReader.nextLine());
                    Player1 = new Player(x1, y1, "PL1", false, score1, hp1, l1, d1, s1);
                    Gametiles[y1][x1] = Player1;

                    int x2 = Integer.parseInt(myFileReader.nextLine());
                    int y2 = Integer.parseInt(myFileReader.nextLine());
                    int score2 = Integer.parseInt(myFileReader.nextLine());
                    int hp2 = Integer.parseInt(myFileReader.nextLine());
                    int l2 = Integer.parseInt(myFileReader.nextLine());
                    int d2 = Integer.parseInt(myFileReader.nextLine());
                    int s2 = Integer.parseInt(myFileReader.nextLine());
                    Player2 = new Player(x2, y2, "PL2", false, score2, hp2, l2, d2, s2);
                    Gametiles[y2][x2] = Player2;

                    Turn = Integer.parseInt(myFileReader.nextLine());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public void loadPlayer2() {
        try {
            File myFile = new File("Player.txt");
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                while (myFileReader.hasNextLine()) {
                    int x1 = Integer.parseInt(myFileReader.nextLine());
                    int y1 = Integer.parseInt(myFileReader.nextLine());
                    int score1 = Integer.parseInt(myFileReader.nextLine());
                    int hp1 = Integer.parseInt(myFileReader.nextLine());
                    int l1 = Integer.parseInt(myFileReader.nextLine());
                    int d1 = Integer.parseInt(myFileReader.nextLine());
                    int s1 = Integer.parseInt(myFileReader.nextLine());
                    Player1 = new Player(x1, y1, "PL1", false, score1, hp1, l1, d1, s1);
                    Gametiles[y1][x1] = Player1;

                    int x2 = Integer.parseInt(myFileReader.nextLine());
                    int y2 = Integer.parseInt(myFileReader.nextLine());
                    int score2 = Integer.parseInt(myFileReader.nextLine());
                    int hp2 = Integer.parseInt(myFileReader.nextLine());
                    int l2 = Integer.parseInt(myFileReader.nextLine());
                    int d2 = Integer.parseInt(myFileReader.nextLine());
                    int s2 = Integer.parseInt(myFileReader.nextLine());
                    Player2 = new Player(x2, y2, "PL2", false, score2, hp2, l2, d2, s2);
                    Gametiles[y2][x2] = Player2;

                    int x3 = Integer.parseInt(myFileReader.nextLine());
                    int y3 = Integer.parseInt(myFileReader.nextLine());
                    int score3 = Integer.parseInt(myFileReader.nextLine());
                    int hp3 = Integer.parseInt(myFileReader.nextLine());
                    int l3 = Integer.parseInt(myFileReader.nextLine());
                    int d3 = Integer.parseInt(myFileReader.nextLine());
                    int s3 = Integer.parseInt(myFileReader.nextLine());
                    Player3 = new Player(x3, y3, "PL3", false, score3, hp3, l3, d3, s3);
                    Gametiles[y3][x3] = Player3;

                    int x4 = Integer.parseInt(myFileReader.nextLine());
                    int y4 = Integer.parseInt(myFileReader.nextLine());
                    int score4 = Integer.parseInt(myFileReader.nextLine());
                    int hp4 = Integer.parseInt(myFileReader.nextLine());
                    int l4 = Integer.parseInt(myFileReader.nextLine());
                    int d4 = Integer.parseInt(myFileReader.nextLine());
                    int s4 = Integer.parseInt(myFileReader.nextLine());
                    Player4 = new Player(x4, y4, "PL4", false, score4, hp4, l4, d4, s4);
                    Gametiles[y4][x4] = Player4;
                    Turn = Integer.parseInt(myFileReader.nextLine());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public void loadGame() {
        try {
            File myFile = new File("GameBoard.txt");

            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 20; j++) {
                        String tag = myFileReader.nextLine();
                        switch (tag) {
                            case "BMB":
                                Gametiles[i][j] = new Trap(i, j, "BMB", true);
                                break;
                            case "TNT":
                                Gametiles[i][j] = new Trap(i, j, "TNT", false);
                                break;
                            case "MST":
                                Gametiles[i][j] = new Trap(i, j, "MST", true);
                                break;
                            case "BWL":
                                Gametiles[i][j] = new Wall(i, j, "BWL", true);
                                break;
                            case "UWL":
                                Gametiles[i][j] = new Wall(i, j, "UWL", false);
                                break;
                            case "TSR":
                                Gametiles[i][j] = new Treasure(i, j, "TSR", false);
                                break;
                            case "WIN":
                                Gametiles[i][j] = new Win(i, j, "WIN", false);
                                break;
                            case "SPN":
                                Gametiles[i][j] = new Spin(i, j, "SPN", false);
                                break;
                            case "PRT":
                                Gametiles[i][j] = new Portal(i, j, "PRT", false);
                                break;
                            default:
                                Gametiles[i][j] = null;
                        }
                    }
                }
                myFileReader.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    //این متد مربوط به بخش لاگ میباشد که با وارد کردن گزینه L حرکات بازیکنان نمایش داده میشود.
    public void saveLogs() {
        try {
            File myFile = new File("log.txt");
            FileWriter myFileWriter = new FileWriter(myFile);
            myFileWriter.write(logs);
            myFileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    public void loadLogs() {
        try {
            File myFile = new File("log.txt");
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                while (myFileReader.hasNextLine()) {
                    String logs = myFileReader.nextLine();
                    System.out.println(logs);
                }
                myFileReader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }
}
