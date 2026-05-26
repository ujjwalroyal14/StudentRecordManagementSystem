package com.management.service;

import com.management.dao.StudentDAO;
import com.management.dao.StudentDAOImpl;
import com.management.model.Student;

import java.util.List;

public class StudentService {

    StudentDAO dao =
    new StudentDAOImpl();

    // method for adding student
    public void registerStudent(String name,int age, String grade) {

        if(name.isEmpty()) {

            System.out.println("Name cannot be empty");
            return;
        }

        if(age <= 0) {

            System.out.println("Invalid Age");
            return;
        }

        Student s = new Student(name, age, grade);

        dao.addStudent(s);
    }

    // method for finding student
    public Student findStudent(int id) {

        return dao.getStudentById(id);
    }

    // method for showing all students
    public List<Student> listAllStudents() {

        return dao.getAllStudents();
    }

    // method for updating student
    public void modifyStudent(int id,String name,int age, String grade) {

        Student s = new Student(id, name, age, grade);

        dao.updateStudent(s);
    }

    // method for deleting student
    public void removeStudent(int id) {

        dao.deleteStudent(id);
    }
}