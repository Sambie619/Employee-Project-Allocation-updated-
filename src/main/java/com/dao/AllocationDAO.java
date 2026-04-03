package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Allocation;
import com.model.Employee;
import com.model.Project;
import com.test.DBUtil;

public class AllocationDAO {
	
	public List<Employee>getEmployees(){
		List<Employee>list=new ArrayList<>();
		try(Connection conn=DBUtil.getConnection()) {
			ResultSet rs=conn.prepareStatement("select * from master_employee").executeQuery();
			while(rs.next()) {
				list.add(new Employee(rs.getInt("emp_id"),rs.getString("emp_name")));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public List<Project>getProject(){
		List<Project>list=new ArrayList<>();
		try(Connection conn=DBUtil.getConnection()) {
			ResultSet rs=conn.prepareStatement("select * from master_project").executeQuery();
			while(rs.next()) {
				list.add(new Project(rs.getInt("proj_id"),rs.getString("proj_name")));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public void saveAllocation(int empId, int projId, int hours) {
		try(Connection conn=DBUtil.getConnection()){
			PreparedStatement ps=conn.prepareStatement("insert into trans_allocation(emp_id,proj_id,allocated_hours)values(?,?,?)");
			ps.setInt(1,empId);
			ps.setInt(2,projId);
			ps.setInt(3,hours);
			ps.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public List<Allocation>getReport(){
		List<Allocation>list=new ArrayList<>();
		try(Connection conn=DBUtil.getConnection()) {
			String query = """
				    SELECT t.alloc_id, e.emp_name, p.proj_name, t.allocated_hours
				    FROM trans_allocation t
				    JOIN master_employee e ON t.emp_id = e.emp_id
				    JOIN master_project p ON t.proj_id = p.proj_id
				""";
				ResultSet rs = conn.prepareStatement(query).executeQuery();
			while(rs.next()) {
				list.add(new Allocation(rs.getInt("alloc_id"),rs.getString("emp_name"),rs.getString("proj_name"),rs.getInt("allocated_hours")));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
		
	}
}