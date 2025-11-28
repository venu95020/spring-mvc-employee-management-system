package com.nt.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.repository.iemployeerepository;
@Service("empservice")
public class employeemgmtservice  implements iemployeemgmtservice{
	@Autowired
 private iemployeerepository emprepo;
	@Override
	public Iterable<Employee> getAllEmployees() {
		Iterable<Employee> list = emprepo.findAll();
		System.out.println("Employee Count: " + ((Collection<?>) list).size());
		// TODO Auto-generated method stub
		return list;
	}
	@Override
	public String registeremployee(Employee emp) {
		// TODO Auto-generated method stub
		return "employee is saved with id val"+emprepo.save(emp).getEmpno();
	}
	@Override
	public String updateemployee(Employee emp) {
		
		return "employee is updated with idval"+emprepo.save(emp).getEmpno();
	}
	@Override
	public Employee getEmployeeByNo(int eno) {
		Employee emp= emprepo.findById(eno).orElseThrow(()-> new IllegalArgumentException());
		return emp;
	}
	@Override
	public String deleteEmployeeById(int eno) {
		emprepo.deleteById(eno);
		return eno+"employee deleted";
	}
	

}
