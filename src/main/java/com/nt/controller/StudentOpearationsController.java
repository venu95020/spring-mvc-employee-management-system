package com.nt.controller;

import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.entity.Employee;
import com.nt.service.iemployeemgmtservice;

@Controller
public class StudentOpearationsController {
	@Autowired
	private iemployeemgmtservice empservice;
	
	@GetMapping("/")
    public String showhome() {
	 return "home";
    }
	@GetMapping("/register")
	public String showemployeereport(Map<String,Object> map) {
		Iterable<Employee>itemps = empservice.getAllEmployees();
		map.put("empList", itemps);
		return "show_employee_report";
	}
	
	  @GetMapping("/emp_add")
	 public String showformforemployee(@ModelAttribute("emp") Employee emp) { 
	 return "register_employee";
	}
	  
  @PostMapping("/emp_add")
  public String saveemployee(Employee emp,RedirectAttributes attrs) {
	  String msg = empservice.registeremployee(emp);
	 attrs.addFlashAttribute("resultmsg",msg);
	  return "redirect:emp_report";
  }
  @GetMapping("/emp_report")
  public String showemployee(Map<String,Object> map) {
	  Iterable <Employee> items = empservice.getAllEmployees();
	  map.put("empList", items);
	  return"show_employee_report";
	  
  }
  @GetMapping("/emp_edit")
   public String showeditemployeeformpage(@RequestParam("no")int no, @ModelAttribute("emp") Employee emp){
	   Employee emp1 = empservice.getEmployeeByNo(no);
	   //copydata
	   BeanUtils.copyProperties(emp1,emp);
	   return"update_employee";
	   }
  
  @PostMapping("/emp_edit")
  public String editemployee(RedirectAttributes arrs,@ModelAttribute("emp") Employee emp) {
	  String msg = empservice.updateemployee(emp);
	  arrs.addFlashAttribute("resultmsg",msg);
	  return"redirect:emp_report";
  }
  @GetMapping("emp_delete")
   public String deleteemployee(RedirectAttributes attrs,@RequestParam int no) {
	     String msg = empservice.deleteEmployeeById(no);
	     attrs.addFlashAttribute("resultmsg",msg);
	     return"redirect:emp_report";
   }
   
  
}
