package com.deloitte.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class Employee {
    private int empId;
    private String empName;

    @Autowired
    @Qualifier("hobbies")
    private List<String> hobbies;

    @Autowired
    @Qualifier("employeeAddress")
    private EmployeeAddress address;

    public void setEmpId(int empId) { this.empId = empId; }
    public void setEmpName(String empName) { this.empName = empName; }

    @Override
    public String toString() {
        return "Employee [empId=" + empId + ", empName=" + empName + ", hobbies=" + hobbies + ", address=" + address + "]";
    }
}
