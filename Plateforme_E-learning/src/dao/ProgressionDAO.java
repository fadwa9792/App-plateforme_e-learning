package dao;

import db.DbConnection;
import model.Progression;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProgressionDAO {
    public java.util.Map<String, Double> avgScoreByCours() throws Exception {
    String sql =
        "SELECT c.titre, AVG(p.score) AS avg_score " +
        "FROM progression p " +
        "JOIN cours c ON c.id = p.cours_id " +
        "GROUP BY c.id, c.titre " +
        "ORDER BY avg_score DESC";

    java.util.Map<String, Double> map = new java.util.LinkedHashMap<>();

    try (java.sql.Connection cn = db.DbConnection.getConnection();
         java.sql.PreparedStatement ps = cn.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            map.put(rs.getString("titre"), rs.getDouble("avg_score"));
        }
    }
    return map;
}

    public int create(Progression prog) throws Exception {
        String sql = "INSERT INTO progression(cours_id, apprenant_id, date_progression, score) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, prog.getCoursId());
            ps.setInt(2, prog.getApprenantId());
            ps.setDate(3, prog.getDateProgression());
            ps.setDouble(4, prog.getScore());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean update(Progression prog) throws Exception {
        String sql = "UPDATE progression SET cours_id=?, apprenant_id=?, date_progression=?, score=? WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, prog.getCoursId());
            ps.setInt(2, prog.getApprenantId());
            ps.setDate(3, prog.getDateProgression());
            ps.setDouble(4, prog.getScore());
            ps.setInt(5, prog.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM progression WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public Progression findById(int id) throws Exception {
        String sql = "SELECT * FROM progression WHERE id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Progression(
                            rs.getInt("id"),
                            rs.getInt("cours_id"),
                            rs.getInt("apprenant_id"),
                            rs.getDate("date_progression"),
                            rs.getDouble("score")
                    );
                }
            }
        }
        return null;
    }

    public List<Progression> findAll() throws Exception {
        List<Progression> list = new ArrayList<>();
        String sql = "SELECT * FROM progression ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Progression(
                        rs.getInt("id"),
                        rs.getInt("cours_id"),
                        rs.getInt("apprenant_id"),
                        rs.getDate("date_progression"),
                        rs.getDouble("score")
                ));
            }
        }
        return list;
    }

    public List<Progression> findByApprenant(int apprenantId) throws Exception {
        List<Progression> list = new ArrayList<>();
        String sql = "SELECT * FROM progression WHERE apprenant_id=? ORDER BY date_progression DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, apprenantId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Progression(
                            rs.getInt("id"),
                            rs.getInt("cours_id"),
                            rs.getInt("apprenant_id"),
                            rs.getDate("date_progression"),
                            rs.getDouble("score")
                    ));
                }
            }
        }
        return list;
    }

    public List<Progression> findByCours(int coursId) throws Exception {
        List<Progression> list = new ArrayList<>();
        String sql = "SELECT * FROM progression WHERE cours_id=? ORDER BY date_progression DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, coursId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Progression(
                            rs.getInt("id"),
                            rs.getInt("cours_id"),
                            rs.getInt("apprenant_id"),
                            rs.getDate("date_progression"),
                            rs.getDouble("score")
                    ));
                }
            }
        }
        return list;
    }

    public List<Progression> findByMinScore(double minScore) throws Exception {
        List<Progression> list = new ArrayList<>();
        String sql = "SELECT * FROM progression WHERE score >= ? ORDER BY score DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, minScore);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Progression(
                            rs.getInt("id"),
                            rs.getInt("cours_id"),
                            rs.getInt("apprenant_id"),
                            rs.getDate("date_progression"),
                            rs.getDouble("score")
                    ));
                }
            }
        }
        return list;
    }

   
}