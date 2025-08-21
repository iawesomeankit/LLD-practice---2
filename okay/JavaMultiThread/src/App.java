public class App {
    public static void main(String[] args) throws Exception {
		world w = new world();
		w.start();
		Ankit a = new Ankit();
		Thread t = new Thread(a);
		t.start();

        System.out.println("Hello, World Ankit!");
		for(int i=0;i<10000;i++){
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().getState());

		}
		return;
    }
}
