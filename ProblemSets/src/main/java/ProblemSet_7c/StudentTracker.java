package ProblemSet_7c;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class StudentTracker {
	private ArrayList<Student> studentList;
	private Map<Integer, Student> moduleList;
	
	public StudentTracker() {
		this.studentList = new ArrayList<>();
		this.moduleList = new HashMap<>();
	}
	
	public void addStudent(Student student,List<Module> moduleList) {
		this.studentList.add(student);
		this.moduleList.put(student.getUrn(), student);
		for (Module module : moduleList) {
			student.addModuleList(module);
		}
	}
	
	public String printStudents() {
		StringBuffer output = new StringBuffer();
		for (Student student: studentList) {
			output.append(student.getName());
			output.append("(");
			output.append(student.getUrn());
			output.append(")\n");
		}
		return output.toString();
	}
	private void initiliseMap() {
		this.moduleList.clear();
		for (Student student: studentList) {
			int urn = student.getUrn();
			this.moduleList.put(urn, student);
		}
	}
	public String printModules(int Urn) {
		initiliseMap();
		StringBuffer output = new StringBuffer();
		Student student = this.moduleList.get(Urn);
		if (student == null) {
			return "Null Student";
		} else {
			output.append("URN " + Urn + " is enrolled in:\n");
			output.append(student.printModules());
			return output.toString();
		}
	}
}
