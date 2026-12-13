package com.example.PlayerStats;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Player {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @NotBlank public String name;
    @NotBlank public String club;
    @NotBlank public String nationality;
    @NotBlank public String position;
    @NotBlank public String season;
    @PositiveOrZero public int appearances;
    @PositiveOrZero public int goals;
    @PositiveOrZero public int assists;
    @PositiveOrZero public int minutes;
    protected Player() {}
    public Player(String name, String club, String nationality, String position, String season, int appearances, int goals, int assists, int minutes) {
        this.name=name; this.club=club; this.nationality=nationality; this.position=position; this.season=season;
        this.appearances=appearances; this.goals=goals; this.assists=assists; this.minutes=minutes;
    }
    public double getGoalsPer90() { return minutes == 0 ? 0 : goals * 90.0 / minutes; }
    public double getAssistsPer90() { return minutes == 0 ? 0 : assists * 90.0 / minutes; }
}
