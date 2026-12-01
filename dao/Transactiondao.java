package dao;
import java.sql.*;

public class Transactiondao {
    public void deposite(int accNo, double amount) throws Exception{
        String query1 = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
        String query2 = "INSERT INTO transactions(type, amount, from_acc, to_acc) VALUES('DEPOSIT', ?, ?, ?)";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps1 = con.prepareStatement(query1);
                PreparedStatement ps2 = con.prepareStatement(query2)) {
                ps1.setDouble(1, amount);
                ps1.setInt(2, accNo);
                int rows = ps1.executeUpdate();
                if (rows == 0) {
                    con.rollback();
                    System.out.println("Account not found");
                    return;
                }
                ps2.setDouble(1, amount);
                ps2.setInt(2, accNo);
                ps2.setInt(3, accNo);
                ps2.executeUpdate();
                con.commit();
                System.out.println("Amount deposited successfully");
            } catch (Exception e) {
                try {
                    con.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            } finally {
                try {
                    con.setAutoCommit(true);
                } catch (SQLException autoCommitEx) {
                }
            }
        }
    }
    public void withdraw(int accNo, double amount) throws Exception{
        Connection con = DBConnection.getConnection();
        String query1 = "UPDATE accounts SET balance = balance - ? WHERE account_no = ? AND balance >= ?";
        PreparedStatement ps1 = con.prepareStatement(query1);
        ps1.setDouble(1, amount);
        ps1.setInt(2, accNo);
        ps1.setDouble(3, amount);
        int rows = ps1.executeUpdate();
        if (rows == 0) {
            System.out.println("Insufficient Balance or Invalid Account");
            con.close();    
            return;
        }
        String query2 = "INSERT INTO transaction(type, amount, from_acc, to_acc) VALUES('WITHDRAW', ?, ?, ?)";
        PreparedStatement ps2 = con.prepareStatement(query2);
        ps2.setDouble(1, amount);
        ps2.setInt(2, accNo);
        ps2.setInt(3, accNo);
        ps2.executeUpdate();
        System.out.println("Withdraw Successful");
        con.close();
    }
    public void transferMoney(int fromAcc, int toAcc, double amount) throws Exception {
        String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE account_no = ? AND balance >= ?";
        String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
        String txnQuery = "INSERT INTO transaction(type, amount, from_acc, to_acc) VALUES('TRANSFER', ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps1 = con.prepareStatement(debitQuery);
                PreparedStatement ps2 = con.prepareStatement(creditQuery);
                PreparedStatement ps3 = con.prepareStatement(txnQuery)) {

                ps1.setDouble(1, amount);
                ps1.setInt(2, fromAcc);
                ps1.setDouble(3, amount);
                int rowsDebited = ps1.executeUpdate();

                if (rowsDebited == 0) {
                    con.rollback();
                    System.out.println("Insufficient Balance or Invalid Source Account");
                    return;
                }

                ps2.setDouble(1, amount);
                ps2.setInt(2, toAcc);
                int rowsCredited = ps2.executeUpdate();

                if (rowsCredited == 0) {
                    con.rollback();
                    System.out.println("Invalid Destination Account");
                    return;
                }

                ps3.setDouble(1, amount);
                ps3.setInt(2, fromAcc);
                ps3.setInt(3, toAcc);
                ps3.executeUpdate();

                con.commit();
                System.out.println("Transfer Successful");
            } catch (Exception e) {
                try {
                    con.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            } finally {
                try {
                    con.setAutoCommit(true);
                } catch (SQLException autoCommitEx) {
                }
            }
        }
    }
    public void miniStatement(int accNo) throws Exception{
        Connection con = DBConnection.getConnection();
        String query = "SELECT txn_id, type, amount, from_acc, to_acc, txn_date FROM transaction WHERE from_acc = ? OR to_acc = ? ORDER BY txn_date DESC LIMIT 5";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1, accNo);
        ps.setInt(2,accNo);
        ResultSet rs=ps.executeQuery();
        System.out.println("____Mini Statement(Last 5)___");
        while(rs.next()){
            System.out.println(rs.getInt("txn_id")+" | "+rs.getString("type")+ " |rs " + rs.getDouble("amount")+ " |From: " + rs.getInt("from_acc")+ " |to "+ rs.getInt("to_acc")+" | " + rs.getTimestamp("txn_date"));
        }
        con.close();
    }
}
