package com.imane.can2025app;

public class Match {
    private int id;
    private String team1;
    private String team2;
    private String date;
    private String stadium;

    public Match(int id, String team1, String team2, String date, String stadium) {
        this.id = id;
        this.team1 = team1;
        this.team2 = team2;
        this.date = date;
        this.stadium = stadium;
    }

    public int getId() { return id; }
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public String getDate() { return date; }
    public String getStadium() { return stadium; }

    @Override
    public String toString() {
        // Si les champs sont vides, on affiche un texte par défaut pour éviter le "() at"
        String t1 = team1.isEmpty() ? "?" : team1;
        String t2 = team2.isEmpty() ? "?" : team2;

        return "⚽ " + t1 + " VS " + t2 + "\n📅 " + date + "  |  📍 " + stadium;
    }
}
