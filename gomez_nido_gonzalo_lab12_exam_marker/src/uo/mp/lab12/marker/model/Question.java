package uo.mp.lab12.marker.model;

public abstract class Question {

	private int questionNumber;
	private double weight;

	/**
	 * @param number
	 * @param weight
 	 * @throws IllegalArgumentException if question <= 0
	 * @throws IllegalArgumentException if weight <= 0
	 */
	public Question(int number, double weight) {

		this.questionNumber = number;
		this.weight = weight;
	}

	/**
	 * 
	 * @param answer
	 * @return
	 * @throws IllegalArgumentException
	 */
	public abstract double mark(String answer);

	public double getWeight() {
		return weight;
	}
	
	public int getNumber() {
		return this.questionNumber;
	}

	@Override
	public abstract String toString();
	
}
