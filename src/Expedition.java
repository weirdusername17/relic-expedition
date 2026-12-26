import java.util.Random;
import java.util.Locale;

public class Expedition {
    private Random rd = new Random(System.currentTimeMillis());
    private char[][] map = new char[0][0];
    private int row = -1;
    private int column = -1;
    private int energy = 0;
    private int maxEnergy = 0;
    private int collectedRelics = 0;
    private int requiredRelics = 0;
    private int moves = 0;
    private String status = "NOT_STARTED";

    public Expedition() {
        
    }

    public boolean startNewGame(int rows, int cols){
        if (rows < 5 || rows > 12 || cols < 5 || cols > 12){
            return false;
        }
        map = new char[rows][cols];
        for (int i = 0 ; i < rows ; i++){
            for (int j = 0 ; j < cols ; j++){
                map[i][j] = '.';
            }
        }
        row = 0;
        column = 0;
        map[0][0] = 'S';
        collectedRelics = 0;
        requiredRelics = 3;
        moves = 0;
        maxEnergy = 4 * rows * cols;
        energy = maxEnergy;
        status = "ACTIVE";

        placeRandomTile(rd,'X',1);
        placeRandomTile(rd,'R',3);
        placeRandomTile(rd,'H',3);
        placeRandomTile(rd,'C',1);
        return true;
    }

    private void placeRandomTile(Random rd, char symbol, int count){
        int rows = map.length;
        int cols = map[0].length;
        int placed = 0;

        while (placed < count){
            int placeRow = rd.nextInt(rows);
            int placeCol = rd.nextInt(cols);
            if ((placeRow != 0 || placeCol != 0) && map[placeRow][placeCol] == '.'){
                map[placeRow][placeCol] = symbol;
                placed++;
            }
        }
    }

    public char[][] getMap(){
        if (map.length == 0) {
            return new char[0][0];
        }
        char[][] cpy = new char[map.length][map[0].length];
        for (int i = 0 ; i < cpy.length ; i++){
            System.arraycopy(map[i], 0, cpy[i], 0, map[0].length);
        }
        return cpy;
    }

    public String renderMap(){
        if (status.equals("NOT_STARTED") || map == null || map.length == 0 || map[0].length == 0) return "";

        String out = "";
        for (int i = 0 ; i < map.length ; i++){
            for (int j = 0 ; j < map[0].length ; j++){
                if (i == row && j == column){
                    out += "@";
                } else {
                    out += map[i][j];
                }
                if (j < map[0].length - 1){
                    out += " ";
                }
            }
            if (i < map.length - 1){
                out += "\n";
            }
        }
        return out;
    }
    public String move(String direction) {
        if (!status.equals("ACTIVE")) return "NOT_ACTIVE";

        if (direction == null || !(direction.equals("U") || direction.equals("D") || direction.equals("L") || direction.equals("R"))) {
            return "INVALID_COMMAND";
        }
        int nextRow = row;
        int nextCol = column;
        if (direction.equals("U")) nextRow--;
        else if (direction.equals("D")) nextRow++;
        else if (direction.equals("L")) nextCol--;
        else if (direction.equals("R")) nextCol++;
        if (nextRow < 0 || nextRow >= map.length || nextCol < 0 || nextCol >= map[0].length) {
            return "BLOCKED";
        }
        row = nextRow;
        column = nextCol;
        moves++;
        energy--;
        if (energy <= 0) {
            energy = 0;
            status = "DEFEAT";
            return "DEFEAT";
        }
        char currentTile = map[row][column];
        if (currentTile == 'R') {
            collectedRelics++;
            map[row][column] = '.';
        } else if (currentTile == 'H') {
            energy -= 2;
        } else if (currentTile == 'C') {
            energy += 5;
            if (energy > maxEnergy) {
                energy = maxEnergy;
            }
            map[row][column] = '.';
        }
        if (energy <= 0) {
            energy = 0;
            status = "DEFEAT";
            return "DEFEAT";
        }
        if (currentTile == 'X') {
            if (collectedRelics == requiredRelics) {
                status = "VICTORY";
                return "VICTORY";
            } else {
                status = "ABANDONED";
                return "ABANDONED";
            }
        }
        return "MOVED";
    }
    
    public String execute(String command) {
        if (command == null) return "INVALID_COMMAND";
        command = command.trim().toLowerCase(Locale.ROOT);
        if (command.isEmpty()) {
            return "INVALID_COMMAND";
        }
        if (command.equals("u")) {
            return move("U");
        } else if (command.equals("d")) {
            return move("D");
        } else if (command.equals("l")) {
            return move("L");
        } else if (command.equals("r")) {
            return move("R");
        } else if (command.equals("status")) {
            return getStatus();
        } else if (command.equals("map")) {
            return renderMap();
        } else if (command.equals("help")) {
            return "U D L R status map help quit";
        } else if (command.equals("quit")) {
            if (status.equals("ACTIVE")) {
                status = "ABANDONED";
                return "QUIT";
            }
            return "NOT_ACTIVE";
        }
        return "INVALID_COMMAND";
    }
    public String getStatus(){
        return status;
    }
    public int getRow(){
        return row;
    }
    public int getColumn(){
        return column;
    }
    public int getEnergy(){
        return energy;
    }
    public int getMoves(){
        return moves;
    }
    public int getMaxEnergy(){
        return maxEnergy;
    }
    public int getCollectedRelics(){
        return collectedRelics;
    }
    public int getRequiredRelics(){
        return requiredRelics;
    }
    public int getScore(){
        if (status.equals("NOT_STARTED")) return 0;
        return (100*collectedRelics) + (5*energy);
    }
}