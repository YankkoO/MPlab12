package uo.mp.lab12.marker.model.questions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import uo.mp.lab12.marker.model.Question;

/**
 * SCENARIOS:
 * 1- Wrong answer produces 0.0
 * 2- A right answer produces weight
 * 3- A null answer throws IAE
 * 4-//TODO a correct answer near +0.1
 * 5-//TODO a correct answer near -0.1
 * 6-//TODO a wrong answer near +0.1
 * 7-//TODO a wrong answer near -0.1
 */
class ValueQuestionMarkTest {

	/**
	 * GIVEN: A question and a right answer
	 * WHEN: mark() is called
	 * THEN: get full weight
	 */
	@Test
	void testRight() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		double mark = q.mark( "10.0" );
		
		assertEquals(1.0, mark, 0.0001);
	}

	
	/**
	 * GIVEN: A question and a wrong answer
	 * WHEN: mark() is called
	 * THEN: get -0.2 * weight
	 */
	@Test
	void testWrong() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		double mark = q.mark( "20.0" );
		
		assertEquals(0.0, mark, 0.0001);
	}
	
	/**
	 * GIVEN: A null answer is passed as a parameter
	 * WHEN: mark() is called
	 * THEN: IAE is thrown
	 */
	@Test
	void testNull() {
		
		Question q = new ChoiceQuestion(1, 1.0, "A");
		
		assertThrows(IllegalArgumentException.class, () -> q.mark( null ));
	}
	
	/**
	 * GIVEN: A question and a right answer + 0.1
	 * WHEN: mark() is called
	 * THEN: question is marked as correct due to the ± 0.1 threshold.
	 */
	@Test
	void testRightPlus() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		
		assertEquals(1.0, q.mark("10.1"), 0.0001);
	}

	/**
	 * GIVEN: A question and a right answer - 0.1
	 * WHEN: mark() is called
	 * THEN: question is marked as correct due to the ± 0.1 threshold.
	 */
	@Test
	void testRightMinus() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		
		assertEquals(1.0, q.mark("9.9"), 0.0001);
	}
	
	/**
	 * GIVEN: A question and a wrong answer + 0.11
	 * WHEN: mark() is called
	 * THEN: question is marked as wrong due to the ± 0.1 threshold.
	 */
	@Test
	void testWrongPlus() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		
		assertEquals(0.0, q.mark("10.11"), 0.0001);
	}
	
	/**
	 * GIVEN: A question and a wrong answer - 0.11
	 * WHEN: mark() is called
	 * THEN: question is marked as wrong due to the ± 0.1 threshold.
	 */
	@Test
	void testWrongMinus() {
		
		Question q = new ValueQuestion(1, 1.0, 10.0);
		
		assertEquals(0.0, q.mark("9.89"), 0.0001);
	}
}
