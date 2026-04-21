package uo.mp.lab12.marker.simulator;

import java.io.FileNotFoundException;
import java.util.List;

import uo.mp.lab12.marker.model.Question;
import uo.mp.lab12.marker.model.StudentExam;
import uo.mp.lab12.marker.model.StudentMark;
import uo.mp.lab12.marker.service.ExamMarkerException;
import uo.mp.lab12.marker.service.ExamMarkerService;

public class Simulator {
	private static final String EXAM_MODEL_FILE = "questions.txt";
	private static final String ANSWERS_FILE = "answers.gz";
	private static final String RESULTS_FILE = "marks.txt";

	public void start() {
		try {
			simulateScenario();
		} catch (RuntimeException e) {
			handleSystemError(e);
		} catch (Exception e) {
			handleuserError(e);
		}
	}

	private void handleuserError(Exception e) {
		System.out.println("User error ocurred");
	}

	private void handleSystemError(RuntimeException e) {
		System.out.println("Technical error ocurred");
	}

	/**
	 * There is no user interface for this small program. This method
	 * simulates an example scenario of use.
	 * @throws FileNotFoundException 
	 * @throws ExamMarkerException 
	 */
	private void simulateScenario() throws FileNotFoundException, ExamMarkerException {
		ExamMarkerService ex = new ExamMarkerService();
		ex.loadQuestions( EXAM_MODEL_FILE );
		showQuestions(ex.getQuestions());
		
		ex.loadAnswers( ANSWERS_FILE );
		showExams(ex.getAnswers());

		ex.mark();

		showMarks( ex.getMarksByStudent(), " by ascending student id" );
		showMarks( ex.getMarksByMark(), " by descending mark and ascending student id " );
		
		ex.saveResults( RESULTS_FILE );
	}

	private void showQuestions(List<Question> questions) {
		System.out.println("---------------------------------------------");
		System.out.println("List of questions");
		for(Question q: questions) {
			System.out.println( q.toString() );
		}
	}

	private void showExams(List<StudentExam> exams) {
		System.out.println("---------------------------------------------");
		System.out.println("List of exams");
		for(StudentExam se: exams) {
			System.out.println( se.toString() );
		}
	}

	private void showMarks(List<StudentMark> marks, String string) {
		System.out.println("---------------------------------------------");
		System.out.println("List of marks" + string);
		for(StudentMark mark: marks) {
			System.out.println( mark.toString() );
		}
	}

}
