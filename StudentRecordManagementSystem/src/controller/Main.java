package controller;

import java.sql.SQLException;
import java.util.Scanner;

import DAO.studentrecorddao;
import model.studentrecord;

public class Main {
    public static void main(String args[]) throws SQLException
    {
        Scanner sc=new Scanner(System.in);
        studentrecorddao sdao=new studentrecorddao();
        int choice;
        do{
            System.out.println("Welcome to Student Record Management System");
            System.out.println("______________________________________________");
            System.out.println("1.Add Student");
            System.out.println("2.View Student");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.println("______________________________________________");
            System.out.println("Enter your choice:");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    studentrecord sr=new studentrecord();
                    System.out.println("Add Student");
                    System.out.println("Enter name:");
                    String sname=sc.next();
                    System.out.println("Enter course:");
                    String course=sc.next();
                    System.out.println("Enter marks");
                    int mark=sc.nextInt();
                    sr.setSname(sname);
                    sr.setCourse(course);
                    sr.setMark(mark);
                    if(sdao.addStudent(sr))
                        System.out.println("Student Added Sucessfully");
                    else
                        System.out.println("Error");
                    break;
                case 2:
                    System.out.println("View Student data");
                    sdao.viewStudent();
                    break;
                case 3:
                    System.out.println("Update Student");
                    System.out.println("Enter Student id:");
                    int sid=sc.nextInt();
                    System.out.println("Enter Mark to be updated:");
                    mark=sc.nextInt();
                    if(sdao.updateStudent(sid,mark))
                        System.out.println("Student data updated successfully!!!");
                    else
                       System.out.println("Error");
                    break;
                case 4:
                    System.out.println("Delete Student record");
                    System.out.println("Enter Student id to be deleted:");
                    sid=sc.nextInt();
                    if(sdao.deleteStudent(sid))
                        System.out.println("Student data deleted successfully!!!");
                    else
                        System.out.println("Error");
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");

            }

        }while(choice!=5);

    }

}
