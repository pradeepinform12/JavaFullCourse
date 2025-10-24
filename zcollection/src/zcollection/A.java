package zcollection;

import java.util.ArrayList;
import java.util.List;

public class A {
	
	public List<Student> studentData()
	{
	List<Student> list =new ArrayList<Student>();
	Student s = new Student();
	s.setStudentId(1);
	s.setStudentName("pradeep");
	s.setStudentCity("Bulandshahr");
	list.add(s);
	
	
	Student s1 = new Student();
	s1.setStudentId(2);
	s1.setStudentName("ankit");
	s1.setStudentCity("khurja");
	list.add(s1);
	return list;
		
	}
	

}
