package com.management.ui;

import com.management.model.Student;
import com.management.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service =
        new StudentService();

        int choice;

        while(true) {

            System.out.println("\n--- Student Record Management System ---");

            System.out.println("1. Add Student");
            System.out.println("2. View Student By ID");
            System.out.println("3. View All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Grade : ");
                    String grade = sc.nextLine();

                    service.registerStudent(name, age, grade);

                    break;

                case 2:

                    System.out.print("Enter Student ID : ");

                    int id = sc.nextInt();

                    Student s =
                    service.findStudent(id);

                    if(s != null) {

                        System.out.println(s);

                    } else {

                        System.out.println("Student Not Found");
                    }

                    break;

                case 3:

                    List<Student> list =
                    service.listAllStudents();

                    for(Student st : list) {

                        System.out.println(st);
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID : ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age : ");
                    int newAge = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Grade : ");
                    String newGrade = sc.nextLine();

                    service.modifyStudent(
                            updateId,
                            newName,
                            newAge,
                            newGrade
                    );

                    break;

                case 5:

                    System.out.print("Enter Student ID : ");

                    int deleteId =
                    sc.nextInt();

                    service.removeStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Thank You");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}