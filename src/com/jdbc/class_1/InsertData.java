package com.jdbc.class_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;

public class InsertData {
    static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "anudeep";
        String insertQuery = """
                INSERT INTO student (name, email, age)
                VALUES ('Mahendra', 'mahendra@gmail.com', 23), ('Narendra', 'narendra@gmail.com', 24), ('Sandeep', 'sandeep@gmail.com', 26);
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
