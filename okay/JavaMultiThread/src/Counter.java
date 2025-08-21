public class Counter {
	int count=100;

	public synchronized boolean withdrawAmount(int amount) throws InterruptedException{
		Thread.sleep(5000);
		if(count<amount){
			System.out.println("Insufficient Balance");
			return false;
		}
		count=count-amount;
		return true;
	}

	public int returnCount(){
		return count;
	}
}
