package models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private List<List<Piece>> board;

    public int size() {
        return board.size();
    }

    public List<Piece> get(int row) {
        return board.get(row);
    }

    public Board(int n, int m) {
		this.board = new ArrayList<>(n);
		for (int i = 0; i < n; i++) {
			List<Piece> row = new ArrayList<>(m);
			for (int j = 0; j < m; j++) {
				row.add(null); // Or some default Piece object
			}
			this.board.add(row);
		}
	}

    public Piece getPiece(int row, int col) {
		System.out.println(row+" "+col);
        if (row >= 0 && row < board.size() && col >= 0 && col < board.get(row).size()) {
            return board.get(row).get(col);
        }
        return null;
    }

    public boolean setPiece(int row, int col, Piece piece) {
		System.out.println("Setting piece at (" + row + ", " + col + ") to " + piece.toString());
		System.out.println("Board size: " + board.size() + "x" + board.get(0).size());
        if (row >= 0 && row < board.size() && col >= 0 && col < board.get(row).size()) {
			System.out.println("Valid board coordinates.");
            board.get(row).set(col, piece);
			return true;
        } else {
            System.out.println("Invalid board coordinates.");
			return false;
        }
    }

    public void printBoard() {
        System.out.println("--- Board ---");
        for (int i = 0; i < board.size(); i++) {
            for (int j = 0; j < board.get(i).size(); j++) {
                Piece piece = board.get(i).get(j);
                if (piece == null) {
                    System.out.print("[ ] ");
                } else {
                    System.out.print("[" + piece.toString() + "] "); 
                }
            }
            System.out.println();
        }
        System.out.println("-------------");
    }


}
