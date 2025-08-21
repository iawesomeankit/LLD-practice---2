package state;

import javax.smartcardio.Card;

import apis.APIBackendApi;
import models.ATM;

public class CardReadyState implements State {
	private final ATM atm;
	private final APIBackendApi apiBackendApi;

	public CardReadyState(ATM atm, APIBackendApi apiBackendApi) {
		this.atm = atm;
		this.apiBackendApi = apiBackendApi;
	}

	@Override
	public int initTransition() {
		// return apiBackendApi.createTransaction(atm.getAtmId());
		throw new UnsupportedOperationException("Cannot initiate transition in CardReady state");
	}

	@Override
	public boolean readCardDetailsAndPin(Card card, int pin) {
		// Logic to read card details and PIN
		return true; // Assume success for simplicity
	}

	@Override
	public int dispenseCash(int transactionId) {
		// Logic to dispense cash
		throw new UnsupportedOperationException("Cannot dispense cash in CardReady state");
	}

	@Override
	public void ejectCard() {
		// Logic to eject card
		throw new UnsupportedOperationException("Cannot eject card in CardReady state");
	}

	@Override
	public boolean readCashWithdrawDetails(int transactionId, int amount) {
		// Logic to read cash withdrawal details
		throw new UnsupportedOperationException("Cannot read cash withdraw details in CardReady state");
	}

	@Override
	public ATMState getATMState() {
		return ATMState.READ_CARD_DETAILS_AND_PIN;
	}

}
