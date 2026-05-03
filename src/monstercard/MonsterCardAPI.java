package monstercard;

import java.util.logging.Logger;

public class MonsterCardAPI {
	
	private static Logger LOGGER = Logger.getLogger(MonsterCardAPI.class.getName());

	/**
	 * Checks whether the given card is valid.
	 * 
	 * @param c the card to validate
	 * @requires c != null
	 * @ensures \result == c.validate()
	 * @return true if the card is valid, false otherwise
	 */
	public boolean isValid(Card c) {
		LOGGER.info("A validar cartao " + c);
		return c.validate();
	}

	/**
	 * Charges the given amount from the specified card.
	 * 
	 * @param c the card to charge
	 * @param amount the amount to be charged in euros
	 * @requires c != null && amount >= 0
	 * @ensures the specified amount is charged from the card
	 */
	public void charge(Card c, double amount) {
		LOGGER.info("A cobrar cartao " + c + " " + amount + "euros");
	}

	/**
	 * Blocks the given amount on the specified card.
	 * 
	 * @param c the card to block funds on
	 * @param amount the amount to be blocked in euros
	 * @requires c != null && amount >= 0
	 * @ensures the specified amount is reserved on the card
	 */
	public void block(Card c, double amount) {
		LOGGER.info("A cativar cartao " + c + " " + amount + "euros");
	}
	
}
