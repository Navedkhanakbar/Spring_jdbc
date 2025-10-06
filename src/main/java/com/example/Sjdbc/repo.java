package com.example.Sjdbc;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class repo {


    @Autowired
    private JdbcTemplate jdbcTemplate;


    @PostConstruct
    public void init() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS employees (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(100), " +
                "department VARCHAR(100))");
    }



    private RowMapper<Employee> romapper = new RowMapper<Employee>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee emplo =  new Employee(rs.getString("name"),
                    rs.getNString("department"));

            emplo.setId(rs.getInt("id"));
            return emplo;
        }
    };



    public List<Employee> findall() {
        return jdbcTemplate.query("select * from employees",romapper);
    }




    public Employee findbyID(int id) {
        return jdbcTemplate.queryForObject("select * from employees where id = ?",
                romapper,
                id);
    }


    public int save(Employee employee) {
        return jdbcTemplate.update("insert into employees (name,department) values(?,?)",employee.getName(),employee.getDepartment());
    }

    public int update(Employee employee) {
        return jdbcTemplate.update("update employees set name=?, department=? where id = ?",employee.getName(),employee.getDepartment(),employee.getId());
    }

    public int delete(int id) {
        return jdbcTemplate.update("delete from employees where id = ?",id);
    }


}
