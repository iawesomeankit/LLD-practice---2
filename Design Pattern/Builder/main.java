package Builder;

public class main {
    public static void main(String[] args) {
        home ankit = new home.homeBuilder().setWindow(5).setDoor(10).build();
        System.out.println(ankit);
    }
}
