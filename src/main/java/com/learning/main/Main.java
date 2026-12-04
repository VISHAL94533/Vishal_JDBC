package com.learning.main;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class Main {
	public static void main(String []args) throws Exception  {
		

			 
			
		//Employee e =new Employee(12,"anurima","female",54000);
		//EmployeeDao edao = new EmployeeDaoImpl();
		
		Employee employee = new Employee(2,"pancham","male",54000);
		EmployeeDao edao=new EmployeeDaoImpl();
		//edao.saveEmployee(employee);
		edao.updateEmployee(employee);	
			
		
	}
	

}
