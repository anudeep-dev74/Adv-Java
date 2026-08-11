package com.jdbc.class_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertEmployee {
    static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employees";
        String user = "root";
        String password = "anudeep";
        String insertQuery = """
                INSERT INTO employee (id, name, email, salary)
                VALUES (1,'Mahendra', 'mahendra@gmail.com', 45000),
                       (2,'Narendra', 'narendra@gmail.com', 52000),
                       (3,'Sandeep', 'sandeep@gmail.com', 48000),
                       (4,'Ravi', 'ravi@gmail.com', 60000),
                       (5,'Priya', 'priya@gmail.com', 55000),
                       (6,'Kiran', 'kiran@gmail.com', 47000),
                       (7,'Swathi', 'swathi@gmail.com', 65000);
        """;
        try {
            /* Stage - 1 */
            Connection connection = DriverManager.getConnection(url, user, password);
            /* Stage - 2 */
            Statement statement = connection.createStatement();
            /* Stage - 3 */
            int rows = statement.executeUpdate(insertQuery);
            System.out.println(rows + " rows inserted");
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
