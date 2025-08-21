public class SyncThread {
	public static void main(String[] args) throws InterruptedException {
		Counter c = new Counter();
		CounterThread ct1 = new CounterThread(c);
		CounterThread ct2 = new CounterThread(c);

		Thread t1 = new Thread(ct1);
		Thread t2 = new Thread(ct2);

		t1.start();
		t2.start();

		t1.join();
		t2.join();

		System.out.println(c.returnCount());

	}
}
