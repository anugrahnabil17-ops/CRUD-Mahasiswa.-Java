
package dao;

import config.DatabaseConnection;
import model.Mahasiswa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {

    // CREATE
    public void insert(Mahasiswa m) throws SQLException {

        String sql = "INSERT INTO mahasiswa "
                + "(nim, nama, jurusan, semester) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, m.getNim());
                ps.setString(2, m.getNama());
                ps.setString(3, m.getJurusan());
                ps.setInt(4, m.getSemester());

                ps.executeUpdate();
                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // READ
    public List<Mahasiswa> getAll() throws SQLException {

        List<Mahasiswa> list = new ArrayList<>();

        String sql = "SELECT * FROM mahasiswa";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                list.add(new Mahasiswa(
                    rs.getInt("id"),
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("jurusan"),
                    rs.getInt("semester")
                ));
            }
        }

        return list;
    }

    // UPDATE
    public void update(Mahasiswa m) throws SQLException {

        String sql = "UPDATE mahasiswa SET nama=?, "
                + "jurusan=?, semester=? WHERE nim=?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, m.getNama());
                ps.setString(2, m.getJurusan());
                ps.setInt(3, m.getSemester());
                ps.setString(4, m.getNim());

                ps.executeUpdate();
                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // DELETE
    public void delete(String nim) throws SQLException {

        String sql = "DELETE FROM mahasiswa WHERE nim=?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, nim);

                ps.executeUpdate();
                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
