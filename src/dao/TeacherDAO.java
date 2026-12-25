package dao;

import database.DBConnection;
import model.Teacher;

import java.sql.*;

public class TeacherDAO {

    public void addTeacher(Teacher t) {
        String sql = "INSERT INTO teachers(name,specialization) VALUES(?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.setString(2, t.getSpecialization());
            ps.executeUpdate();
            System.out.println("Teacher added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTeachers() {
        String sql = "SELECT * FROM teachers";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("specialization")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
