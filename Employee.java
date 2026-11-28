import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class Employee {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/employee";
        String username="root";
        String password="root";
        Scanner sc=new Scanner(System.in);

        try {
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Successfully connected!!!");
            String query="insert into employees values(?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(query);
            do { 
                System.out.println("Enter employee_id:");
                int employee_id=sc.nextInt();
            
                System.out.println("Enter employee_name:");
                String employee_name=sc.next();
                System.out.println("Enter designation:");
                String designation=sc.next();
                sc.nextLine();
                System.out.println("Enter salary:");
                int salary=sc.nextInt();
                System.out.println("Enter department:");
                String department=sc.next();

                ps.setInt(1,employee_id);
                ps.setString(2,employee_name);
                ps.setString(3,designation);
                ps.setInt(4,salary);
                ps.setString(5,department);

                ps.executeUpdate();
            } while (true);

        } catch (Exception e) {
            System.out.println("Connection failed");
        }
    }
}
