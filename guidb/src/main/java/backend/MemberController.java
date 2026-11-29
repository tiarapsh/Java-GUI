package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class MemberController {
    // INSERT
    public static boolean add(Member m) {
        String sql = "INSERT INTO member (name, address, phone_number, member_type, email, registration_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.setString(5, m.getEmail());
            ps.setDate(6, java.sql.Date.valueOf(m.getTanggalDaftar()));
            ps.setString(7, m.getStatus());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error adding data: " + e.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public static ArrayList<Member> getAll() {
        ArrayList<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member ORDER BY id ASC";
        try (Connection conn = ConnectionDB.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone_number"),
                        rs.getString("member_type"),
                        rs.getString("email"),
                        rs.getString("registration_date"),
                        rs.getString("status")));
            }
        } catch (Exception e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
        return list;
    }

    // UPDATE
    public static boolean update(Member m) {
        String sql = "UPDATE member SET name=?, address=?, phone_number=?, member_type=?, email=?, registration_date=?, status=? WHERE id=?";
        try (Connection conn = ConnectionDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.setString(5, m.getEmail());
            ps.setDate(6, java.sql.Date.valueOf(m.getTanggalDaftar()));
            ps.setString(7, m.getStatus());
            ps.setInt(8, m.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error updating data: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public static boolean delete(int id) {
        String sql = "DELETE FROM member WHERE id=?";
        try (Connection conn = ConnectionDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error deleting data: " + e.getMessage());
            return false;
        }
    }
}