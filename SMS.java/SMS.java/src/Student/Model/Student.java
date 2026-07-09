package Student.Model;

public class Student {

   private String name;
   private int id;
   private String email;
   private String phoneNumber;
   private int rollNo;
   private String section;

    public Student(String name,int id,String email,String phoneNumber,int rollNo,String section) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.rollNo = rollNo;
        this.section = section;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getSection() {
        return section;
    }

    public void displayStudent() {
    System.out.println("----------------------------");
    System.out.println("Name        : " + name);
    System.out.println("ID          : " + id);
    System.out.println("Email       : " + email);
    System.out.println("Phone Number: " + phoneNumber);
    System.out.println("Roll No     : " + rollNo);
    System.out.println("Section     : " + section);
    System.out.println("----------------------------");
}
}
