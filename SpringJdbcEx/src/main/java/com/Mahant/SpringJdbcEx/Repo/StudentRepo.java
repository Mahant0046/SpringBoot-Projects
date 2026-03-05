package com.Mahant.SpringJdbcEx.Repo;

import com.Mahant.SpringJdbcEx.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student s) {
        String sql="insert into Student(rollno,name,marks) values(?,?,?)";
        int rows=jdbcTemplate.update(sql,s.getRollno(),s.getName(),s.getMarks());
        System.out.println(rows+" Rows Affected");
    }

    public List<Student> findAll() {
        String sql="select *from Student";
        List<Student> students=jdbcTemplate.query(sql, new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student s=new Student();
                s.setRollno(rs.getInt("rollno"));
                s.setName(rs.getString("name"));
                s.setRollno(rs.getInt("marks"));
                return s;
            }
        });
        return  students;
    }
}
