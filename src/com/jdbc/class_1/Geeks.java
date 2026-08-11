package com.jdbc.class_1;

import java.sql.*;

public class Geeks {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "anudeep";
        String createQuery = """
                CREATE TABLE student (
                     id INT PRIMARY KEY AUTO_INCREMENT,
                     name VARCHAR(100) NOT NULL,
                     email VARCHAR(100) UNIQUE,
                     age INT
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
