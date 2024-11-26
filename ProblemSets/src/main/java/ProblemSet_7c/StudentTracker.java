package ProblemSet_7c;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class StudentTracker {
	private ArrayList<Student> studentList;
	private Map<Integer, Student> moduleList;
	
	public StudentTracker() {}
	
	public void addStudent(Student student,Map moduleList) {
		initiliseMap();
		this.studentList = new ArrayList<Student>();
		this.studentList.add(student);
	}
	public String printStudents() {
		StringBuffer output = new StringBuffer();
		for (int x = 0; x < studentList.size(); x++) {
			if (x < studentList.size() - 1) {
				output.append(studentList.get(x).getName() + ", ");
			} else {
				output.append(studentList.get(x).getName());
			}
		}
		return output.toString();
	}
	private void initiliseMap() {
		this.moduleList = new HashMap<Integer, Student>();
	}
	public String printModules() {
		StringBuffer output = new StringBuffer();
		for (int x = 0; x < studentList.size(); x++) {
			output.append("URN ");
			output.append(studentList.get(x).getUrn() + " is enrolled in: \n");
			if (x < studentList.size() - 1) {
				output.append(moduleList.get(x) + ", ");
			} else {
				output.append(moduleList.get(x));
			}
		}
		return output.toString();
	}
}
