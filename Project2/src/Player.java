import java.io.Serializable;
import java.util.Scanner;
import java.util.Random;
import java.util.Date;
import java.util.List;
import java.awt.Point;
import java.util.ArrayList;

public class Player extends Entity implements Serializable {

    Scanner input = new Scanner(System.in);
    Random random = new Random(new Date().getTime());

    int newX;
    int newY;
    int startX;
    int startY;
    private int score;
    private int HP;
    private int LongJumpCount;
    private int DestructionCount;
    private int SpawnTrapCount;
    private String LastDirection;
    private String LastTurnAction;

    public Player(int x, int y, String Tag, boolean Destroyable, int score, int HP, int LongJumpCount, int DestructionCount, int SpawnTrapCount) {
        super(Tag, Destroyable);
        this.newX = x;
        this.newY = y;
        this.startX = x;
        this.startY = y;
        this.score = score;
        this.HP = HP;
        this.LongJumpCount = LongJumpCount;
        this.DestructionCount = DestructionCount;
        this.SpawnTrapCount = SpawnTrapCount;
    }

    public String getLastTurnAction() {
        if (LastTurnAction == null) return " ";
        else return LastTurnAction;
    }

    public String getPlayerTag() {
        return Tag;
    }

    public void setLastTurnAction(String lastTurnAction) {
        LastTurnAction = lastTurnAction;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getStartx() {
        return startX;
    }

    public int getStarty() {
        return startY;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getLongJumpCount() {
        return LongJumpCount;
    }

    public void setLongJumpCount(int longJumpCount) {
        LongJumpCount = longJumpCount;
    }

    public int getDestructionCount() {
        return DestructionCount;
    }

    public int getX() {
        return newX;
    }

    public int getY() {
        return newY;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public void setDestructionCount(int destructionCount) {
        DestructionCount = destructionCount;
    }

    public int getSpawnTrapCount() {
        return SpawnTrapCount;
    }

    public void setSpawnTrapCount(int spawnTrapCount) {
        SpawnTrapCount = spawnTrapCount;
    }

    public String getAbilities() {
        return "Destruction: " + getDestructionCount() + " | Long Jump: " + getLongJumpCount() + " | Spawn Trap: " + getSpawnTrapCount();
    }

    //متد مربوط به بخش حرکت بازیکنان بدون استفاده از قابلیت.
    public boolean Move(Object[][] Gametiles, String DirectionKey) {
        int newX = this.newX;
        int newY = this.newY;
        switch (DirectionKey) {
            case "A":
                newX--;
                break;
            case "D":
                newX++;
                break;
            case "W":
                newY--;
                break;
            case "S":
                newY++;
                break;
            default:
                System.err.println("Invalid input!");
                return false;
        }

        if (newX < 0 || newX >= Gametiles[0].length || newY < 0 || newY >= Gametiles.length) {
            System.err.println("Cannot move outside gametiles.");
            return false;
        }

        if (newX == startX && newY == startY) {
            System.err.println("Cannot move to the starting position.");
            return false;
        }

        if (Gametiles[newY][newX] instanceof Wall) {
            System.err.println("There is a wall, Can't move.");
            return false;
        }

        if (Gametiles[newY][newX] instanceof Player) {
            System.err.println("Another player is already on the target tile. Can't move.");
            return false;
        }

        if (Gametiles[newY][newX] instanceof Trap) {
            String trap = ((Trap) Gametiles[newY][newX]).Tag;
            switch (trap) {
                case "MST":
                    HP -= 1;
                    score -= 5;
                    break;
                case "BMB":
                    HP -= 2;
                    score -= 10;
                    break;
                case "TNT":
                    HP -= 3;
                    score -= 15;
                    break;
            }
        }

        if (Gametiles[newY][newX] instanceof Treasure) {
            score += 10;
            ((Treasure) Gametiles[newY][newX]).reSpawn(Gametiles);
            System.out.println(this + " picked up treasure and obtained +10 Scores.");
        }

        if (Gametiles[newY][newX] instanceof Win) {
            System.out.println(this + " win the game by moving to the WIN cell.");
            System.exit(0);
        }

        if (Gametiles[newY][newX] instanceof Spin) {
            ((Spin) Gametiles[newY][newX]).reSpawn(Gametiles);
            if (spinTileEffect(Gametiles)) {
                Gametiles[newY][newX] = null;
                System.out.println("You activated a SPIN tile.");
            }
        }

        if (Gametiles[newY][newX] instanceof Portal) {
            Random random = new Random();
            int outcome = random.nextInt(3);
            boolean moved = false;

            if (newY == 0) {
                Gametiles[this.newY][this.newX] = null;
                switch (outcome) {
                    case 0:
                        if (Gametiles[9][18] == null && !(Gametiles[9][18] instanceof Wall) && !(Gametiles[9][18] instanceof Trap) && !(Gametiles[9][18] instanceof Player)) {
                            Gametiles[9][18] = this;
                            this.newX = 18;
                            this.newY = 9;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 1:
                        if (Gametiles[8][17] == null && !(Gametiles[8][17] instanceof Wall) && !(Gametiles[8][17] instanceof Trap) && !(Gametiles[8][17] instanceof Player)) {
                            Gametiles[8][17] = this;
                            this.newX = 17;
                            this.newY = 8;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 2:
                        if (Gametiles[9][16] == null && !(Gametiles[9][16] instanceof Wall) && !(Gametiles[9][16] instanceof Trap) && !(Gametiles[9][16] instanceof Player)) {
                            Gametiles[9][16] = this;
                            this.newX = 16;
                            this.newY = 9;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                }
            } else if (newY == 9) {
                Gametiles[this.newY][this.newX] = null;
                switch (outcome) {
                    case 0:
                        if (Gametiles[0][1] == null && !(Gametiles[0][1] instanceof Wall) && !(Gametiles[0][1] instanceof Trap) && !(Gametiles[0][1] instanceof Player)) {
                            Gametiles[0][1] = this;
                            this.newX = 1;
                            this.newY = 0;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 1:
                        if (Gametiles[1][2] == null && !(Gametiles[1][2] instanceof Wall) && !(Gametiles[1][2] instanceof Trap) && !(Gametiles[1][2] instanceof Player)) {
                            Gametiles[1][2] = this;
                            this.newX = 2;
                            this.newY = 1;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 2:
                        if (Gametiles[0][3] == null && !(Gametiles[0][3] instanceof Wall) && !(Gametiles[0][3] instanceof Trap) && !(Gametiles[0][3] instanceof Player)) {
                            Gametiles[0][3] = this;
                            this.newX = 3;
                            this.newY = 0;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                }
            }
            if (moved) {
                System.out.println("You have been teleported to [" + this.newY + "][" + this.newX + "].");
                return true;
            }
        }


        Gametiles[this.newY][this.newX] = null;
        Gametiles[newY][newX] = this;
        this.newX = newX;
        this.newY = newY;
        switch (DirectionKey) {
            case "A":
                setLastTurnAction(this + " moved from [" + newY + "][" + (newX + 1) + "] to [" + newY + "][" + newX + "].");
                break;
            case "D":
                setLastTurnAction(this + " moved from [" + newY + "][" + (newX - 1) + "] to [" + newY + "][" + newX + "].");
                break;
            case "W":
                setLastTurnAction(this + " moved from [" + (newY + 1) + "][" + newX + "] to [" + newY + "][" + newX + "].");
                break;
            case "S":
                setLastTurnAction(this + " moved from  [" + (newY - 1) + "][" + newX + "] to [" + newY + "][" + newX + "].");
                break;
        }
        return true;

    }

    //متد برا زمانی که بازیکن با قابلیت حرکت میکند.
    public boolean useAbility(Object[][] GameTiles, String DirectionKey, String AbilityKey) {
        switch (DirectionKey) {
            case "A":
            case "a":
                LastDirection = "A";
                break;
            case "D":
            case "d":
                LastDirection = "D";
                break;
            case "W":
            case "w":
                LastDirection = "W";
                break;
            case "S":
            case "s":
                LastDirection = "S";
                break;
            default:
                System.err.println("Invalid direction!");
                return false;
        }

        switch (AbilityKey) {
            case "D":
            case "d":
                if (DestructionCount > 0) {
                    DestructionCount--;
                    System.out.println(this + " used Destruction ability.");
                    if (destroy(GameTiles)) {
                        return true;
                    }
                } else {
                    System.err.println("You don't have enough Destruction abilities left!");
                }
                break;
            case "J":
            case "j":
                if (LongJumpCount > 0) {
                    LongJumpCount--;
                    System.out.println(this + " used Long Jump ability.");
                    if (LastDirection != null) {
                        if (longJump(GameTiles, LastDirection)) {
                            return true;
                        }
                    }
                } else {
                    System.err.println("You don't have enough Long Jump abilities left!");
                }
                break;
            case "T":
            case "t":
                if (SpawnTrapCount > 0) {
                    SpawnTrapCount--;
                    System.out.println(this + " used Spawn Trap ability.");
                    if (spawnTrap(GameTiles)) {
                        return true;
                    }
                } else {
                    System.err.println("You don't have enough Spawn Trap abilities left!");
                }
                break;
            default:
                System.err.println("Invalid ability key!");
                return false;
        }
        return false;
    }

    // متد مربوط به حرکت بازیکنان با قابلیت پرش بلند.
    private boolean longJump(Object[][] GameTiles, String DirectionKey) {
        int jumpDistance = 2;
        int newX = this.newX;
        int newY = this.newY;

        switch (DirectionKey) {
            case "A":
                newX -= jumpDistance;
                break;
            case "D":
                newX += jumpDistance;
                break;
            case "W":
                newY -= jumpDistance;
                break;
            case "S":
                newY += jumpDistance;
                break;
            default:
                System.err.println("Invalid direction!");
                return false;
        }

        if (newX < 0 || newX >= GameTiles[0].length || newY < 0 || newY >= GameTiles.length) {
            System.err.println("Cannot jump outside gametiles.");
            return false;
        }

        if (newX == startX && newY == startY) {
            System.err.println("Cannot jump to the starting position.");
            return false;
        }

        if (GameTiles[newY][newX] instanceof Wall) {
            System.err.println("There is a wall, Can't jump.");
            return false;
        }

        if (GameTiles[newY][newX] instanceof Player) {
            System.err.println("Another player is already on the target tile. Can't jump.");
            return false;
        }

        if (GameTiles[newY][newX] instanceof Trap) {
            String trap = ((Trap) GameTiles[newY][newX]).Tag;
            switch (trap) {
                case "MST":
                    HP -= 1;
                    score -= 5;
                    break;
                case "BMB":
                    HP -= 2;
                    score -= 10;
                    break;
                case "TNT":
                    HP -= 3;
                    score -= 15;
                    break;
            }
        }

        if (GameTiles[newY][newX] instanceof Treasure) {
            score += 10;
            ((Treasure) GameTiles[newY][newX]).reSpawn(GameTiles);
            System.out.println(this + " picked up treasure and obtained +10 Scores.");
        }

        if (GameTiles[newY][newX] instanceof Win) {
            System.out.println(this + " win the game by moving to the WIN cell.");
            System.exit(0);
        }

        if (GameTiles[newY][newX] instanceof Spin) {
            ((Spin) GameTiles[newY][newX]).reSpawn(GameTiles);
            if (spinTileEffect(GameTiles)) {
                GameTiles[newY][newX] = null;
                System.out.println("You activated a SPIN tile.");
            }
        }

        if (GameTiles[newY][newX] instanceof Portal) {
            Random random = new Random();
            int outcome = random.nextInt(3);
            boolean moved = false;

            if (newY == 0) {
                GameTiles[this.newY][this.newX] = null;
                switch (outcome) {
                    case 0:
                        if (GameTiles[9][18] == null && !(GameTiles[9][18] instanceof Wall) && !(GameTiles[9][18] instanceof Trap) && !(GameTiles[9][18] instanceof Player)) {
                            GameTiles[9][18] = this;
                            this.newX = 18;
                            this.newY = 9;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 1:
                        if (GameTiles[8][17] == null && !(GameTiles[8][17] instanceof Wall) && !(GameTiles[8][17] instanceof Trap) && !(GameTiles[8][17] instanceof Player)) {
                            GameTiles[8][17] = this;
                            this.newX = 17;
                            this.newY = 8;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 2:
                        if (GameTiles[9][16] == null && !(GameTiles[9][16] instanceof Wall) && !(GameTiles[9][16] instanceof Trap) && !(GameTiles[9][16] instanceof Player)) {
                            GameTiles[9][16] = this;
                            this.newX = 16;
                            this.newY = 9;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                }
            } else if (newY == 9) {
                GameTiles[this.newY][this.newX] = null;
                switch (outcome) {
                    case 0:
                        if (GameTiles[0][1] == null && !(GameTiles[0][1] instanceof Wall) && !(GameTiles[0][1] instanceof Trap) && !(GameTiles[0][1] instanceof Player)) {
                            GameTiles[0][1] = this;
                            this.newX = 1;
                            this.newY = 0;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 1:
                        if (GameTiles[1][2] == null && !(GameTiles[1][2] instanceof Wall) && !(GameTiles[1][2] instanceof Trap) && !(GameTiles[1][2] instanceof Player)) {
                            GameTiles[1][2] = this;
                            this.newX = 2;
                            this.newY = 1;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                    case 2:
                        if (GameTiles[0][3] == null && !(GameTiles[0][3] instanceof Wall) && !(GameTiles[0][3] instanceof Trap) && !(GameTiles[0][3] instanceof Player)) {
                            GameTiles[0][3] = this;
                            this.newX = 3;
                            this.newY = 0;
                            moved = true;
                        } else {
                            System.err.println("No available tiles to teleport to. Move cancelled.");
                            return false;
                        }
                        break;
                }
            }
            if (moved) {
                System.out.println("You have been teleported to [" + this.newY + "][" + this.newX + "].");
                return true;
            }
        }


        GameTiles[this.newY][this.newX] = null;
        GameTiles[newY][newX] = this;
        this.newX = newX;
        this.newY = newY;
        switch (DirectionKey) {
            case "A":
                setLastTurnAction(this + " long jumped from [" + newY + "][" + (newX + 2) + "] to [" + newY + "][" + newX + "].");
                break;
            case "D":
                setLastTurnAction(this + " long jumped from [" + newY + "][" + (newX - 2) + "] to [" + newY + "][" + newX + "].");
                break;
            case "W":
                setLastTurnAction(this + " long jumped from [" + (newY + 2) + "][" + newX + "] to [" + newY + "][" + newX + "].");
                break;
            case "S":
                setLastTurnAction(this + " long jumped from [" + (newY - 2) + "][" + newX + "] to [" + newY + "][" + newX + "].");
                break;
            default:
                System.err.println("Invalid direction!");
                return false;
        }
        return true;
    }

    //متد مربوط به حرکت بازیکنان با قابلیت نابودی.
    private boolean destroy(Object[][] GameTiles) {
        int targetX = newX;
        int targetY = newY;
        switch (LastDirection) {
            case "A":
                targetX--;
                break;
            case "D":
                targetX++;
                break;
            case "W":
                targetY--;
                break;
            case "S":
                targetY++;
                break;
        }
        if (targetX < 0 || targetX >= GameTiles[0].length || targetY < 0 || targetY >= GameTiles.length) {
            System.err.println("Cannot destroy outside gametiles.");
            return false;
        }
        if (GameTiles[targetY][targetX] instanceof Wall) {
            String wall = ((Wall) GameTiles[targetY][targetX]).Tag;
            switch (wall) {
                case "BWL":
                    GameTiles[targetY][targetX] = null;
                    System.out.println(this + " destroyed a breakable wall.");
                    moveTo(targetX, targetY, GameTiles);
                    return true;
                case "UWL":
                    System.err.println("This trap is unbreakable.");
            }

        } else if (GameTiles[targetY][targetX] instanceof Trap) {
            String trap = ((Trap) GameTiles[targetY][targetX]).Tag;
            switch (trap) {
                case "MST":
                    GameTiles[targetY][targetX] = null;
                    System.out.println(this + " destroyed a trap.");
                    moveTo(targetX, targetY, GameTiles);
                    return true;
                case "BMB":
                    GameTiles[targetY][targetX] = null;
                    System.out.println(this + " destroyed a trap.");
                    moveTo(targetX, targetY, GameTiles);
                    return true;
                case "TNT":
                    System.err.println("This trap is unbreakable.");
            }
        } else {
            System.err.println("There is nothing to destroy.");
        }
        return false;
    }

    private void moveTo(int newX, int newY, Object[][] GameTiles) {
        GameTiles[this.newY][this.newX] = null;
        this.newX = newX;
        this.newY = newY;
        GameTiles[this.newY][this.newX] = this;
        switch (LastDirection) {
            case "A":
                setLastTurnAction(this + " moved from [" + newY + "][" + (newX + 1) + "] to [" + newY + "][" + newX + "] after destroying.");
                break;
            case "D":
                setLastTurnAction(this + " moved from [" + newY + "][" + (newX - 1) + "] to [" + newY + "][" + newX + "] after destroying.");
                break;
            case "W":
                setLastTurnAction(this + " moved from [" + (newY + 1) + "][" + newX + "] to [" + newY + "][" + newX + "] after destroying.");
                break;
            case "S":
                setLastTurnAction(this + " moved from  [" + (newY - 1) + "][" + newX + "] to [" + newY + "][" + newX + "] after destroying.");
                break;
        }
    }

    //متد مربوط به حرکت بازیکنان با قابلیت تله گذاری.
    private boolean spawnTrap(Object[][] GameTiles) {
        int targetX = newX;
        int targetY = newY;
        switch (LastDirection) {
            case "A":
                targetX--;
                break;
            case "D":
                targetX++;
                break;
            case "W":
                targetY--;
                break;
            case "S":
                targetY++;
                break;
        }

        if (targetX < 0 || targetX >= GameTiles[0].length || targetY < 0 || targetY >= GameTiles.length) {
            System.err.println("Cannot spawn trap outside gametiles.");
            return false;
        }

        if (targetX == startX && targetY == startY) {
            System.err.println("Cannot spawn trap at the starting position.");
            return false;
        }

        if (GameTiles[targetY][targetX] == null) {
            int randomTrap = random.nextInt(3);
            String RandomTrap = null;
            switch (randomTrap) {
                case 0:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "MST", false);
                    RandomTrap = "MST";
                case 1:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "BMB", false);
                    RandomTrap = "BMB";
                case 2:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "TNT", false);
                    RandomTrap = "TNT";
            }
            System.out.println(this + " spawned a " + RandomTrap + " trap.");
            return true;
        } else if (GameTiles[targetY][targetX] instanceof Player) {
            Player opponent = (Player) GameTiles[targetY][targetX];
            int randomTrap = random.nextInt(3);
            String RandomTrap = null;
            switch (randomTrap) {
                case 0:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "MST", false);
                case 1:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "BMB", false);
                case 2:
                    GameTiles[targetY][targetX] = new Trap(targetX, targetY, "TNT", false);
            }
            switch (randomTrap) {
                case 0:
                    opponent.HP -= 1;
                    opponent.score -= 5;
                    RandomTrap = "MST";
                    break;
                case 1:
                    opponent.HP -= 2;
                    opponent.score -= 10;
                    RandomTrap = "BMB";
                    break;
                case 2:
                    opponent.HP -= 3;
                    opponent.score -= 15;
                    RandomTrap = "TNT";
                    break;
            }

            GameTiles[opponent.newY][opponent.newX] = null;
            opponent.newX = opponent.getStartX();
            opponent.newY = opponent.getStartY();
            GameTiles[opponent.newY][opponent.newX] = opponent;
            System.out.println(this + " spawned a " + RandomTrap + " trap on " + opponent + ".");
            return true;
        } else {
            System.err.println("Cannot spawn trap on non-empty tile.");
        }
        return false;
    }

    // متد برای انتخاب یک جایزه رندوم برای spin.
    private boolean spinTileEffect(Object[][] gameTiles) {
        Random random = new Random();
        int outcome = random.nextInt(5) + 1;
        switch (outcome) {
            case 1:
                grantRandomAbility();
                break;
            case 2:
                moveTo(startX, startY, gameTiles);
                System.out.println("You have been returned to the starting position.");
                break;
            case 3:
                returnOpponentToStart(gameTiles);
                break;
            case 4:
                createRandomTNTTraps(gameTiles);
                break;
            case 5:
                destroyRandomTraps(gameTiles);
                break;
        }
        return true;
    }

    // متد برای دادن یک قابلیت رندوم به بازیکن وقتی بازیکن روی spin رفته.
    private void grantRandomAbility() {
        int randomAbility = random.nextInt(3);
        switch (randomAbility) {
            case 0:
                LongJumpCount++;
                System.out.println("You gained a Long Jump ability!");
                break;
            case 1:
                DestructionCount++;
                System.out.println("You gained a Destruction ability!");
                break;
            case 2:
                SpawnTrapCount++;
                System.out.println("You gained a Spawn Trap ability!");
                break;
            default:
                System.err.println("Invalid ability!");
        }
    }

    //متد برای زمانی که یکی از بازیکنان حریف بصورت رندوم به خانه شروعش برگردد.
    private void returnOpponentToStart(Object[][] gameTiles) {
        List<Player> opponentPlayers = getOpponentPlayers(gameTiles);
        if (!opponentPlayers.isEmpty()) {
            Player opponent = opponentPlayers.get(random.nextInt(opponentPlayers.size()));

            gameTiles[opponent.getY()][opponent.getX()] = null;
            opponent.newX = opponent.getStartX();
            opponent.newY = opponent.getStartY();
            gameTiles[opponent.newY][opponent.newX] = opponent;

            System.out.println(opponent + " has been returned to their starting position.");
        }
    }

    //متد برای انتخاب حریف رندوم.
    private List<Player> getOpponentPlayers(Object[][] gameTiles) {
        List<Player> opponents = new ArrayList<>();
        for (int i = 0; i < gameTiles.length; i++) {
            for (int j = 0; j < gameTiles[0].length; j++) {
                if (gameTiles[i][j] instanceof Player) {
                    Player player = (Player) gameTiles[i][j];
                    if (!player.equals(this)) {
                        opponents.add(player);
                    }
                }
            }
        }
        return opponents;
    }

    // متد برای جایگذاری سه تله TNT بصورت رندوم در جدول.
    private void createRandomTNTTraps(Object[][] gameTiles) {
        int trapsCreated = 0;
        while (trapsCreated < 3) {
            int x = random.nextInt(gameTiles[0].length);
            int y = random.nextInt(gameTiles.length);
            if (gameTiles[y][x] == null) {
                gameTiles[y][x] = new Trap(x, y, "TNT", true);
                trapsCreated++;
            }
        }
        System.out.println("3 TNT traps have been randomly created on the map.");
    }

    //متد برای نابود کردن سه تله رندوم در جدول.
    private void destroyRandomTraps(Object[][] gameTiles) {
        int trapsDestroyed = 0;
        Random random = new Random();
        List<Point> trapLocations = new ArrayList<>();

        for (int i = 0; i < gameTiles.length; i++) {
            for (int j = 0; j < gameTiles[0].length; j++) {
                if (gameTiles[i][j] instanceof Trap) {
                    trapLocations.add(new Point(j, i));
                }
            }
        }
        while (trapsDestroyed < 3 && !trapLocations.isEmpty()) {
            int randomIndex = random.nextInt(trapLocations.size());
            Point trapLocation = trapLocations.remove(randomIndex);
            int x = trapLocation.x;
            int y = trapLocation.y;

            gameTiles[y][x] = null;
            trapsDestroyed++;
        }
        System.out.println("3 traps have been randomly destroyed on the map.");
    }

    //متد play برای شناسایی اینکه بازیکن با قابلیت یا بدون قابلیت حرکت کرده.
    public void play(Object[][] Gametiles) {
        while (true) {
            String action = input.nextLine().toUpperCase();

            if (action.equals("Q")) {
                Main.saveGame();
                Main.savePlayer1();
                System.exit(0);
            } else if (action.equals("E")) {
                Main.saveGame();
                Main.savePlayer2();
                System.exit(0);
            } else if (action.equals("L")) {
                Main mainInstance = new Main();
                mainInstance.loadLogs();
            } else if (action.length() == 1) {
                if (Move(Gametiles, action)) {
                    break;
                }
            } else if (action.length() == 2) {
                String directionKey = action.substring(0, 1);
                String abilityKey = action.substring(1);
                if (useAbility(Gametiles, directionKey, abilityKey)) {
                    break;
                }
            } else {
                System.err.println("Invalid input!");
            }
        }
    }
}