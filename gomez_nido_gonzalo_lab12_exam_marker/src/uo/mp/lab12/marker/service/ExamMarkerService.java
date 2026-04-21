package uo.mp.lab12.marker.service;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import uo.mp.lab12.marker.model.Question;
import uo.mp.lab12.marker.model.StudentExam;
import uo.mp.lab12.marker.model.StudentMark;
import uo.mp.lab12.marker.service.parsers.ExamParser;
import uo.mp.lab12.marker.service.parsers.QuestionParser;
import uo.mp.lab12.marker.service.serializers.MarkSerializer;
import uo.mp.util.Collections.Collections;
import uo.mp.util.io.FileUtil;


public class ExamMarkerService {
	/*
	 * file questions.txt is read and parsed into questions list
	 */
	private List<Question> questions = new ArrayList<>();
	
	/*
	 * file answers.gz is read and parsed into answers list
	 */
	private List<StudentExam> answers = new ArrayList<>();
	
	/*
	 * Student marks are computed and stored into marks list
	 */
	private List<StudentMark> marks = new ArrayList<>();


	/**
	 * 
	 * @param examModelFile
	 * @throws IllegalArgumentException if examModelFile is null or blank
	 * @throws FileNotFoundException if examModelFile cannot be found
	 */
	public void loadQuestions(String filename) throws FileNotFoundException {
		List<String> lines = new FileUtil().readLines(filename);
		List<Question> questions = new QuestionParser().parse( lines );
		addQuestions( questions );
	}
	
//	/*
//	 * TODO : FAKE IMPLEMENTATION
//	 */
//	private List<String> readQuestionLines() {
//		List<String> lines = new ArrayList<String>();
//		lines.add("choice	1.0	a");
//		lines.add("choice	1.0	b");
//		lines.add("gap	0.5	stuff");
//		lines.add("gap	0.5	computer");
//		lines.add("value	1.5	12.5");
//		lines.add("value	1.5	100.0");
//		lines.add("gap	1.0	polymorphism");
//		lines.add("value	1.0	256.0");
//		lines.add("choice	0.5	c");
//		lines.add("gap	1.5	abstract");
//		return lines;
//	}
	
	
	/*
	 * TODO : FAKE IMPLEMENTATION
	 * Must store a defensive copy of the list and its content.
	 */
	/*package*/ void addQuestions(List<Question> quests) {
		this.questions = quests;
		
	}

	/**
	 * 
	 * @param answersFilename
	 * @throws FileNotFoundException if answersFile cannot be found
	 * @throws IllegalArgumentException if answersFilename is null or blank
	 * @throws ExamMarkerException when there are more than one exam for the same student 
	 */
	public void loadAnswers(String filename) throws FileNotFoundException, ExamMarkerException {

		List<String> lines = new FileUtil().readLines(filename);
		List<StudentExam> answers = new ExamParser().parse( lines );
		addAnswers( answers );
	}

//	/*
//	 * FAKE IMPLEMENTATION 
//	 */
//	private List<String> readAnswerLines() {
//		List<String> res = new ArrayList<>();
//		res.add("20209	c	b	cosa	computer	10.5	100	inheritance	256.0	a	abstract");
//		res.add("20210	a	b	stuff	processor	11.5	120	inheritance	128.0	a	abstract");
//		res.add("20211	b	a	other	process	12.5	110	inheritance	256.0	a	blank");
//		res.add("20215	a	b	stuff	thread	13.5	80	inheritance	0.0	a	n/a");
//		res.add("20214	b	c	thing	computer	14.5	0	inheritance	512.0	a	abstract");
//		res.add("20213	c	d	cosa	computer	12.5	10	inheritance	1021.0	a	abstract");
//		
//		return res;
//	}

	/*
	 * TODO: FAKE IMPLEMENTATION
	 * Must check that there are no duplicate student exams (same student id) and throw ExamMarkerException if there are
	 */
	/*package*/ void addAnswers(List<StudentExam> incomingAnswers) throws ExamMarkerException {
		for(StudentExam se : incomingAnswers) {
			if(answers.contains( se )) {
				throw new ExamMarkerException("Duplicated exam for id: " + se.getId());
			}
		}
		this.answers = incomingAnswers;
	}


	/**
	 * 
	 * @return the list of marks ordered by student id in ascending order
	 */
	public List<StudentMark> getMarksByStudent() {
		List<StudentMark> marks = new ArrayList<>(); 
		Collections.sort(marks);
		return marks;
	}

	/**
	 * 
	 * @return the list of marks ordered by grade in ascending order
	 * 			For the same grade, by ascending student id
	 */
	public List<StudentMark> getMarksByMark() {
		List<StudentMark> marks = new ArrayList<>();
		Collections.sort(marks, new StudentByMarkAndSurnameComparator());	
		return marks;
	}

	/**
	 * calculates the mark for each exam. 
	 * Generates StudentMark instances
	 */
	public void mark() {
		
		if(questions.isEmpty()) {
			throw new IllegalStateException();
		}
		if(answers.isEmpty()) {
			throw new IllegalStateException();
		}
		
		for(int i = 0; i < answers.size(); i++) {
			StudentExam current = answers.get(i);
			String id = current.getId();
			double mark = current.mark(questions);
			marks.add(new StudentMark(id, mark));
		}
	}

	/**
	 * 
	 * @param resultsFilename
	 * @throws IllegalArgumentException if resultsFilename is null or blank
	 */
	public void saveResults(String filename) {
		List<String> lines = new MarkSerializer().serializeMarks(marks);
		new FileUtil().writeLines( filename, lines);
	}


	public List<StudentExam> getAnswers() {
		// TODO FAKE IMPLEMENTATION
		return answers;
	}

	public List<Question> getQuestions() {
		// TODO FAKE IMPLEMENTATION
		return questions;
	}

	/*package*/ List<StudentMark> getRawmarks() {
		return new ArrayList<StudentMark>( marks );
	}


}
