package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.learning.entity.Employee;

public  class EmployeeDaoImpl implements EmployeeDao{
	
	public static final String INSERT_QUERY="INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALLARY) VALUES(?,?,?,?);";
	public static final String UPDATE_QUERY="UPDATE EMPLOYEE SET NAME = ? , SALLARY = ? WHERE ID = ? ;";
	public final static String DELETE_QUERY="DELETE FROM EMPLOYEE WHERE ID= ? ;";
	public static final String SELECT_ALL_QUERY="SELECT  * FROM EMPLOYEE;";
	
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
		try(PreparedStatement sp =connection.prepareStatement(INSERT_QUERY)){
			
			sp.setInt(1, employee.getId());
			sp.setString(2,employee.getName());
			sp.setString(3,employee.getGender());
			sp.setInt(4,employee.getSallary());
			System.err.println("INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALLARY) VALUES(?,?,?,?)\"");
			sp.executeUpdate();
			
			
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		
		
		
		
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {
		PreparedStatement sp=connection.prepareStatement(UPDATE_QUERY);
		sp.setString(1, employee.getName());
		sp.setDouble(2,employee.getSallary());
		sp.setInt(3, employee.getId());
		System.err.println(UPDATE_QUERY);
		sp.executeUpdate();
		
		
	}

	@Override
	public void deleteEmployeeById(int id) throws SQLException  
	
	{
		PreparedStatement ps =connection.prepareStatement(DELETE_QUERY);
		ps.setInt(1, id);
		System.out.println(DELETE_QUERY);
		ps.executeUpdate();
		
		
		
		
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {
		PreparedStatement  ps=connection.prepareStatement("select * from employee where id = ?;");
		ps.setInt(1, id);
		ResultSet resultSet = ps.executeQuery();
		Employee employee =new Employee();
		employee.setId(resultSet.getInt(1));
		employee.setName(resultSet.getString(2));
		employee.setGender(resultSet.getString(3));
		employee.setSallary(resultSet.getInt(4));
		return employee;
		
		
		
	}

	@Override
	public void printAllEmployee() throws SQLException {
		PreparedStatement ps= connection.prepareStatement(SELECT_ALL_QUERY);
		ResultSet resultSet =ps.executeQuery();
		while(resultSet.next()) {
		System.out.println("ID="+resultSet.getInt(1)+" NAME = "+resultSet.getString(2)+" GENDER = "+resultSet.getString(3)+" Sallary = "+resultSet.getString(4));
		
		}
		
		
	}
	
	@Override
	public void printEmployeeByName(String name)throws SQLException{
		
	PreparedStatement ps = connection.prepareStatement("select * from employee where name=? ;");
	ps.setString(1, name);
	ResultSet resultSet= ps.executeQuery();
	
	
	while(resultSet.next()){
		System.out.println("ID ="+resultSet.getInt(1)+"NAME = "+resultSet.getString(2)+"GENDER = "+resultSet.getString(3)+"SALLARY = "+resultSet.getInt(4));
	}
	
	

	
	}
	@Override
	public ArrayList<Employee> getAllEmployee()throws SQLException{
		
		
		
		PreparedStatement ps = connection.prepareStatement(SELECT_ALL_QUERY);
		ArrayList<Employee> list= new ArrayList<>();
		ResultSet resultSet=ps.executeQuery();
		while(resultSet.next()) {
			Employee emp= new Employee();
			emp.setId(resultSet.getInt(1));
			emp.setName(resultSet.getString(2));
			emp.setGender(resultSet.getString(3));
			emp.setSallary(resultSet.getInt(4));
			list.add(emp);
		}
		
		
		return list;
		
	}
	

	 
	
}