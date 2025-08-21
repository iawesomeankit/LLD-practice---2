package models;

public class Card {
	private final long cardNumber;
	private final int pin;
	private final String cardHolderName;
	private final String cardDate;

	public Card(long cardNumber, int pin, String cardHolderName, String cardDate) {
		this.cardNumber = cardNumber;
		this.pin = pin;
		this.cardHolderName = cardHolderName;
		this.cardDate = cardDate;
	}
	
	public long getCardNumber() {
		return cardNumber;
	}

	public int getPin() {
		return pin;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public String getCardDate() {
		return cardDate;
	}

	@Override
	public String toString() {	
		return "Card{" +
				"cardNumber=" + cardNumber +
				", pin=" + pin +
				", cardHolderName='" + cardHolderName + '\'' +
				", cardDate='" + cardDate + '\'' +
				'}';
	}
}
