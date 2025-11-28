package com.nt.repository;

import org.springframework.data.repository.CrudRepository;

import com.nt.entity.Employee;

public interface iemployeerepository  extends CrudRepository<Employee, Integer>{

}
