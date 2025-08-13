package com.deloitte.beans;

public class Project {
	private int projectId;
	private String projectName;
	private String duration;
	
	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	@Override
	public String toString() {
		return "Project [projectId=" + projectId + ", projectName=" + projectName + ", duration=" + duration + "]";
	}
	
	

}
