import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// ---------- Food class ----------
class Food {
    private int row;
    private int col;
    private boolean eaten;

    public Food(int row, int col) {
        this.row = row;
        this.col = col;
        this.eaten = false;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }d
    public boolean isEaten() { return eaten; }
    public void eat() { eaten = true; }
}

// ---------- Pacman class ----------
class Pacman {
    private int row;
    private int col;
    private int score;

    public Pacman(int row, int col) {
        this.row = row;
        this.col = col;
        this.score = 0;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getScore() { return score; }

    public void moveTo(int newRow, int newCol) {
        row = newRow;
        col = newCol;
    }

    public void addScore(int points) { score += points; }
}

// ---------- Ghost class ----------
class Ghost {
    private int row;
    private int col;
    private Random random = new Random();

    public Ghost(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    // Ghost picks a random direction and moves if there is no wall
    public void move(GameBoard board) {
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int d = random.nextInt(4);
            int newRow = row + dr[d];
            int newCol = col + dc[d];
            if (!board.isWall(newRow, newCol)) {
                row = newRow;
                col = newCol;
                return;
            }
        }
    }
}

// ---------- GameBoard class ----------
class GameBoard {
    private String[] layout = {
        "###########",
        "#.........#",
        "#.##.#.##.#",
        "#.........#",
        "#.##.#.##.#",
        "#.........#",
        "###########"
    };

    // Composition: Food objects are created by the board and belong to it
    private ArrayList<Food> foods = new ArrayList<>();

    // Aggregation: Pacman and Ghosts are created outside and given to the board
    private Pacman pacman;
    private ArrayList<Ghost> ghosts;

    public GameBoard(Pacman pacman, ArrayList<Ghost> ghosts) {
        this.pacman = pacman;
        this.ghosts = ghosts;

        // put food on every empty '.' spot (except where Pacman starts)
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < layout[r].length(); c++) {
                if (layout[r].charAt(c) == '.' && !(r == pacman.getRow() && c == pacman.getCol())) {
                    foods.add(new Food(r, c));
                }
            }
        }
    }

    public boolean isWall(int row, int col) {
        return layout[row].charAt(col) == '#';
    }

    // If Pacman is standing on food, eat it
    public void checkFood() {
        for (Food f : foods) {
            if (!f.isEaten() && f.getRow() == pacman.getRow() && f.getCol() == pacman.getCol()) {
                f.eat();
                pacman.addScore(10);
            }
        }
    }

    public boolean allFoodEaten() {
        for (Food f : foods) {
            if (!f.isEaten()) return false;
        }
        return true;
    }

    public boolean ghostCaughtPacman() {
        for (Ghost g : ghosts) {
            if (g.getRow() == pacman.getRow() && g.getCol() == pacman.getCol()) {
                return true;
            }
        }
        return false;
    }

    public void print() {
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < layout[r].length(); c++) {
                char symbol = ' ';
                if (isWall(r, c)) {
                    symbol = '#';
                } else {
                    for (Food f : foods) {
                        if (!f.isEaten() && f.getRow() == r && f.getCol() == c) symbol = '.';
                    }
                    for (Ghost g : ghosts) {
                        if (g.getRow() == r && g.getCol() == c) symbol = 'G';
                    }
                    if (pacman.getRow() == r && pacman.getCol() == c) symbol = 'P';
                }
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
        System.out.println("Score: " + pacman.getScore());
    }
}

// ---------- Main game class ----------
public class PacmanGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pacman pacman = new Pacman(1, 1);
        ArrayList<Ghost> ghosts = new ArrayList<>();
        ghosts.add(new Ghost(5, 9));
        ghosts.add(new Ghost(3, 5));

        GameBoard board = new GameBoard(pacman, ghosts);

        System.out.println("PACMAN GAME");
        System.out.println("Move: W = up, S = down, A = left, D = right (then press Enter), Q = quit");

        boolean running = true;
        while (running) {
            board.print();
            System.out.print("Your move: ");
            String move = input.nextLine().toLowerCase();

            int newRow = pacman.getRow();
            int newCol = pacman.getCol();

            if (move.equals("w")) newRow--;
            else if (move.equals("s")) newRow++;
            else if (move.equals("a")) newCol--;
            else if (move.equals("d")) newCol++;
            else if (move.equals("q")) {
                System.out.println("You quit. Bye!");
                break;
            } else {
                System.out.println("Wrong key! Use W, A, S, D or Q.");
                continue;
            }

            // move Pacman only if there is no wall
            if (!board.isWall(newRow, newCol)) {
                pacman.moveTo(newRow, newCol);
                board.checkFood();
            }

            if (board.ghostCaughtPacman()) {
                board.print();
                System.out.println("A ghost got you! GAME OVER. Final score: " + pacman.getScore());
                break;
            }

            // move all ghosts
            for (Ghost g : ghosts) {
                g.move(board);
            }

            if (board.ghostCaughtPacman()) {
                board.print();
                System.out.println("A ghost got you! GAME OVER. Final score: " + pacman.getScore());
                break;
            }

            if (board.allFoodEaten()) {
                board.print();
                System.out.println("You ate all the food! YOU WIN! Final score: " + pacman.getScore());
                break;
            }
        }
        input.close();
    }
}
