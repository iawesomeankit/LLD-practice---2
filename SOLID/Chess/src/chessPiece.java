public class chessPiece {
    String name;
    Color color;
    String steps;

    enum Color {
        WHITE, BLACK
    }

    // Constructor
    public chessPiece(String name, Color color) {
        this.name = name;
        this.color = color;
        this.steps = "";
    }
}
