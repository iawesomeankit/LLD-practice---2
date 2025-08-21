public class CounterThread implements Runnable {
	public Counter counter;

	CounterThread(Counter counter){
		this.counter = counter;
	}

	@Override
	public void run(){
		try {
			System.out.println("Transaction started" +Thread.currentThread().getName());
			if(this.counter.withdrawAmount(70)==true){
				System.out.println("WithdrawalTransaction completed for rs: 70 by "+Thread.currentThread().getName());
			}
			else{
				System.out.println("WithdrawalTransaction not completed");
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


}
