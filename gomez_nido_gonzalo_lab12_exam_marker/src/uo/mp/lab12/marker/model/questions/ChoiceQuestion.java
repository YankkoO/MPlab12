package uo.mp.lab12.marker.model.questions;

import uo.mp.lab12.marker.model.Question;
import uo.mp.util.check.ArgumentChecks;

public class ChoiceQuestion extends Question {

	private String rightAnswer;

	/**
	 * 
	 * @param weight
	 * @param rightAnswer
	 * @throws IllegalArgumentException if
	 * 			* weight <= 0
	 * 			* rightAnswer is null or blank
	 */
	public ChoiceQuestion(int number, double weight, String rightAnswer) {
		super( number, weight );
		this.rightAnswer = rightAnswer;
	}

	/**
	 * 
	 * @param answer
	 * @return
	 * @throws IllegalArgumentException if answer is null or blank
	 */
	@Override
	public double mark(String answer) {
		ArgumentChecks.isNotNull(answer);
		
		if(answer.equals(this.rightAnswer)) {
			return getWeight();
		} else {
			return -0.2 * getWeight();
		}
	}

	public String getRightAnswer() {
		return rightAnswer;
	}

	@Override
	public String toString() {
		return "ChoiceQuestion [rightAnswer=" + rightAnswer + ", getWeight()=" + getWeight() + ", getNumber()="
				+ getNumber() + "]";
	}

	

}
