package uo.mp.lab12.marker.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import uo.mp.lab12.marker.model.questions.ChoiceQuestion;
import uo.mp.lab12.marker.model.questions.GapQuestion;
import uo.mp.lab12.marker.model.questions.ValueQuestion;

/**
 * SCENARIOS
 * 1- All right answers
 * 2- All answers are wrong
 * 3- Mix of right and wrong
 * 4- Null list of questions
 * 5- Different number of questions and answers
 */
class StudentExamMarkTest {

	/**
	 * GIVEN: All answers right
	 * WHEN: mark() is called
	 * THEN: get full mark
	 */
	@Test
	void testFullMark() {
		List<Question> questions = List.of(
				new ChoiceQuestion(1, 1.0, "A"),
				new GapQuestion(2, 1.0, "B"),
				new ValueQuestion(3, 1.0, 100.0)
				);
		
		List<String> answers = List.of("A", "B", "100.0");
		
		StudentExam e = new StudentExam("314127", answers);
		
		double mark = e.mark(questions);
		
		assertEquals(3.0, mark, 0.001);
		
	}

	/**
	 * GIVEN: All answers wrong
	 * WHEN: mark() is called
	 * THEN: get zero
	 */
	@Test
	void testZeroMark() {
		List<Question> questions = List.of(
				new ChoiceQuestion(1, 1.0, "A"),
				new GapQuestion(2, 1.0, "B"),
				new ValueQuestion(3, 1.0, 100.0)
				);
		
		List<String> answers = List.of("X", "C", "90.0");
		
		StudentExam e = new StudentExam("314127", answers);
		
		double mark = e.mark(questions);
		double expected = (0.0)+(0.0)+(-0.2*1.0);
		
		assertEquals(expected, mark, 0.001);
		
	}
	
	/**
	 * GIVEN: Mix of right and wrong answers
	 * WHEN: mark() is called
	 * THEN: get expected mark
	 */
	@Test
	void testMixMark() {
		List<Question> questions = List.of(
				new ChoiceQuestion(1, 1.0, "A"),
				new GapQuestion(2, 1.0, "B"),
				new ValueQuestion(3, 1.0, 100.0)
				);
		
		List<String> answers = List.of("X", "B", "100.0");
		
		StudentExam e = new StudentExam("314127", answers);
		
		double mark = e.mark(questions);
		double expected = (-0.2 * 1.0)+(1.0)+(1.0);
		
		assertEquals(expected, mark, 0.001);
		
	}
	
	/**
	 * GIVEN: Mix of right and wrong answers
	 * WHEN: mark() is called
	 * THEN: get expected mark
	 */
	@Test
	void testNullQuestions() {
		
		List<String> answers = List.of("X", "B", "100.0");
		
		StudentExam e = new StudentExam("314127", answers);
		
		assertThrows(
				IllegalArgumentException.class, () -> e.mark( null ));
		
	}
	
	/**
	 * GIVEN: Mix of right and wrong answers
	 * WHEN: mark() is called
	 * THEN: get expected mark
	 */
	@Test
	void testDifferentAmmount() {
		List<Question> questions = List.of(
				new ChoiceQuestion(1, 1.0, "A"),
				new GapQuestion(2, 1.0, "B"),
				new ValueQuestion(3, 1.0, 100.0)
				);
		
		List<String> answers = List.of("X", "B");
		
		StudentExam e = new StudentExam("314127", answers);
		
		assertThrows(
				IllegalArgumentException.class, () -> e.mark( questions ));
		
	}
}
