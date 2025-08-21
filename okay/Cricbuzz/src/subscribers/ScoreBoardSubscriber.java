package subscribers;

import producers.Producer;
import schema.Inning;
import schema.Match;

public class ScoreBoardSubscriber {

	public Match match;

	public ScoreBoardSubscriber(Match match){
		this.match = match;
	}

	public void update(Producer producer){
		boolean isFirstInning = producer.getMatchDetails().getIsFirstInning();
		Inning producerInning = (isFirstInning)?producer.getMatchDetails().getInning1():producer.getMatchDetails().getInning2();
		Inning subscriberInning = (isFirstInning)?this.match.getInning1():this.match.getInning2();

		subscriberInning.setCurrentBall(producerInning.getCurrentBall());
		subscriberInning.setCurrentOver(producerInning.getCurrentOver());
		subscriberInning.setCurrentRuns(producerInning.getCurrentRuns());
		subscriberInning.setCurrentWickets(producerInning.getCurrentWickets());
		// Inning inning = (isFirstInning) ? this.match.getInning1():this.match.getInning2();

	}
}
