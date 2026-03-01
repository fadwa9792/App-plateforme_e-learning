package model;

import java.sql.Date;

public class Progression {

    private int id;
    private int coursId;
    private int apprenantId;
    private Date dateProgression;
    private double score;

    public Progression() {}

    public Progression(int id, int coursId, int apprenantId, Date dateProgression, double score) {
        this.id = id;
        this.coursId = coursId;
        this.apprenantId = apprenantId;
        this.dateProgression = dateProgression;
        this.score = score;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCoursId() { return coursId; }
    public void setCoursId(int coursId) { this.coursId = coursId; }

    public int getApprenantId() { return apprenantId; }
    public void setApprenantId(int apprenantId) { this.apprenantId = apprenantId; }

    public Date getDateProgression() { return dateProgression; }
    public void setDateProgression(Date dateProgression) { this.dateProgression = dateProgression; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
}