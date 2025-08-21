package APIServices;

public class ICCApiService {
	private int runs;
	private int wickets;
	private int overs;

	public ICCApiService(int runs,int wickets,int overs){
		this.runs = runs;
		this.wickets = wickets;
		this.overs = overs;
	}

	public int getRuns(){
		return runs;
	}

	public int getWickets(){
		return wickets;
	}

	public int getOvers(){
		return overs;
	}

	public void updateData(int runs,int wickets,int overs){
		this.runs = runs;
		this.wickets = wickets;
		this.overs = overs;
	}

}
