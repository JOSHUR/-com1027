package ProblemSet_7b;

import java.util.ArrayList;

public class Student {
	private String name;
	private String urn; 
	private ArrayList<Module> moduleList;
	
	public Student(String name, String urn) {
		boolean nameForm = name
		.matches("([A-Z][a-z]*[ ][A-Z][a-z]*)");
		boolean urnForm = urn.matches("[0-9]{5}");
		if (nameForm) {
			this.name = name;
		}
		if (urnForm) {
			this.urn = urn;
		} else {
			this.urn = "00000";
		}
		this.moduleList = new ArrayList<Module>();
	}
	
	public int getUrn() {
		int returnUrn = Integer.valueOf(this.urn);
		return returnUrn;
	}
	
	public void addModuleList(Module module) {
		if (module != null) {
			if (!inModuleList(module)) {
				moduleList.add(module);
		}
		}
	}
	
	private boolean inModuleList(Module module) {
		if (moduleList.isEmpty()) {
			return false;
		}
		for (int x = 0; x < moduleList.size(); x++) {
			if (moduleList.get(x) == module) {
				return true;
			}
		}
		return false;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String printModules() {
		StringBuffer output = new StringBuffer();
		for (int x = 0; x < moduleList.size(); x++) {
			
			if (x < moduleList.size() - 1) {
				output.append(moduleList.get(x).getName() + ", ");
			} else {
				output.append(moduleList.get(x).getName());
			}
		}
		return output.toString();
	}
}
