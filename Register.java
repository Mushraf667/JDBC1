import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class Register
{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/register";
        String username = "root";
        String password="root";
        Scanner sc=new Scanner(System.in);


        try {
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connected successfully!!!!!");
            String query="insert into students1 values(?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);



            do { 
                System.out.println("Enter student_id:");
                int student_id=sc.nextInt();
            
                System.out.println("Enter Student_name:");
                String student_name=sc.next();
                System.out.println("Enter age:");
                int age=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter department:");
                String department=sc.next();
                System.out.println("Enter email:");
                String email=sc.next();

                ps.setInt(1,student_id);
                ps.setString(2,student_name);
                ps.setInt(3,age);
                ps.setString(4,department);
                ps.setString(5,email);

                ps.executeUpdate();
                } while (true);

            } catch (Exception e) {
                System.out.println("Connection failed!!!!!");
            }
        }
    }