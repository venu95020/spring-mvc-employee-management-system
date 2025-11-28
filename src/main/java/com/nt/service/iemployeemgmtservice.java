package com.nt.service;

import com.nt.entity.Employee;

public interface iemployeemgmtservice {
 public Iterable<Employee>getAllEmployees();
 public String registeremployee(Employee emp);
 public String updateemployee(Employee emp);
 public Employee getEmployeeByNo(int eno);
 public String deleteEmployeeById(int eno);
}
