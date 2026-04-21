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
 */
class GapQuestionMarkTest {

	/**
	 * GIVEN: A question and a right answer
	 * WHEN: mark() is called
	 * THEN: get full weight
	 */
	@Test
	void testRight() {
		
		Question q = new GapQuestion(1, 1.0, "A");
		double mark = q.mark( "A" );
		
		assertEquals(1.0, mark, 0.0001);
	}

	
	/**
	 * GIVEN: A question and a wrong answer
	 * WHEN: mark() is called
	 * THEN: get 0.0
	 */
	@Test
	void testWrong() {
		
		Question q = new GapQuestion(1, 1.0, "A");
		double mark = q.mark( "X" );
		
		assertEquals(0.00 , mark, 0.0001);
	}
	
	/**
	 * GIVEN: A question and a wrong answer
	 * WHEN: mark() is called
	 * THEN: IAE is thrown
	 */
	@Test
	void testNull() {
		
		Question q = new GapQuestion(1, 1.0, "A");
		
		assertThrows(IllegalArgumentException.class, () -> q.mark( null ));
	}
}
