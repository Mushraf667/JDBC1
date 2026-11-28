import java.sql.*;
import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected successfully");
            String query = "insert into student_marks values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.println("enter mark id:");
            int id = sc.nextInt();
            System.out.println("enter student id:");
            int student_id = sc.nextInt();
            System.out.println("enter subject:");
            String subject = sc.next();
            System.out.println("enter marks:");
            int marks = sc.nextInt();
            System.out.println("enter result:");
            String result = sc.next();
            ps.setInt(1, id);
            ps.setInt(2, student_id);
            ps.setString(3, subject);
            ps.setInt(4, marks);
            ps.setString(5, result);
            ps.executeUpdate();
            System.out.println("inserted successfully");
            String query1 = "select * from student_marks";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs = ps1.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " +
                        rs.getString(3) + " " + rs.getInt(4) + " " + rs.getString(5));
            }
            System.out.println("enter student id to search:");
            int search = sc.nextInt();
            String query2 = "select * from student_marks where student_id=?";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ps2.setInt(1, search);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                do {
                    System.out.println(rs2.getInt(1) + " " + rs2.getInt(2) + " " +
                            rs2.getString(3) + " " + rs2.getInt(4) + " " + rs2.getString(5));
                } while (rs2.next());
            } else {
                System.out.println("student id does not exist");
            }
            String query3 = "select * from student_marks where marks>80";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ResultSet rs3 = ps3.executeQuery();
            System.out.println("students scored more than 80:");
            while (rs3.next()) {
                System.out.println(rs3.getInt(1) + " " + rs3.getInt(2) + " " +
                        rs3.getString(3) + " " + rs3.getInt(4) + " " + rs3.getString(5));
            }
            String query4 = "select * from student_marks where marks<35";
            PreparedStatement ps4 = con.prepareStatement(query4);
            ResultSet rs4 = ps4.executeQuery();
            System.out.println("failed students:");
            while (rs4.next()) {
                System.out.println(rs4.getInt(1) + " " + rs4.getInt(2) + " " +
                        rs4.getString(3) + " " + rs4.getInt(4) + " " + rs4.getString(5));
            }
            System.out.println("enter student id to update marks:");
            int updateId = sc.nextInt();
            System.out.println("enter new marks:");
            int newMarks = sc.nextInt();
            String query5 = "update student_marks set marks=? where student_id=?";
            PreparedStatement ps5 = con.prepareStatement(query5);
            ps5.setInt(1, newMarks);
            ps5.setInt(2, updateId);
            int count = ps5.executeUpdate();
            if (count > 0) {
                System.out.println("marks updated successfully");
            } else {
                System.out.println("student id does not exist");
            }
            String query6 = "select max(marks) from student_marks";
            PreparedStatement ps6 = con.prepareStatement(query6);
            ResultSet rs6 = ps6.executeQuery();
            if (rs6.next()) {
                System.out.println("highest marks: " + rs6.getInt(1));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}