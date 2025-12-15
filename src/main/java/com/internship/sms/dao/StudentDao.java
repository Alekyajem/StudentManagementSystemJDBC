package main.java.com.internship.sms.dao;
package com.internship.sms.dao;


import com.internship.sms.model.Student;
import com.internship.sms.util.DBConnection;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class StudentDao {


public void addStudent(Student student) {
String sql = "INSERT INTO students(name, grade, email) VALUES (?, ?, ?)";


try (Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(sql)) {


ps.setString(1, student.getName());
ps.setString(2, student.getGrade());
ps.setString(3, student.getEmail());
ps.executeUpdate();


} catch (SQLException e) {
e.printStackTrace();
}
}


public List<Student> getAllStudents() {
List<Student> list = new ArrayList<>();
String sql = "SELECT * FROM students";


try (Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(sql);
ResultSet rs = ps.executeQuery()) {


while (rs.next()) {
Student s = new Student();
s.setId(rs.getInt("id"));
s.setName(rs.getString("name"));
s.setGrade(rs.getString("grade"));
s.setEmail(rs.getString("email"));
list.add(s);
}
} catch (SQLException e) {
e.printStackTrace();
}
return list;
}
}