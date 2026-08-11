package com.jdbc.class_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateEmployee {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employees";
        String user = "root";
        String password = "anudeep";
        String createQuery = """
                CREATE TABLE employee (
                     id INT,
                     name VARCHAR(100),
                     email VARCHAR(100),
                     salary DOUBLE
                )
                """;
        try {
            /* Stage - 1 */
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully");
            /* Stage - 2 */
            Statement statement = connection.createStatement();
            System.out.println("Connected to database successfully");
            statement.executeUpdate(createQuery);
            System.out.println("Create table successfully");
        }catch(SQLException e){
            System.out.println("datbase operation failed");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
