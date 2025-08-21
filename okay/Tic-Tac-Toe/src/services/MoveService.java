package services;

import models.Board;
import models.Player;

public class MoveService {
	private Board board;
	private Player player;

	public MoveService(Board board, Player player) {
		this.board = board;
		this.player = player;
	}

	// Attempts to make a move at (row, col) with the player's piece
	public boolean makeMove(int row, int col) {
		// if (isValidMove(row, col)) {
		System.out.println("entered");
		return board.setPiece(row, col, player.getPiece());
			// return true;
		// }
		// return false;
	}

	// Checks if the move is valid (cell is empty and within bounds)
	public boolean isValidMove(int row, int col) {
		if (row < 0 || row >= board.size() || col < 0 || col >= board.get(row).size()) {
			return false;
		}
		return board.getPiece(row, col) == null;
	}

	// Checks if there are any moves left
	public boolean hasAvailableMoves() {
		for (int i = 0; i < board.size(); i++) {
			for (int j = 0; j < board.get(i).size(); j++) {
				if (board.getPiece(i, j) == null) {
					return true;
				}
			}
		}
		return false;
	}

}
