package com.learning.main;

import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class Main {
	public static void main(String []args) throws Exception  {
		

			 
			
		//Employee e =new Employee(12,"anurima","female",54000);
		//EmployeeDao edao = new EmployeeDaoImpl();
		
		//Employee employee = new Employee(2,"pancham","male",54000);
		//EmployeeDaoImpl edao=new EmployeeDaoImpl();
		//edao.saveEmployee(employee);
		//edao.updateEmployee(employee);	
		//edao.deleteEmployeeById(8);	
		
		
		
		//Employee employee=new Employee(11,"nilesh","male",46000);
		EmployeeDaoImpl edao=new EmployeeDaoImpl();
		//edao.saveEmployee(employee);
		//edao.deleteEmployeeById(11);
		
		
		
		
		//edao.printAllEmployee();
		//System.out.println(edao.getEmployeeById(3));
		//System.out.println(edao.getAllEmployee());
		
		edao.printEmployeeByName("vishal' or '1=1");
		//SQL INJECTION ISUUE OCCURE
		
		
	}
	

}
