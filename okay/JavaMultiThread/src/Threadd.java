public class Threadd extends Thread {

	@Override
	public void run(){
		System.out.println("Patel");
		try {
			Thread.sleep(5000);
			System.out.println(Thread.currentThread().getName());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Threadd t1 = new Threadd();
		t1.start();
		System.out.println("ankit");
		t1.join();
		System.out.println(Thread.currentThread().getName());

	}

}
