package com.deloitte.beans;

public class Employee {
	private int empId;
	private String empName;
	private String jobTitle;
	private Project project;
	private Department dept;
	
	
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public void setProject(Project project) {
		this.project = project;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", jobTitle=" + jobTitle + ", project=" + project
				+ ", dept=" + dept + "]";
	}
	
	

}
