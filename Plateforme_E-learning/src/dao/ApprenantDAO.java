package dao;

import db.DbConnection;
import model.Apprenant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApprenantDAO {

    public int create(Apprenant apprenant) throws Exception {
        String sql = "INSERT INTO apprenant(nom, email, date_inscription) VALUES (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, apprenant.getNom());
            ps.setString(2, apprenant.getEmail());
            ps.setDate(3, apprenant.getDateInscription());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean update(Apprenant apprenant) throws Exception {
        String sql = "UPDATE apprenant SET nom=?, email=?, date_inscription=? WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, apprenant.getNom());
            ps.setString(2, apprenant.getEmail());
            ps.setDate(3, apprenant.getDateInscription());
            ps.setInt(4, apprenant.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM apprenant WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public Apprenant findById(int id) throws Exception {
        String sql = "SELECT * FROM apprenant WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Apprenant(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("email"),
                            rs.getDate("date_inscription")
                    );
                }
            }
        }
        return null;
    }

    public List<Apprenant> findAll() throws Exception {
        List<Apprenant> list = new ArrayList<>();
        String sql = "SELECT * FROM apprenant ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Apprenant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getDate("date_inscription")
                ));
            }
        }
        return list;
    }

    public List<Apprenant> searchByNom(String keyword) throws Exception {
        List<Apprenant> list = new ArrayList<>();
        String sql = "SELECT * FROM apprenant WHERE nom LIKE ? ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Apprenant(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("email"),
                            rs.getDate("date_inscription")
                    ));
                }
            }
        }
        return list;
    }
}