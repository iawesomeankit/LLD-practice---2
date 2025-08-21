import Controllers.createTodos;
import DTO.RequestDTO;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
		createTodos todo = new createTodos();
		todo.createTodo(new RequestDTO("https://hive.smartinterviews.in/contests/smart-interviews-primary/problem-analytics"));
		
    }
}
