package uo.mp.lab12.marker.service.serializers;

import java.util.LinkedList;
import java.util.List;

import uo.mp.lab12.marker.model.StudentMark;
import uo.mp.util.check.ArgumentChecks;

public class MarkSerializer {

	/*
	 * Private auxiliary method to serialize each of the String in 
	 * the public method.
	 */
	private String serializeGrade(StudentMark mark) {
		ArgumentChecks.isNotNull(mark);
		String id = mark.getStudentId();
		double grade = mark.getMark();
		String result = id + "\t" + grade;
		return result;
	}
	
	/**
	 * For a given list of marks, returns a list of Strings with the marks 
	 * serialized in a specific format ("id\tmark").
	 * 
	 * @param marks list of StudentMark type object to serialize
	 * @return List of String with the required format.
	 */
	public List<String> serializeMarks(List<StudentMark> marks) {
		ArgumentChecks.isNotNull(marks);
		List<String> serializedMarks = new LinkedList<>();
		for(StudentMark mark : marks) {
			serializedMarks.add(serializeGrade(mark));
		}
		return serializedMarks;
	}
}
