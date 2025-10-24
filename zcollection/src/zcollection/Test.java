package zcollection;

import java.util.Iterator;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		A l = new A();
		List<Student> student = l.studentData();

		/*
		 * student.forEach(e->{
		 * 
		 * System.out.println(student); });
		 */

		/*
		 * for(Student s:student) {
		 * System.out.println(s.getStudentId()+" "+s.getStudentName()+" "+s.
		 * getStudentCity()); }
		 */

		// System.out.println(student);

		Iterator<Student> s = student.iterator();
		while (s.hasNext()) {
			System.out.println(s.next());

		}

	}
}
