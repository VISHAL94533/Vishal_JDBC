package com.learning.dao;

import java.awt.List;
import java.sql.SQLException;
import java.util.ArrayList;

import com.learning.entity.Employee;

	public interface EmployeeDao {
		
	public void saveEmployee(Employee employee);
	
	public void updateEmployee(Employee employee) throws SQLException;
	
	public void deleteEmployeeById(int id) throws SQLException;
	
	public Employee getEmployeeById(int id) throws SQLException;
	
	public void printAllEmployee() throws SQLException;
	
	
	
	
	
	
	public void printEmployeeByName(String name)throws SQLException ;

	

	public ArrayList<Employee> getAllEmployee()throws SQLException ;

}
