package com.eshwar.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.eshwar.registration.RegisterModel;
import com.eshwar.utility.DBConnectoin;

public class PersonDAO implements PresonDAOInterface {

    @Override
    public String insertPerson(RegisterModel rm) {
        String status = "fail";
        String query = "INSERT INTO person (fristname, username, password) VALUES (?, ?, ?)";

        try (Connection con = DBConnectoin.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, rm.getFirstname());
            ps.setString(2, rm.getUsername());
            ps.setString(3, rm.getPassword());

            if (ps.executeUpdate() > 0) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<RegisterModel> getAllPersons() {
        List<RegisterModel> list = new ArrayList<>();
        String query = "SELECT * FROM person";

        try (Connection con = DBConnectoin.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                RegisterModel s = new RegisterModel();
                s.setFirstname(rs.getString("fristname")); // ✅ fixed
                s.setUsername(rs.getString("username"));
                s.setPassword(rs.getString("password"));
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String updatePassword(String username, String password) {

        String status = "fail";
        String sql = "UPDATE person SET password = ? WHERE username = ?";

        try (Connection con = DBConnectoin.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, password);
            ps.setString(2, username);

            if (ps.executeUpdate() > 0) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public RegisterModel verify(String firstname, String password) {
        String query = "SELECT * FROM person WHERE fristname = ? AND password = ?";
        RegisterModel s = null;

        try (Connection con = DBConnectoin.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, firstname);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    s = new RegisterModel();
                    s.setPid(rs.getInt("pid"));
                    s.setFirstname(rs.getString("fristname"));
                    s.setUsername(rs.getString("username"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return s; // ✅ null if not found
    }

    @Override
    public boolean deleteUser(String username, String password) {
        boolean status = false;
        String sql = "DELETE FROM person WHERE username = ? AND password = ?";

        try (Connection con = DBConnectoin.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

	
}
