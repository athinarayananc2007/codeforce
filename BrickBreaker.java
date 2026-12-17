import java.util.*;

public class BrickBreaker {

    static int n = 7;
    static char[][] board = new char[n][n];
    static int ballRow = 6;
    static int ballCol = 3;
    static int lives = 5;

    static void initialize() {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0 || j == n - 1)
                    board[i][j] = 'w';
                else if (i == n - 1)
                    board[i][j] = 'g';
                else
                    board[i][j] = ' ';
            }
        }

        for (int i = 2; i <= 3; i++) {
            for (int j = 2; j <= 4; j++) {
                board[i][j] = '1';
            }
        }
    }

    static void display() {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == ballRow && j == ballCol)
                    System.out.print("o ");
                else
                    System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Lives: " + lives);
    }

    static void move(String command) {

        int dx = -1;
        int dy = 0;

        if (command.equalsIgnoreCase("Lt"))
            dy = -1;
        else if (command.equalsIgnoreCase("Rt"))
            dy = 1;

        int r = ballRow;
        int c = ballCol;
        int direction = dy;

        while (r > 1) {

            int nr = r + dx;
            int nc = c + direction;

            if (nc <= 0 || nc >= n - 1) {
                direction = -direction;
                nc = c + direction;
            }

            if (board[nr][nc] >= '1' &&
                board[nr][nc] <= '9') {

                int strength = board[nr][nc] - '0';
                strength--;

                if (strength == 0) {
                    board[nr][nc] = ' ';
                    ballRow = nr;
                    ballCol = nc;
                }

                break;
            }

            r = nr;
            c = nc;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        initialize();

        display();

        System.out.println("Enter commands (St/Lt/Rt):");
        int turns = sc.nextInt();

        for (int i = 0; i < turns; i++) {

            String command = sc.next();

            move(command);

            System.out.println("\nAfter " + command + ":");
            display();
        }

        sc.close();
    }
}