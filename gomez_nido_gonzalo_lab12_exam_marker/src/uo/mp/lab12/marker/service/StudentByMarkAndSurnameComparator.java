package uo.mp.lab12.marker.service;

import java.util.Comparator;

import uo.mp.lab12.marker.model.StudentMark;

public class StudentByMarkAndSurnameComparator implements Comparator<StudentMark> {

	@Override
	public int compare(StudentMark m1, StudentMark m2) {
		int diff = Double.compare(m1.getMark(), m2.getMark());
		if(diff == 0) {
			diff = m1.getStudentId().compareTo(m2.getStudentId());
		}
		return diff;
	}

}
