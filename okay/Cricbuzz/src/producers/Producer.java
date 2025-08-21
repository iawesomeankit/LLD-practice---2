package producers;

import schema.Match;
import subscribers.subscriber;

public interface Producer {
	public Match getMatchDetails();
	public void subscribe(subscriber subscriber);
	public void unsubscribe(subscriber subscriber);
	public void notifyAllSubscribers();
}
