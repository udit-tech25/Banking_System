package org.example;
import javax.xml.transform.Result;
import java.sql.*;
import java.util.Objects;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class DbConnection {
    Scanner sc = new Scanner(System.in);
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username ="root" ;
        String password = System.getenv("DB_PASSWORD");
        return DriverManager.getConnection(url, username, password);
    }
}

class CheckBalance {
    boolean transaction = false ;
    int accountNumber ;
    private double balance ;
    CheckBalance(int accountNumber)  {
        this.accountNumber = accountNumber ;
        try {
            Connection connection = DbConnection.getConnection();
            String Sql = "Select * from account where account_no = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(Sql);
            preparedStatement.setInt(1,accountNumber);
            ResultSet resultset = preparedStatement.executeQuery();

            if(resultset.next()){
                balance = resultset.getDouble("balance");
                transaction = true ;
                System.out.println();
            }
            else {
                System.out.println("Account doesn't exists");
            }
        }
        catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    public double getBalance(){
        return balance ;
    }

    public boolean isTransaction() {
        return transaction;
    }
}

class CreditMoney  {
    int amount ;
    int accountNumber ;
    CreditMoney(int accountNumber, int amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }
    public void creditMoney (){
        try (Connection connection = DbConnection.getConnection()) {
            connection.setAutoCommit(false);
            String sql ="update account set balance = balance + ? where account_no = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            if(amount < 0){
                System.out.println("Invalid Amount");
                return ;
            }
            preparedStatement.setInt(1, amount);
            preparedStatement.setInt(2, accountNumber);
            int rows = preparedStatement.executeUpdate();
            if(rows == 1){
                connection.commit();
                System.out.println("Transaction successful");
            }
            else {
                connection.rollback();
                System.out.println("Account Doesn't Exists");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}

class DebitMoney   {
    int amount ;
    int accountNumber ;
    DebitMoney(int accountNumber, int amount)  {
        this.accountNumber = accountNumber ;
        this.amount = amount ;
    }
    public void debitMoney (){
        CheckBalance check = new CheckBalance(accountNumber);
        try {
            Connection connection = DbConnection.getConnection();
            connection.setAutoCommit(false);
            String sql = "UPDATE account SET balance = balance - ? WHERE account_no = ?";
            double availableBalance = check.getBalance();

            if(amount < 0) {
                System.out.println("Enter The valid Amount");
                return ;
            }
            if(availableBalance < amount){
                System.out.println("Insufficient fund");
                System.out.println("Transaction Unsuccessful");
            }

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1,amount);
            preparedStatement.setInt(2,accountNumber);
            int rows = preparedStatement.executeUpdate();

            if(rows == 1){
                connection.commit();
                System.out.println("Amount Successfully Dispatch");
                System.out.println("Transaction Successful");
            }
            else {
                connection.rollback();
                System.out.println("Account Number Doesn't exists");
            }
        }
        catch (SQLException e) {
            System.out.println("Database Error !");
            throw new RuntimeException(e);
        }
    }
}

class TransferMoney {
    int accountNumber ;
    int receiverAccountNumber ;
    int amount ;
    TransferMoney(int accountNumber, int receiverAccountNumber, int amount){
        this.accountNumber = accountNumber ;
        this.receiverAccountNumber = receiverAccountNumber ;
        this.amount = amount ;
    }
    public void transferMoney (){
        try {
            CheckBalance checkBalance = new CheckBalance(accountNumber);
            if(checkBalance.getBalance() < amount){
                System.out.println("Insufficient Amount");
                return ;
            }

            Connection connection = DbConnection.getConnection();
            connection.setAutoCommit(false);
            String sqlOne = "UPDATE account SET balance = balance - ? WHERE account_no = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(sqlOne);
            preparedStatement.setInt(1, amount);
            preparedStatement.setInt(2, accountNumber);
            int rowOne = preparedStatement.executeUpdate();

            System.out.println("Amount Dispatch Successfully");
            System.out.println("Transaction is Processing...");

            String sqlTwo = "UPDATE account SET balance = balance + ? WHERE account_no = ?";
            PreparedStatement preparedStatementTwo = connection.prepareStatement(sqlTwo);
            preparedStatementTwo.setInt(1, amount);
            preparedStatementTwo.setInt(2, receiverAccountNumber);
            int rowTwo = preparedStatementTwo.executeUpdate();

            if(rowOne == 1 && rowTwo ==1 ){
                connection.commit();
                System.out.println("Transaction Successful");
            }
            else {
                connection.rollback();
                System.out.println("Transaction failed");
                System.out.println("Amount Recovered\n");
            }
        }
        catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}

public class Main {
    public static void main() {
        System.out.println("To Check Your Balance Press => 1");
        System.out.println("To Debit Money Press => 2");
        System.out.println("To Credit Money Press => 3");
        System.out.println("To Transfer Money Press => 4 \n");

        DbConnection c1 = new DbConnection();
        int operation = c1.sc.nextInt();
        switch (operation) {
            case 1 :
            {
                System.out.println("Enter Your Account Number");
                int accountNumber = c1.sc.nextInt();
                CheckBalance checkBalance = new CheckBalance(accountNumber);
                if(checkBalance.isTransaction()){
                    System.out.println("Available Balance is : " + checkBalance.getBalance());
                }
            }
            break;
            case 2 :
            {
                System.out.println("Please Enter Your Account Number");
                int accountNumber = c1.sc.nextInt();
                System.out.println("Enter The amount You want to Debit");
                int amount = c1.sc.nextInt();
                DebitMoney debitMoney = new DebitMoney(accountNumber, amount);
                debitMoney.debitMoney();
            }
            break;
            case 3 :
            {
                System.out.println("Please Enter Your Account Number");
                int accountNumber = c1.sc.nextInt();
                System.out.println("Enter The Amount You Want to Credit");
                int amount = c1.sc.nextInt();
                CreditMoney creditMoney = new CreditMoney(accountNumber, amount);
                creditMoney.creditMoney();
            }
            break;
            case 4 :
            {
                System.out.println("Enter Your Account Number");
                int accountNumber = c1.sc.nextInt();
                System.out.println("Enter Receivers Account Number");
                int receiversAccountNumber  = c1.sc.nextInt();
                System.out.println("Enter the amount You wants to Transfer");
                int amount = c1.sc.nextInt();
                TransferMoney transfer = new TransferMoney(accountNumber, receiversAccountNumber, amount);
                transfer.transferMoney();
            }
            break;
            default:
                System.out.println("Choose A Valid Option ! ");
        }
    }
}
