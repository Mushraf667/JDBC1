import java.sql.*;
import java.util.Scanner;
public class App8 {
public static void main(String[] args) {
String url="jdbc:mysql://localhost:3306/bank";
String username="root";
String password="root";
Scanner sc=new Scanner(System.in);
try {
Connection con=DriverManager.getConnection(url,username,password);
System.out.println("connected successfully");
String query="insert into bank_accounts values(?,?,?,?)";
PreparedStatement ps=con.prepareStatement(query);
System.out.println("enter account id:");
int id=sc.nextInt();
System.out.println("enter customer name:");
String name=sc.next();
System.out.println("enter account type:");
String type=sc.next();
System.out.println("enter balance:");
double balance=sc.nextDouble();
ps.setInt(1,id);
ps.setString(2,name);
ps.setString(3,type);
ps.setDouble(4,balance);
ps.executeUpdate();
System.out.println("account created successfully");
String query1="select * from bank_accounts";
PreparedStatement ps1=con.prepareStatement(query1);
ResultSet rs=ps1.executeQuery();
while(rs.next()) {
System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
}
System.out.println("enter account id to search:");
int search=sc.nextInt();
String query2="select * from bank_accounts where account_id=?";
PreparedStatement ps2=con.prepareStatement(query2);
ps2.setInt(1,search);
ResultSet rs2=ps2.executeQuery();
if(rs2.next()) {
System.out.println(rs2.getInt(1)+" "+rs2.getString(2)+" "+rs2.getString(3)+" "+rs2.getDouble(4));
} else {
System.out.println("account id does not exist");
}
System.out.println("enter account id to deposit:");
int depositId=sc.nextInt();
System.out.println("enter deposit amount:");
double deposit=sc.nextDouble();
String query3="update bank_accounts set balance=balance+? where account_id=?";
PreparedStatement ps3=con.prepareStatement(query3);
ps3.setDouble(1,deposit);
ps3.setInt(2,depositId);
int count=ps3.executeUpdate();
if(count>0) {
System.out.println("amount deposited successfully");
} else {
System.out.println("account id does not exist");
}
System.out.println("enter account id to withdraw:");
int withdrawId=sc.nextInt();
System.out.println("enter withdrawal amount:");
double withdraw=sc.nextDouble();
String query4="update bank_accounts set balance=balance-? where account_id=? and balance>=?";
PreparedStatement ps4=con.prepareStatement(query4);
ps4.setDouble(1,withdraw);
ps4.setInt(2,withdrawId);
ps4.setDouble(3,withdraw);
int count1=ps4.executeUpdate();
if(count1>0) {
System.out.println("amount withdrawn successfully");
} else {
System.out.println("insufficient balance or account does not exist");
}
String query5="select balance from bank_accounts where account_id=?";
PreparedStatement ps5=con.prepareStatement(query5);
ps5.setInt(1,withdrawId);
ResultSet rs3=ps5.executeQuery();
if(rs3.next()) {
System.out.println("updated balance: "+rs3.getDouble(1));
}
con.close();
} catch(Exception e) {
System.out.println(e);
}
sc.close();
}
}