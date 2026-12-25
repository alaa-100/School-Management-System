package main;

import dao.StudentDAO;
import dao.TeacherDAO;
import model.Student;
import model.Teacher;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        TeacherDAO teacherDAO = new TeacherDAO();

        while (true) {
            System.out.println("\n1.Add Student\n2.View Students\n3.Delete Student");
            System.out.println("4.Add Teacher\n5.View Teachers\n6.Update Student\n0.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    studentDAO.addStudent(new Student(0, name, email, age));
                }
                case 2 -> studentDAO.viewStudents();
                case 3 -> {
                    System.out.print("Student ID: ");
                    studentDAO.deleteStudent(sc.nextInt());
                }
                case 4 -> {
                    System.out.print("Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Specialization: ");
                    String spec = sc.nextLine();
                    teacherDAO.addTeacher(new Teacher(0, name, spec));
                }
                case 5 -> teacherDAO.viewTeachers();
                case 6 -> {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String name = sc.nextLine();

                    System.out.print("New Email: ");
                    String email = sc.nextLine();

                    System.out.print("New Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    studentDAO.updateStudent(new Student(id, name, email, age));
                }

                case 0 -> System.exit(0);
            }
        }
    }
}
