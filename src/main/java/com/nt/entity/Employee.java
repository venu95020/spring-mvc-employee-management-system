package com.nt.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name = "emp_new")
public class Employee  implements Serializable{
	@Id
	@SequenceGenerator(name = "gen1",sequenceName ="emp_id_seq_new",initialValue=1,allocationSize=1)
	@GeneratedValue (generator ="gen1",strategy = GenerationType.SEQUENCE)
	private Integer empno;
	@Column(length = 20)
	private String empname;
	@Column(length =20)
	private String job;
	private float salary;
	private Integer deptno;

}
