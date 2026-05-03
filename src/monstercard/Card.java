package monstercard;

import java.time.LocalDate;

public class Card {
	private String month;
	private String year;
	
	public Card(String number, String ccv, String month, String year) {
		this.month = month;
		this.year = year;
	}
	
	/**
	 * Validates if the card is not expired based on the current date.
	 * 
	 * @return true if the card is still valid (not expired), false otherwise
	 * @requires month and year must be valid numeric strings representing a real date
	 * @ensures \result == true if the card is not expired; false otherwise
	 */
	public boolean validate() {
		int y = Integer.parseInt(year);
		int m = Integer.parseInt(month);
		int cy = LocalDate.now().getYear();
		int cm = LocalDate.now().getMonth().getValue();
		
		return (y > cy || (y == cy && m >= cm));
	}
}
