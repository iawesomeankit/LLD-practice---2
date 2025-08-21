package schema;

public class Match {
	// private final int matchId;
	private Team team1;
	private Team team2;
	private String venue;
	private String date;
	private String time;
	private String status;
	private Inning inning1;
	private Inning inning2;
	private boolean isFirstInning;

	public boolean getIsFirstInning() {
		return isFirstInning;
	}

	public void setIsFirstInning(boolean isFirstInning) {
		this.isFirstInning = isFirstInning;
	}

	public Match(int matchId,Team team1, Team team2, String venue, String date, String time, String status, Inning inning1,
			Inning inning2) {
		// this.matchId = matchId;
		this.team1 = team1;
		this.team2 = team2;
		this.venue = venue;
		this.date = date;
		this.time = time;
		this.status = status;
		this.inning1 = inning1;
		this.inning2 = inning2;
		this.isFirstInning = true;
	}
	
	// public int getMatchId() {
	// 	return matchId;
	// }
	public Team getTeam1() {
		return team1;
	}
	public void setTeam1(Team team1) {
		this.team1 = team1;
	}
	public Team getTeam2() {
		return team2;
	}
	public void setTeam2(Team team2) {
		this.team2 = team2;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Inning getInning1() {
		return inning1;
	}
	public void setInning1(Inning inning1) {
		this.inning1 = inning1;
	}
	public Inning getInning2() {
		return inning2;
	}
	public void setInning2(Inning inning2) {
		this.inning2 = inning2;
	}

	
}
