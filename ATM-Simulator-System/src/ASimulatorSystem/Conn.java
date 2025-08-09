package ASimulatorSystem;

import java.sql.*;

public class Conn {
    public Connection c;
    public Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Jp@123_456");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println("Connection Failed:");
            System.out.println(e); // Better logging
        }
    }
}
