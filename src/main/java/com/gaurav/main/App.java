package com.gaurav.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.gaurav.beans.Student;
import com.gaurav.mappers.StudentRowMapper;
import com.gaurav.resources.SpringConfigFile;

public class App {

	public static void main(String[] args) {
		
//		int std_rollno = 104;
//		String std_name = "Harsh";
//		float std_marks = 92.5f;
//		
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
		
		JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
//		
//		// -------------INSERT OPERATION-------------------
//		
//		String insert_sql_query = "INSERT INTO student VALUES(?,?,?)";
//		int count = jdbcTemplate.update(insert_sql_query, std_rollno, std_name, std_marks);
//		if(count > 0)
//		{
//			System.out.println("inseration success");
//		}
//		else {
//			System.out.println("inseration failed");
//		}
		
		
		// -------------UPDATE OPERATION--------------------
		
//		float marks = 96.77f;
//		int rollno = 101;
//		
//		String update_sql_query = "UPDATE student SET std_marks=? WHERE std_roll=?";
//		int count = jdbcTemplate.update(update_sql_query, marks , rollno);
//				if(count > 0)
//				{
//					System.out.println("updation success");
//				}
//				else {
//					{
//						System.out.println("Updation failed");
//					}
		
					
		// ------------DELETE OPERATION---------------------
//		
//				int rollno = 101;
//				
//				String delete_sql_query = "DELETE FROM student WHERE std_roll=?";
//				int count = jdbcTemplate.update(delete_sql_query, rollno);
//				if(count > 0)
//				{
//					System.out.println("Deletion success");		
//				}
//				else 
//				{
//					System.out.println("Deletion failed");
//				}
			
		//------------SELECTION OPERATION--------------------
		String select_sql_query = "SELECT * FROM student";
		List<Student> std_list = jdbcTemplate.query(select_sql_query, new StudentRowMapper());
		for(Student std : std_list)
		{
			System.out.println("Rollno : "+std.getRollno());
			System.out.println("Name : "+std.getName());
			System.out.println("Marks : "+std.getMarks());
			System.out.println("-----------------------");
		}
		
	   }
	}
