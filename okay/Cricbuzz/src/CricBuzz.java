import APIServices.ICCApiService;

public class CricBuzz {

	private ICCApiService iccApiService;

	public CricBuzz(){
		this.iccApiService = new ICCApiService(0, 0, 0);
	}

	public void updateScore(int runs,int wickets,int overs){
		while(true){
			this.iccApiService.updateData(runs+1, wickets+1, overs+1);
			System.out.println("runs"+runs+" "+"wickets"+wickets+" "+"overs"+overs);
		}

	}

}
