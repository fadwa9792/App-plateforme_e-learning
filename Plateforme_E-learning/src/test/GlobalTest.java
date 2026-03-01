package test;

import dao.ApprenantDAO;
import dao.CoursDAO;
import dao.ProgressionDAO;
import model.Apprenant;
import model.Cours;
import model.Progression;
import model.User;
import service.AuthService;

import java.sql.Date;

public class GlobalTest {

    public static void runAll() throws Exception {

        System.out.println("==================================");
        System.out.println("      GLOBAL TEST - ELEARNING      ");
        System.out.println("==================================\n");

        AuthService auth = new AuthService();

        System.out.println("=== 1) AUTH (REGISTER / LOGIN) ===");
        try {
            int uid = auth.register("admin_test", "1234");
            System.out.println("User created id=" + uid);
        } catch (Exception e) {
            System.out.println("Register skipped: " + e.getMessage());
        }

        try {
            User u = auth.login("admin_test", "1234");
            System.out.println("Login OK: " + u.getUsername());
        } catch (Exception e) {
            System.out.println("Login FAIL: " + e.getMessage());
        }

        System.out.println("\n=== 2) CRUD COURS ===");
        CoursDAO coursDAO = new CoursDAO();
        int coursId = coursDAO.create(new Cours(0, "SQL Avancé", "Base de données", 10));
        System.out.println("Create coursId=" + coursId);

        Cours c = coursDAO.findById(coursId);
        System.out.println("FindById: " + c.getId() + " | " + c.getTitre());

        c.setTitre("SQL Avancé (Update)");
        boolean upC = coursDAO.update(c);
        System.out.println("Update: " + upC);

        System.out.println("FindAll:");
        coursDAO.findAll().forEach(x -> System.out.println(x.getId() + " | " + x.getTitre() + " | " + x.getCategorie()));

        System.out.println("\n=== 3) CRUD APPRENANT ===");
        ApprenantDAO apprenantDAO = new ApprenantDAO();
        int apprenantId = apprenantDAO.create(new Apprenant(0, "Sara", "sara_test@mail.com", Date.valueOf("2025-02-23")));
        System.out.println("Create apprenantId=" + apprenantId);

        Apprenant a = apprenantDAO.findById(apprenantId);
        System.out.println("FindById: " + a.getId() + " | " + a.getNom());

        a.setNom("Sara (Update)");
        boolean upA = apprenantDAO.update(a);
        System.out.println("Update: " + upA);

        System.out.println("FindAll:");
        apprenantDAO.findAll().forEach(x -> System.out.println(x.getId() + " | " + x.getNom() + " | " + x.getEmail()));

        System.out.println("\n=== 4) CRUD PROGRESSION ===");
        ProgressionDAO progressionDAO = new ProgressionDAO();
        int progId = progressionDAO.create(new Progression(0, coursId, apprenantId, Date.valueOf("2025-02-23"), 90));
        System.out.println("Create progressionId=" + progId);

        Progression p = progressionDAO.findById(progId);
        System.out.println("FindById: " + p.getId() + " | score=" + p.getScore());

        p.setScore(95);
        boolean upP = progressionDAO.update(p);
        System.out.println("Update: " + upP);

        System.out.println("FindAll:");
        progressionDAO.findAll().forEach(x -> System.out.println(x.getId() + " | cours=" + x.getCoursId() + " | apprenant=" + x.getApprenantId() + " | score=" + x.getScore()));

        System.out.println("\n=== 5) FILTRAGE / RECHERCHE ===");
        System.out.println("Cours by categorie='Base de données':");
        coursDAO.findByCategorie("Base de données").forEach(x -> System.out.println(x.getId() + " | " + x.getTitre()));

        System.out.println("\nApprenant search nom contains 'Sara':");
        apprenantDAO.searchByNom("Sara").forEach(x -> System.out.println(x.getId() + " | " + x.getNom()));

        System.out.println("\nProgression score >= 70:");
        progressionDAO.findByMinScore(70).forEach(x -> System.out.println(x.getId() + " | score=" + x.getScore()));

        System.out.println("\n=== 6) STATS (AVG SCORE BY COURS) ===");
        progressionDAO.avgScoreByCours().forEach((titre, avg) ->
                System.out.println(titre + " => " + avg)
        );

        System.out.println("\n=== 7) CLEANUP (OPTIONNEL) ===");
        boolean delProg = progressionDAO.delete(progId);
        boolean delAppr = apprenantDAO.delete(apprenantId);
        boolean delCours = coursDAO.delete(coursId);

        System.out.println("Delete progression: " + delProg);
        System.out.println("Delete apprenant: " + delAppr);
        System.out.println("Delete cours: " + delCours);

        System.out.println("\n✅ GLOBAL TEST FINISHED");
    }
}