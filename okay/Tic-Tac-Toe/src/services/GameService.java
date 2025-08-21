package services;

import java.util.ArrayList;
import java.util.List;

import models.Board;
import models.Player;
import models.Piece;

public class GameService {
	public Board board;
	public List<Player> players;

	public GameService(int n,int m){
		this.board = new Board(n,m);
		this.players = new ArrayList<>();
	}

	public void addPlayer(Player player){
		this.players.add(player);
	}

	// Returns "X wins", "O wins", "Draw", or "Ongoing"
	public String checkGameStatus() {
		int n = board.size();
		int m = n > 0 ? board.get(0).size() : 0;

		// Check rows
		for (int i = 0; i < n; i++) {
			Piece first = board.getPiece(i, 0);
			if (first != null) {
				boolean win = true;
				for (int j = 1; j < m; j++) {
					if (board.getPiece(i, j) != first) {
						win = false;
						break;
					}
				}
				if (win) return first + " wins";
			}
		}

		// Check columns
		for (int j = 0; j < m; j++) {
			Piece first = board.getPiece(0, j);
			if (first != null) {
				boolean win = true;
				for (int i = 1; i < n; i++) {
					if (board.getPiece(i, j) != first) {
						win = false;
						break;
					}
				}
				if (win) return first + " wins";
			}
		}

		// Check main diagonal
		Piece firstDiag = board.getPiece(0, 0);
		if (firstDiag != null) {
			boolean win = true;
			for (int i = 1; i < Math.min(n, m); i++) {
				if (board.getPiece(i, i) != firstDiag) {
					win = false;
					break;
				}
			}
			if (win) return firstDiag + " wins";
		}

		// Check anti-diagonal
		Piece firstAnti = board.getPiece(0, m - 1);
		if (firstAnti != null) {
			boolean win = true;
			for (int i = 1; i < Math.min(n, m); i++) {
				if (board.getPiece(i, m - 1 - i) != firstAnti) {
					win = false;
					break;
				}
			}
			if (win) return firstAnti + " wins";
		}

		// Check for draw or ongoing
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (board.getPiece(i, j) == null) {
					return "Ongoing";
				}
			}
		}
		return "Draw";
	}
}
