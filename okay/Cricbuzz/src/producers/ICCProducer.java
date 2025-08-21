package producers;

import java.util.List;

import schema.Match;

import subscribers.subscriber;

public class ICCProducer implements Producer {
	private List<subscriber> subscribers;
	private Match match;

	public ICCProducer(Match match,List<subscriber> subscribers){
		this.match = match;
		this.subscribers = subscribers;
	}

	@Override
	public Match getMatchDetails() {
		// TODO Auto-generated method stub
		return this.match;
	}

	public void subscribe(subscriber s){
		this.subscribers.add(s);
	}

	public void unsubscribe(subscriber s){
		this.subscribers.remove(s);
	}

	public void notifyAllSubscribers(){
		for(subscriber s:this.subscribers){
			s.update(this);
		}
	}

	// public void scoreUpdate(String currentOver,String currentRuns,String currentWickets,String currentBall, boolean isFirstInning){
	// 	this.scoreBoardSubscriber.update(this);
	// }
}
