package uo.mp.lab12.marker.service.parsers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uo.mp.lab12.marker.model.Question;

/**
 * Scenarios:
 * 1- Empty list of lines
 * 2- 1 line to parse
 * 3- Many lines to parse correctly
 * 4- Wrong format line to parse
 * 5- Wrong order of question
 * 6- Null list to parse
 * 7- Empty line -> ## What exception to throw? ##
 */

class QuestionParserParseTest {

	private QuestionParser parser;
	private List<String> lines;
	
	@BeforeEach
	protected void setUp() {
		parser = new QuestionParser();
		lines = new ArrayList<>();
		
	}
	
	/**
	 * GIVEN: An empty set of Strings
	 * WHEN: parse() is called
	 * THEN: Questions list is empty
	 */
	@Test
	void testEmptyLines() {
		List<Question> questions = parser.parse(lines);
		
		assertEquals(0, questions.size());
	}
	
	/**
	 * GIVEN: 1 line to parse
	 * WHEN: parse() is called
	 * THEN: Questions list has 1 question
	 */
	@Test
	void testParseOneLine() {
		lines.add("choice\t2.0\tA");
		
		List<Question> questions = parser.parse(lines);
		
		assertEquals(1, questions.size());
	}
	
	/**
	 * GIVEN: Many lines to parse
	 * WHEN: parse() is called
	 * THEN: Questions list has many questions
	 */
	@Test
	void testParseManyLines() {
		lines.add("choice\t2.0\tA");
		lines.add("choice\t1.0\tB");
		lines.add("gap\t2.0\tabstract");
		lines.add("value\t3.0\t6.7");
		
		List<Question> questions = parser.parse(lines);
		
		assertEquals(4, questions.size());
	}
	
	/**
	 * GIVEN: 1 wrong-format line to parse
	 * WHEN: parse() is called
	 * THEN: Questions list has 0 question
	 */
	@Test
	void testWrongFormatLine() {
		lines.add("choice 2.0 A");
		
		assertThrows(IllegalArgumentException.class,
				() -> parser.parse(lines));
		
		
	}
	
	/**
	 * GIVEN: a line to parse with items in the wrong order
	 * WHEN: parse() is called
	 * THEN: Exception is thrown 
	 */
	@Test
	void testWrongOrderLine() {
		lines.add("2.0\tA\tchoice");
		
		
		assertThrows(IllegalArgumentException.class,
				() -> parser.parse(lines));
	}
	
	/**
	 * GIVEN: a null list of lines
	 * WHEN: parse() is called
	 * THEN: IllegalArgumentException is called
	 */
	@Test
	void testNullLine() {
		
		assertThrows(IllegalArgumentException.class,
				() -> parser.parse(null));
		
	}
}
