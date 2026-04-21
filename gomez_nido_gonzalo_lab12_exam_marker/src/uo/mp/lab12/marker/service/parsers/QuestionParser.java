package uo.mp.lab12.marker.service.parsers;

import java.util.ArrayList;
import java.util.List;

import uo.mp.lab12.marker.model.Question;
import uo.mp.lab12.marker.model.questions.ChoiceQuestion;
import uo.mp.lab12.marker.model.questions.GapQuestion;
import uo.mp.lab12.marker.model.questions.ValueQuestion;
import uo.mp.util.check.ArgumentChecks;

public class QuestionParser {
	private int questionNumber = 0;
	
	/**
	 * 
	 * @param lines
	 * @return
	 * @throws InvalidLineException 
	 * @throws IllegalArgumentException if lines is null
	 */
	public List<Question> parse(List<String> lines) {
		ArgumentChecks.isNotNull(lines);
		List<Question> questions = new ArrayList<>();
		questionNumber = 0;
		
		for(String line : lines) {
			
			if(line.trim().isEmpty()) {
				continue;
			}
			
			Question q = parseLine(line);
			questions.add(q);
			
		}
		return questions;
	}
			
	
	private Question parseLine(String line) {
		String[] parts = line.split("\t");
		
		String questionType = parts[0].trim().toLowerCase();
		
		switch(questionType) {
		case "choice": return parseChoice(parts);
		case "gap": return parseGap(parts);
		case "value": return parseValue(parts);
		}
		
		throw new IllegalArgumentException();
	}


	private Question parseValue(String[] parts) {
		
		if(parts.length != 3) {
			throw new IllegalArgumentException(); /*What exception to throw?*/
		}
		String weight = parts[1].trim();
		String rightAns = parts[2].trim();
		return new ValueQuestion(++questionNumber, toDouble(weight), toDouble(rightAns));
		
	}


	private Question parseGap(String[] parts) {
		
		if(parts.length != 3) {
			throw new IllegalArgumentException(); /*What exception to throw?*/
		}
		
		String weight = parts[1].trim();
		String rightAns = parts[2].trim();
		return new GapQuestion(++questionNumber, toDouble(weight), rightAns);
		
	}


	private Question parseChoice(String[] parts) {
		if(parts.length != 3) {
			throw new IllegalArgumentException(); /*What exception to throw?*/
		}
		String weight = parts[1].trim();
		String rightAns = parts[2].trim();
		return new ChoiceQuestion(++questionNumber, toDouble(weight), rightAns);
	}
	
	private double toDouble(String s) {
		return Double.parseDouble(s);
	}
}
	
	
	

