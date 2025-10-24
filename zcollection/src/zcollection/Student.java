package zcollection;

public class Student {
	
	private int StudentId;
	private String StudentName;
	private String studentCity;
	public Student(int studentId, String studentName, String studentCity) {
		super();
		StudentId = studentId;
		StudentName = studentName;
		this.studentCity = studentCity;
	}
	public Student(String studentName, String studentCity) {
		super();
		StudentName = studentName;
		this.studentCity = studentCity;
	}
	public Student() {
		super();
	}
	@Override
	public String toString() {
		return "Student [StudentId=" + StudentId + ", StudentName=" + StudentName + ", studentCity=" + studentCity
				+ "]";
	}
	public int getStudentId() {
		return StudentId;
	}
	public void setStudentId(int studentId) {
		StudentId = studentId;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	public String getStudentCity() {
		return studentCity;
	}
	public void setStudentCity(String studentCity) {
		this.studentCity = studentCity;
	}
	

}
