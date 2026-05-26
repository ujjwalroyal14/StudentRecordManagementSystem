package com.management.dao;

import com.management.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    // method for adding student
    public void addStudent(Student s) {

        String sql = "insert into students(name,age,grade) values(?,?,?)";

        try {

            Connection con = DatabaseConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, s.getName());
            pst.setInt(2, s.getAge());
            pst.setString(3, s.getGrade());

            pst.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch(Exception e) {

            System.out.println(e);

        }
    }

    // method for finding student using id
    public Student getStudentById(int id) {

        String sql = "select * from students where id=?";

        Student s = null;

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {

                s = new Student(

                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("grade")

                );
            }

        } catch(Exception e) {

            System.out.println(e);

        }

        return s;
    }

    // method for getting all students
    public List<Student> getAllStudents() {

        List<Student> list =
        new ArrayList<>();

        String sql =
        "select * from students";

        try {

            Connection con = DatabaseConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {

                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("grade")

                );

                list.add(s);
            }

        } catch(Exception e) {

            System.out.println(e);

        }

        return list;
    }

    // method for updating student
    public void updateStudent(Student s) {

        String sql = "update students set name=?, age=?, grade=? where id=?";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, s.getName());
            pst.setInt(2, s.getAge());
            pst.setString(3, s.getGrade());
            pst.setInt(4, s.getId());

            int row = pst.executeUpdate();

            if(row > 0) {

                System.out.println("Student Updated");

            } else {

                System.out.println("Student Not Found");
            }

        } catch(Exception e) {

            System.out.println(e);

        }
    }

    // method for deleting student
    public void deleteStudent(int id) {

        String sql = "delete from students where id=?";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            int row = pst.executeUpdate();

            if(row > 0) {

                System.out.println("Student Deleted");

            } else {

                System.out.println("Student Not Found");
            }

        } catch(Exception e) {

            System.out.println(e);

        }
    }
}