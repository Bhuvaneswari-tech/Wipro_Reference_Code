package com.spring.JDBCTemplate;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class StudentMapper implements RowMapper{

	public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
		Student student = new Student();
	      student.setId(rs.getInt("stud_id"));
	      student.setName(rs.getString("stud_name"));
	      student.setMark(rs.getInt("mark"));
	      
		return student;
	}

}
