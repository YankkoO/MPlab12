package uo.mp.lab12.marker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import uo.mp.lab12.marker.model.Question;
import uo.mp.lab12.marker.model.StudentExam;
import uo.mp.lab12.marker.model.StudentMark;
import uo.mp.lab12.marker.model.questions.ChoiceQuestion;
import uo.mp.lab12.marker.model.questions.GapQuestion;
import uo.mp.lab12.marker.model.questions.ValueQuestion;

/**
 * SCENARIOS
 * 1- One exam -> one mark
 * 2- Several exam -> same number of marks
 * 3- No questions -> IllegalStateException
 * 4- No exams -> IllegalStateException
 */
class ExamMarkerServiceTest {
	
	
	/**
	 * GIVEN: One exam to mark
	 * WHEN: mark() is called
	 * THEN: Only one exam is marked and the number of exams and marks is the same
	 * @throws ExamMarkerException 
	 */
	@Test
	public void testOneOne() throws ExamMarkerException {
		ExamMarkerService ms = new ExamMarkerService();
		
		List<StudentExam> exams = List.of(
				new StudentExam("12345", List.of( "A" ))
				);
		
		List<Question> questions = List.of(
				new GapQuestion(1, 1.0, "A")
				);

		ms.addAnswers(exams);
		ms.addQuestions(questions);
		
		ms.mark();
		
		List<StudentMark> marks = ms.getRawmarks();
		
		assertEquals(exams.size(), marks.size());
		assertEquals(1, marks.size());
	}
	
	/**
	 * GIVEN: A list with many exams and a list of questions
	 * WHEN: mark() is called
	 * THEN: We get the same number of exams and marks 
	 * @throws ExamMarkerException 
	 */
	@Test
	public void testManyExams() throws ExamMarkerException {
		ExamMarkerService ms = new ExamMarkerService();
		
		StudentExam se1 = new StudentExam("11111", List.of("E", "space", "33.0"));
		StudentExam se2 = new StudentExam("22222", List.of("B", "cilinder", "67.0"));
		StudentExam se3 = new StudentExam("33333", List.of("E", "space", "67.0"));
		StudentExam se4 = new StudentExam("44444", List.of("A", "point", "21.37"));
		
		List<StudentExam> exams = List.of(se1, se2, se3, se4);
		List<Question> questions = List.of(
				new ChoiceQuestion(1, 1.0, "E"),
				new GapQuestion(2, 2.0, "point"),
				new ValueQuestion(3, 1.0, 67.0)
				);
		
		ms.addAnswers(exams);
		ms.addQuestions(questions);
		
		ms.mark();
		
		List<StudentMark> marks = ms.getRawmarks();
		
		assertEquals(exams.size(), marks.size());
		assertEquals(4, marks.size());
	}
	
	/**
	 * GIVEN: Only a list with questions but no with exams
	 * WHEN: mark() is called
	 * THEN: IllegalStateException is thrown
	 */
	@Test
	public void testISENotExams() {
		ExamMarkerService ms = new ExamMarkerService();
		
		List<Question> questions = List.of(
				new GapQuestion(1, 1.0, "dog")
				);
		
		ms.addQuestions(questions);
		
		assertThrows(IllegalStateException.class,
				() -> ms.mark() );
		
	}
	
	/**
	 * GIVEN: Only a list with exams but no with questions
	 * WHEN: mark() is called
	 * THEN: IllegalStateException is thrown
	 * @throws ExamMarkerException 
	 */
	@Test
	public void testISENotQuestions() throws ExamMarkerException {
		ExamMarkerService ms = new ExamMarkerService();
		
		List<StudentExam> exams = List.of(new StudentExam("12345", List.of("A")));
		
		ms.addAnswers(exams);
		
		assertThrows(IllegalStateException.class,
				() -> ms.mark());
		
	}

}
