package com.example.uusjalgpall;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import java.time.LocalDate;

@JsonPropertyOrder({
        "id", "name", "nationality", "club", "birthdate", "height",
        "position", "preferredFoot", "speed10m", "speed30m", "masTest", "goals", "assists"
})


@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nationality;
    private String club;
    private LocalDate birthdate;
    private Integer height;
    private String position;
    private String preferredFoot;

    @Column(name = "speed_10m")
    private Double speed10m;

    @Column(name = "speed_30m")
    private Double speed30m;

    private Double masTest;
    private Integer goals;
    private Integer assists;

    public Player() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getClub() { return club; }
    public void setClub(String club) { this.club = club; }

    public LocalDate getBirthdate() { return birthdate; }
    public void setBirthdate(LocalDate birthdate) { this.birthdate = birthdate; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getPreferredFoot() { return preferredFoot; }
    public void setPreferredFoot(String preferredFoot) { this.preferredFoot = preferredFoot; }

    public Double getSpeed10m() { return speed10m; }
    public void setSpeed10m(Double speed10m) { this.speed10m = speed10m; }

    public Double getSpeed30m() { return speed30m; }
    public void setSpeed30m(Double speed30m) { this.speed30m = speed30m; }

    public Double getMasTest() { return masTest; }
    public void setMasTest(Double masTest) { this.masTest = masTest; }

    public Integer getGoals() { return goals; }
    public void setGoals(Integer goals) { this.goals = goals; }

    public Integer getAssists() { return assists; }
    public void setAssists(Integer assists) { this.assists = assists; }
}
