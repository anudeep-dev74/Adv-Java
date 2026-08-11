package com.jdbc.class_1;

import java.sql.*;

public class StudentDetails {
    static void main(String[] args) {
        String URL = "jdbc:mysql://localhost:3306/student";
        String username = "root";
        String password = "anudeep";
        String selectQuery = "select * from student";

        try {
            Connection connection = DriverManager.getConnection(URL, username, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(selectQuery);
            System.out.println("id \t name \t       email \t        age");
            while (resultSet.next()) {
                int id = resultSet.getInt(1);
                String name = resultSet.getString(2);
                String email = resultSet.getString(3);
                int age = resultSet.getInt(4);
                System.out.println(id + " \t " + name + " \t " + email + " \t " + age);
            }
            statement.close();
            resultSet.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
