package Student.DAO;
import Student.Model.*;
import Student.database.*;
import java.sql.*;
import java.util.*;

public class studentDAO{
    public void addStudent(Student student) throws SQLException {
        String query = "INSERT INTO student(id,name,email,phoneNumber,rollNo,section)VALUES(?,?,?,?,?,?)";
        try(Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, student.getId());
                preparedStatement.setString(2, student.getName());
                preparedStatement.setString(3, student.getEmail());
                preparedStatement.setString(4, student.getPhoneNumber());
                preparedStatement.setInt(5, student.getRollNo());
                preparedStatement.setString(6, student.getSection());
                preparedStatement.executeUpdate();
                System.out.println("Student Added Sucessfully!");
            }
        
    }

    public List <Student> getAllStudents() throws SQLException {
        List <Student> list = new ArrayList<>();
        String query = "SELECT * FROM student";
        try(Connection connection = DBConnection.getConnection();
          Statement statement = connection.createStatement();
         ResultSet resultSet = statement.executeQuery(query)) {
            while(resultSet.next()) {
                list.add(new Student(
                    resultSet.getString("name"),
                    resultSet.getInt("id"),
                    resultSet.getString("email"),
                    resultSet.getString("phoneNumber"),
                    resultSet.getInt("rollNo"),
                    resultSet.getString("section")
                ));
            }
        }
        return list;
    }
    
    public Student getStudentById(int id) throws SQLException {
         Student student = null;
        String query = "SELECT * FROM student WHERE id = ?";
        try(Connection connection = DBConnection.getConnection();
          PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                while(resultSet.next()) {
                    student = new Student(
                        resultSet.getString("name"),
                        resultSet.getInt("id"),
                        resultSet.getString("email"),
                        resultSet.getString("phoneNumber"),
                        resultSet.getInt("rollNo"),
                        resultSet.getString("section")
                    );
                }
            }

          }
           return student; 
          }

          public boolean deleteStudent(int id) throws SQLException {
            String query = "DELETE FROM student WHERE id = ?";
            try(Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, id);
               int rowsAffected =  preparedStatement.executeUpdate();
               if(rowsAffected > 0) {
               System.out.println("Student Deleted Successfully!");
               return true;
               } else {
                System.out.println("Student Not Found!");
                return false;
               }

            }

          }

         public boolean updateStudent(Student student) throws SQLException {
            String query = "UPDATE student SET name = ?, email = ?, phoneNumber = ?, rollNo = ?, section = ? WHERE id = ?";
            try(Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
              preparedStatement.setString(1, student.getName());
              preparedStatement.setString(2, student.getEmail());
              preparedStatement.setString(3, student.getPhoneNumber());
              preparedStatement.setInt(4, student.getRollNo());
              preparedStatement.setString(5, student.getSection());
              preparedStatement.setInt(6, student.getId());
              int rowsAffected1 = preparedStatement.executeUpdate();
              if(rowsAffected1 > 0) {
                System.out.println("Student Updated!");
                return true;
              } else {
                System.out.println("Student Not Updated!");
                return false;
              }
             }
            
         }
    }

    


    

