package main.com.myApp.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;

import main.com.myApp.database.DatabaseOperations;
import main.com.myApp.model.User;

public class UserDaoImpl implements UserDao {

    private DatabaseOperations dbOperations;

    public UserDaoImpl(DatabaseOperations dbOperations) {
        this.dbOperations = dbOperations;
    }
    @Override
    public void save(User user) {
        try {
            Connection conn = dbOperations.getConnection();
            String sql = "INSERT INTO users (first_name, last_name, email, dob, city) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            ps.setDate(4, new java.sql.Date(user.getDob().getTime()));
            ps.setString(5, user.getCity());

            ps.executeUpdate();

            System.out.println(" User data saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
