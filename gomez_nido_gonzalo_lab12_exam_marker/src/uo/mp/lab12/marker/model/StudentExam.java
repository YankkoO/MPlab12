package uo.mp.lab12.marker.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import uo.mp.util.check.ArgumentChecks;

public class StudentExam {

	private String id;
	private List<String> answers;

	/**
	 * 
	 * @param id
	 * @param answers
	 * @throws IllegalArgumentException if 
	 * 		- id is null or blank
	 *      - id is not length five or does not contain just digits
	 * 		- answers is null
	 */
	public StudentExam(String id, List<String> answers) {
		this.id = id;
		this.answers = new ArrayList<>( answers );
	}

	/**
	 * 
	 * @param questions
	 * @return
	 * @throws IllegalArgumentException if questions is null
	 */
	public double mark(List<Question> questions) {
		ArgumentChecks.isNotNull(questions);
		ArgumentChecks.isTrue(questions.size() == answers.size());
		
		double mark = 0.0;
		for(int i = 0 ; i < questions.size() ; i++) {
			Question question = questions.get(i);
			String answer = answers.get(i);
			
			mark += question.mark(answer);
		}
		return mark;
	}

	public String getId() {
		return id;
	}

	@Override
	public String toString() {
		return "StudentExam [id=" + id + ", answers=" + answers + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentExam other = (StudentExam) obj;
		return Objects.equals(id, other.id);
	}

	

}
