package uo.mp.lab12.marker.model.questions;

import uo.mp.lab12.marker.model.Question;
import uo.mp.util.check.ArgumentChecks;

public class ValueQuestion extends Question {

	private Double rightAnswer;

	/**
	 * 
	 * @param weight
	 * @param rightAnswer
	 * @throws IllegalArgumentException if
	 * 			* weight <= 0 
	 */
	public ValueQuestion(int number, Double weight, Double rightAnswer) {
		super( number, weight );
		this.rightAnswer = rightAnswer;
	}

	/**
	 * 
	 * @param answer
	 * @return
	 * @throws IllegalArgumentException if answer is 
	 * 		- null or blank
	 * 		- invalid number format
	 */
	@Override
	public double mark(String answer) {
		ArgumentChecks.isNotNull(answer);
		return isInRange(getRightAnswer(), toDouble(answer), 0.1) ? getWeight() : 0.0;
	}

	private double toDouble(String answer) {
		try {
			return Double.parseDouble( answer );			
		} catch(NumberFormatException nfe) {
			throw new IllegalArgumentException(nfe);
		}
	}

	private boolean isInRange(double rightValue, double anwsValue,
			double delta) {
		return rightValue - delta <= anwsValue
				&& anwsValue <= rightValue + delta;
	}

	public double getRightAnswer() {
		return rightAnswer;
	}

	@Override
	public String toString() {
		return "ValueQuestion [rightAnswer=" + rightAnswer + ", getWeight()=" + getWeight() + ", getNumber()="
				+ getNumber() + "]";
	}
	
	

}
