package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.learning.entity.Employee;

public  class EmployeeDaoImpl implements EmployeeDao{
	
	public static final String INSERT_QUERY="INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALLARY) VALUES(%d,'%s','%s',%d)";
	public static final String UPDATE_QUERY="UPDATE EMPLOYEE SET NAME='%s' SET SALLARY = '%d' WHERE ID=%d";
	public final static String DELETE_QUERY="DELETE FROM EMPLOYEE WHERE ID= %d";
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
		try(Statement statement =connection.createStatement();)
		{
			//statement.executeUpdate("insert into employee values("+employee.getId()+",'"+employee.getName()+"','"+employee.getGender()+"',"+employee.getSallary()+");");
			statement.executeUpdate(String.format(INSERT_QUERY,employee.getId(),employee.getName(),employee.getGender(),employee.getSallary()));
			System.out.println("statement.executeUpdate(\"insert into employee values(\"+employee.getId()+\",'\"+employee.getName()+\"','\"+employee.getGender()+\"',\"+employee.getSallary()+\");\"");
			
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		
		
		
		
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {
		Statement statement=connection.createStatement();
		//statement.executeUpdate("update employee set name = '"+employee.getName()+"',sallary="+employee.getSallary()+" where id = "+employee.getId()+";");
		statement.executeUpdate(String.format(UPDATE_QUERY,employee.getName(),employee.getSallary(),employee.getId()));
		
		System.out.println("\"update employee set name = \"+employee.getName()+\",\" +employee.getSallary()+\" = ? where id = \"+employee.getId()+\";)\"");
		
	}

	@Override
	public void deleteEmployeeById(int id) throws SQLException  
	
	{
		Statement statement=connection.createStatement();
		//statement.executeUpdate("delete from employee where id = "+id+";");
		statement.executeUpdate(String.format(DELETE_QUERY,id));
		
		
		
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {
		Statement statement =connection.createStatement();
		ResultSet resultSet = statement.executeQuery("select * from employee where id = "+id+";");
		Employee employee =new Employee();
		System.out.println(resultSet.next());
		employee.setId(resultSet.getInt(1));
		employee.setName(resultSet.getString(2));
		employee.setGender(resultSet.getString(3));
		employee.setSallary(resultSet.getInt(4));
		return employee;
		
		
		
	}

	@Override
	public void printAllEmployee() throws SQLException {
		Statement statement = connection.createStatement();
		ResultSet resultSet =statement.executeQuery(String.format(SELECT_ALL_QUERY));
		while(resultSet.next()) {
		System.out.println("ID="+resultSet.getInt(1)+" NAME = "+resultSet.getString(2)+" GENDER = "+resultSet.getString(3)+" Sallary = "+resultSet.getString(4));
		
		}
		
		
	}
	
	@Override
	public void printEmployeeByName(String name)throws SQLException{
		
	Statement statement = connection.createStatement();
	ResultSet resultSet= statement.executeQuery("select * from employee where name='"+name+"';");
	//"select * from employee where name='"+vishal' or '1=1+"';"
	//SQL INJECTION ERROR OCCURE
	
	while(resultSet.next()){
		System.out.println("ID ="+resultSet.getInt(1)+"NAME = "+resultSet.getString(2)+"GENDER = "+resultSet.getString(3)+"SALLARY = "+resultSet.getInt(4));
	}
	
	

	
	}
	@Override
	public ArrayList<Employee> getAllEmployee()throws SQLException{
		
		
		
		Statement statement = connection.createStatement();
		ArrayList<Employee> list= new ArrayList<>();
		ResultSet resultSet=statement.executeQuery(String.format(SELECT_ALL_QUERY));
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