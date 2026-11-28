import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class Products {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/product";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1. Insert Product");
                System.out.println("2. Display All Products");
                System.out.println("3. Search Product By ID");
                System.out.println("4. Display Products By Category");
                System.out.println("5. Display Products With Stock Below 10");
                System.out.println("6. Display Total Number Of Products");
                System.out.println("7. Exit");
                System.out.println("Enter your choice:");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: {
                        String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement ps = con.prepareStatement(query);
                        System.out.println("Enter product_id:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter product_name:");
                        String name = sc.nextLine();
                        System.out.println("Enter category:");
                        String category = sc.nextLine();
                        System.out.println("Enter price:");
                        double price = sc.nextDouble();
                        System.out.println("Enter stock_quantity:");
                        int stock = sc.nextInt();
                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setString(3, category);
                        ps.setDouble(4, price);
                        ps.setInt(5, stock);
                        ps.executeUpdate();
                        System.out.println("Product inserted successfully!");
                        ps.close();
                        break;
                    }
                    case 2:
                    case 3:
                    case 4:
                    case 5: {
                        String query = "SELECT * FROM products";
                        if (choice == 3) {
                            System.out.println("Enter product ID:");
                            query += " WHERE product_id = ?";
                        } else if (choice == 4) {
                            System.out.println("Enter category:");
                            query += " WHERE category = ?";
                        } else if (choice == 5) {
                            query += " WHERE stock_quantity < 10";
                        }
                        PreparedStatement ps = con.prepareStatement(query);
                        if (choice == 3)
                            ps.setInt(1, sc.nextInt());
                        else if (choice == 4)
                            ps.setString(1, sc.nextLine());
                        ResultSet rs = ps.executeQuery();
                        boolean found = false;
                        while (rs.next()) {
                            found = true;
                            System.out.println("Product ID: " + rs.getInt("product_id"));
                            System.out.println("Product Name: " + rs.getString("product_name"));
                            System.out.println("Category: " + rs.getString("category"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));
                        }
                        if (!found) {
                            System.out.println("No products found!");
                        }
                        rs.close();
                        ps.close();
                        break;
                    }
                    case 6: {
                        String query = "SELECT COUNT(*) FROM products";
                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println("Total number of products: " + rs.getInt(1));
                        rs.close();
                        ps.close();
                        break;
                    }
                    case 7:
                        System.out.println("Exiting Product Management System...");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } while (choice != 7);
            con.close();
        } catch (Exception e) {
            System.out.println("Error occurred!");
            e.printStackTrace();
        }
        sc.close();
    }
}