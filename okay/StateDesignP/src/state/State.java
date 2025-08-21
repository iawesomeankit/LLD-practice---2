package state;

import javax.smartcardio.Card;

public interface State {
	int initTransition();
	boolean readCardDetailsAndPin(Card card, int pin);
	int dispenseCash(int transactionId);
	void ejectCard();
	boolean readCashWithdrawDetails(int transactionId, int amount);

	ATMState getATMState();
}
