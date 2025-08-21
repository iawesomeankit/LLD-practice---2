package models;


import apis.NodeBackendApi;
import state.ReadyForTransactionState;
import state.State;;

public class ATM {
	private final String atmId;
	private State currentState;

	public ATM(String atmId) {
		this.atmId = atmId;
		this.currentState = new ReadyForTransactionState(this, new NodeBackendApi());
	}

	public String getAtmId() { 
		return atmId;
	}

	public State getCurrentState() {
		return currentState;
	}

	public void setCurrentState(State currentState) {
		this.currentState = currentState;
	}
}
