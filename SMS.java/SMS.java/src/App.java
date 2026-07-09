import Student.DAO.studentDAO;
import Student.Model.*;
import java.util.*;
import java.sql.*;

public class App{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        studentDAO studentDAO = new studentDAO();

        boolean running = true;

        while(running) {
            System.out.println("---Student Management System---");
            System.out.println("1. Add Student : ");
            System.out.println("2. View All Students :");
            System.out.println("3. Search Student By ID :");
            System.out.println("4. Delete Student :");
            System.out.println("5. Update Student : ");
            System.out.println("6. Exit :");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {

                case 1 :
                    System.out.println("Enter Student ID :");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter Student Name :");
                    String name = scanner.nextLine();
                    System.out.println("Enter Email : ");
                    String email = scanner.nextLine();
                    System.out.println("Enter phoneNumber :");
                    String phoneNumber = scanner.nextLine();
                    System.out.println("Enter Roll.No : ");
                    int rollNo = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter Section :");
                    String section = scanner.nextLine();
                    try{
                     studentDAO.addStudent(new Student(name, id, email, phoneNumber, rollNo, section));
                    } catch(SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                    case 2 :
                        System.out.println("View All Students : ");
                        try{
                            studentDAO.getAllStudents().forEach(Student -> Student.displayStudent());
                        } catch(SQLException e) {
                            e.printStackTrace();
                        }
                        break;

                        case 3 :
                            System.out.println("Enter Student ID :");
                            int searchId = scanner.nextInt();
                            try{
                                Student student = studentDAO.getStudentById(searchId);

                                if(student!= null) {
                                    student.displayStudent();
                                } else {
                                    System.out.println("Student Not Found!");
                                }
                            } catch(SQLException e) {
                                e.printStackTrace();
                            
                            }
                            break;

                            case 4 :
                                System.out.println("Enter Student ID : ");
                                int deleteID = scanner.nextInt();
                                try{
                                    studentDAO.deleteStudent(deleteID);
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                }
                                break;

                                case 5 :
                                    System.out.println("Enter ID :");
                                    int newId = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.println("Enter Name :");
                                    String newName = scanner.nextLine();
                                    System.out.println("Enter Email :");
                                    String newEmail = scanner.nextLine();
                                    System.out.println("Enter PhoneNumber :");
                                    String newPhoneNumber = scanner.nextLine();
                                    System.out.println("Enter Roll.No :");
                                    int newRollNo = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.println("Enter Section :");
                                    String newSection = scanner.nextLine();
                                    try{
                                        studentDAO.updateStudent(new Student(newName, newId, newEmail, newPhoneNumber, newRollNo, newSection));
                                    } catch(SQLException e) {
                                        e.printStackTrace();
                                    }
                                    break;
                                    


                        case 6 :
                            System.out.println("Exiting....");
                            running = false;
                            break;
            }
        }

        scanner.close();


    }
}
