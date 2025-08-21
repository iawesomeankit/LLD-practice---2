import java.util.Scanner;
import models.Player;
import models.Piece;
import services.GameService;
import services.MoveService;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 3, m = 3;
        GameService game = new GameService(n, m);

        // Create players
        Player player1 = new Player("Player 1", Piece.X);
        Player player2 = new Player("Player 2", Piece.O);
        game.addPlayer(player1);
        game.addPlayer(player2);

        int currentPlayerIdx = 0;
        MoveService moveService = new MoveService(game.board, game.players.get(currentPlayerIdx));

        while (true) {
            game.board.printBoard();
            System.out.println(game.players.get(currentPlayerIdx).getName() + "'s turn (" + game.players.get(currentPlayerIdx).getPiece() + ")");
            System.out.print("Enter row (0-" + (n-1) + "): ");
            int row = scanner.nextInt();
            System.out.print("Enter col (0-" + (m-1) + "): ");
            int col = scanner.nextInt();
			System.out.println(row+" "+col+"enntered");

            moveService = new MoveService(game.board, game.players.get(currentPlayerIdx));
            if (!moveService.makeMove(row, col)) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            String status = game.checkGameStatus();
            if (!status.equals("Ongoing")) {
                game.board.printBoard();
                System.out.println(status);
                break;
            }

            currentPlayerIdx = 1 - currentPlayerIdx;
        }
        scanner.close();
    }
}
