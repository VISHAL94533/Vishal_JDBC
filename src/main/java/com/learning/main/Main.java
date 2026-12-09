package com.learning.main;
import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class Main {
	public static void main(String []args) throws Exception  {
		

			 
			
		Employee e =new Employee(14,"prit","male",40000);
		EmployeeDao edao = new EmployeeDaoImpl();

		//edao.updateEmployee(e);

		//edao.saveEmployee(e);
		//edao.deleteEmployeeById(2);
		//edao.printAllEmployee();
		//System.out.println(edao.getAllEmployee());
		
		Employee em1= edao.getEmployeeById(3);
		System.out.println(em1);
		
		
		
		
		//Employee employee = new Employee(2,"pancham","male",54000);
		//EmployeeDaoImpl edao=new EmployeeDaoImpl();
		//edao.saveEmployee(employee);
		//edao.updateEmployee(employee);	
		//edao.deleteEmployeeById(8);	
		
		
		
		//Employee employee=new Employee(11,"nilesh","male",46000);
		//EmployeeDaoImpl edao=new EmployeeDaoImpl();
		//edao.saveEmployee(employee);
		//edao.deleteEmployeeById(11);
		
		
		
		
		//edao.printAllEmployee();
		//System.out.println(edao.getEmployeeById(3));
		//System.out.println(edao.getAllEmployee());
		
		//edao.printEmployeeByName("vishal");
		//SQL INJECTION ISUUE OCCURE
		
		
	}
	

}
