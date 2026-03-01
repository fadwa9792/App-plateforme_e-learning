package dao;


import db.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Cours;

public class CoursDAO {

    public int create(Cours cours) throws Exception {
        String sql = "INSERT INTO cours(titre, categorie, duree_heures) VALUES (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cours.getTitre());
            ps.setString(2, cours.getCategorie());
            ps.setInt(3, cours.getDureeHeures());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean update(Cours cours) throws Exception {
        String sql = "UPDATE cours SET titre=?, categorie=?, duree_heures=? WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cours.getTitre());
            ps.setString(2, cours.getCategorie());
            ps.setInt(3, cours.getDureeHeures());
            ps.setInt(4, cours.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM cours WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public Cours findById(int id) throws Exception {
        String sql = "SELECT * FROM cours WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cours(
                            rs.getInt("id"),
                            rs.getString("titre"),
                            rs.getString("categorie"),
                            rs.getInt("duree_heures")
                    );
                }
            }
        }
        return null;
    }

    public List<Cours> findAll() throws Exception {
        List<Cours> list = new ArrayList<>();
        String sql = "SELECT * FROM cours ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Cours(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("categorie"),
                        rs.getInt("duree_heures")
                ));
            }
        }
        return list;
    }

    public List<Cours> findByCategorie(String categorie) throws Exception {
        List<Cours> list = new ArrayList<>();
        String sql = "SELECT * FROM cours WHERE categorie=? ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categorie);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Cours(
                            rs.getInt("id"),
                            rs.getString("titre"),
                            rs.getString("categorie"),
                            rs.getInt("duree_heures")
                    ));
                }
            }
        }
        return list;
    }
}
