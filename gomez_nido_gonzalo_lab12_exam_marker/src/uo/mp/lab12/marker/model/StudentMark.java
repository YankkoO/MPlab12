package uo.mp.lab12.marker.model;

public class StudentMark implements Comparable<StudentMark> {
	
	private String id;
	private double mark;
	
	/** 
	 * @param id Student id. It is a string of five digits.
	 * @param mark If is < 0, attribute mark is set to zero.  
	 * @throws IllegalArgumentException if 
	 * 			- id is null or blank
	 */
	public StudentMark(String id, double mark) {
		this.id = id;
		this.mark = mark;
	}

	public double getMark() {
		return this.mark;
	}

	public String getStudentId() {
		return this.id;
	}

	@Override
	public int compareTo(StudentMark that) {
		return this.id.compareTo(that.id);	
	}



}
