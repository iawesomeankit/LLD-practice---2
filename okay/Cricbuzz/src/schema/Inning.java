package schema;

public class Inning {
	private String currentOver;
	private String currentRuns;
	private String currentWickets;
	private String currentBall;
	public String getCurrentOver() {
		return currentOver;
	}
	public void setCurrentOver(String currentOver) {
		this.currentOver = currentOver;
	}
	public String getCurrentRuns() {
		return currentRuns;
	}
	public void setCurrentRuns(String currentRuns) {
		this.currentRuns = currentRuns;
	}
	public String getCurrentWickets() {
		return currentWickets;
	}
	public void setCurrentWickets(String currentWickets) {
		this.currentWickets = currentWickets;
	}
	public String getCurrentBall() {
		return currentBall;
	}
	public void setCurrentBall(String currentBall) {
		this.currentBall = currentBall;
	}
}
