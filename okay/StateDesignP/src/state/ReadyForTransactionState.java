package state;

import javax.smartcardio.Card;

import apis.APIBackendApi;
import models.ATM;

public class ReadyForTransactionState implements State {
	private ATM atm;
	private APIBackendApi apiBackend;

	public ReadyForTransactionState(ATM atm, APIBackendApi apiBackend) {
		this.atm = atm;
		this.apiBackend = apiBackend;
	}

	@Override
	public int initTransition() {
		int transactionId = apiBackend.createTransaction(atm.getAtmId());
		this.atm.setCurrentState(new CardReadyState(atm, apiBackend));
		return transactionId;
	}

	@Override
	public boolean readCardDetailsAndPin(Card card, int pin) {
		throw new UnsupportedOperationException("Cannot read card details and PIN in ReadyForTransaction state");
	}

	@Override
	public int dispenseCash(int transactionId) {
		throw new UnsupportedOperationException("Cannot dispense cash in ReadyForTransaction state");
	}

	@Override
	public void ejectCard() {
		throw new UnsupportedOperationException("Cannot eject card in ReadyForTransaction state");
		// No action needed, card is not inserted yet
	}

	@Override
	public boolean readCashWithdrawDetails(int transactionId, int amount) {
		throw new UnsupportedOperationException("Cannot read cash withdraw details in ReadyForTransaction state");
	}

	@Override
	public ATMState getATMState() {
		return ATMState.READY_FOR_TRANSACTION;
	}

}
