package dao;
import java.sql.*;
import java.util.Scanner;
import model.Accounts;;

public class Accountdao {
    public void createAccount() throws Exception{
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name= input.nextLine();
        System.out.print("Please enter your Pin: ");
        String pin = input.nextLine();
        Connection con = DBConnection.getConnection();
        String query = "INSERT INTO accounts(name, pin,balance) VALUES(?,?,0)";
        PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, pin);
        int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        System.out.println("Account Created successfully! Your account no. is: " + rs.getInt(1));
                    }
                }
            }
        con.close();
    }
    public Accounts login(int accountNo, String pin) throws Exception{
        Connection con =DBConnection.getConnection();
        String query ="SELECT account_no, name, pin, balance FROM accounts WHERE account_no=? AND pin=?";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1, accountNo);
        ps.setString(2,pin);
        ResultSet rs= ps.executeQuery();
        if(rs.next()){
            Accounts acc = new Accounts();
            acc.name=rs.getString("name");
            acc.accountNo=rs.getInt("account_no");
            acc.balance=rs.getDouble("balance");
            acc.pin=rs.getString("pin");
            con.close();
            return acc;
        }
        con.close();
        return null;
    }
    public void checkBalance(int accountNo) throws Exception{
        Connection con =DBConnection.getConnection();
        String query ="SELECT account_no, balance FROM accounts WHERE account_no=?";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1, accountNo);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            System.out.println("Account no.: "+ rs.getInt("account_no") +" & Current Balance: "+ rs.getDouble("balance"));
        }
        con.close();
    }
     public void RemoveAcc(int accNo) throws Exception{
        Connection con = DBConnection.getConnection();
        String query= "DELETE FROM accounts WHERE account_no=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, accNo);
        int rows=ps.executeUpdate();
        if(rows>0){
            System.out.println("account remove successfully");
        }
        else{
            System.out.println("account not exist");
        }
    }
    public void addMoney(int accNo,double amount) throws Exception{
        Connection con = DBConnection.getConnection();
        String query= "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setDouble(1, amount);
        ps.setInt(2,accNo);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Money added Successfully");
        } else {
            System.out.println("Account not found. Balance not updated.");
        }
    }
}
