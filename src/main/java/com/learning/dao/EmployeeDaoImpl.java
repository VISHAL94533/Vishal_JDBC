package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.learning.entity.Employee;

public  class EmployeeDaoImpl implements EmployeeDao{
	static Connection connection;
	static {
	try {
		connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/vishal_database","root","VISHAL0981");
	}catch(SQLException e)
	{
		e.printStackTrace();
	}
	}
	
	
	
	public void saveEmployee(Employee employee) {
		try(Statement statement =connection.createStatement();)
		{
			statement.executeUpdate("insert into employee values("+employee.getId()+",'"+employee.getName()+"','"+employee.getGender()+"',"+employee.getSallary()+");");
			
			System.out.println("statement.executeUpdate(\"insert into employee values(\"+employee.getId()+\",'\"+employee.getName()+\"','\"+employee.getGender()+\"',\"+employee.getSallary()+\");\"");
			
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		
		
		
		
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {
		Statement statement=connection.createStatement();
		statement.executeUpdate("update employee set name = '"+employee.getName()+"',salary="+employee.getSallary()+" where id = "+employee.getId()+";");
		
		
		System.out.println("\"update employee set name = \"+employee.getName()+\",\" +employee.getSallary()+\" = ? where id = \"+employee.getId()+\";)\"");
		
	}

	@Override
	public void deleteEmployeeById(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmployee() {
		// TODO Auto-generated method stub
		
	}
	
	 
	 
	
}