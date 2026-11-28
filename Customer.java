import java.sql.*;
import java.util.Scanner;
public class Customer{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shop";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected successfully");
            String query = "insert into products values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.println("enter product id:");
            int id = sc.nextInt();
            System.out.println("enter product name:");
            String name = sc.next();
            System.out.println("enter category:");
            String category = sc.next();
            System.out.println("enter price:");
            double price = sc.nextDouble();
            System.out.println("enter stock quantity:");
            int stock = sc.nextInt();
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, stock);
            ps.executeUpdate();
            System.out.println("inserted successfully");
            String q1 = "select * from products";
            ResultSet rs = con.prepareStatement(q1).executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getInt(5));
            }
            System.out.println("enter product id to search:");
            int search = sc.nextInt();
            String q2 = "select * from products where product_id=?";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setInt(1, search);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                System.out.println(rs2.getInt(1) + " " + rs2.getString(2) + " " + rs2.getString(3) + " " + rs2.getDouble(4) + " " + rs2.getInt(5));
            } else {
                System.out.println("product not found");
            }
            System.out.println("enter category:");
            String cat = sc.next();
            String q3 = "select * from products where category=?";
            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setString(1, cat);
            ResultSet rs3 = ps3.executeQuery();
            while (rs3.next()) {
                System.out.println(rs3.getInt(1) + " " + rs3.getString(2) + " " + rs3.getString(3) + " " + rs3.getDouble(4) + " " + rs3.getInt(5));
            }
            String q4 = "select * from products where stock_quantity<10";
            ResultSet rs4 = con.prepareStatement(q4).executeQuery();
            while (rs4.next()) {
                System.out.println(rs4.getInt(1) + " " + rs4.getString(2) + " " + rs4.getString(3) + " " + rs4.getDouble(4) + " " + rs4.getInt(5));
            }
            String q5 = "select count(*) from products";
            ResultSet rs5 = con.prepareStatement(q5).executeQuery();
            if (rs5.next()) {
                System.out.println("total products: " + rs5.getInt(1));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}