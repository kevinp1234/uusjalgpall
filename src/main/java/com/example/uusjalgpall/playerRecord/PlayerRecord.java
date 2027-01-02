package com.example.uusjalgpall.playerRecord;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import com.example.uusjalgpall.player.Player;

import java.time.LocalDate;

@Entity
@Table(name = "player_records")
public class PlayerRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    @JsonBackReference
    private Player player;

    private LocalDate recordDate;

    @Column(name = "speed_10m")
    private Double speed10m;

    @Column(name = "speed_30m")
    private Double speed30m;

    private Double masTest;
    private Integer minutesPlayed;
    private Integer goals;
    private Integer assists;

    public PlayerRecord() {}

    public int getTotalPoints() {
        int g = (this.goals != null) ? this.goals : 0;
        int a = (this.assists != null) ? this.assists : 0;
        return g + a;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }

    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }

    public Double getSpeed10m() { return speed10m; }
    public void setSpeed10m(Double speed10m) { this.speed10m = speed10m; }

    public Double getSpeed30m() { return speed30m; }
    public void setSpeed30m(Double speed30m) { this.speed30m = speed30m; }

    public Double getMasTest() { return masTest; }
    public void setMasTest(Double masTest) { this.masTest = masTest; }

    public Integer getMinutesPlayed() { return minutesPlayed; }
    public void setMinutesPlayed(Integer minutesPlayed) { this.minutesPlayed = minutesPlayed; }

    public Integer getGoals() { return goals; }
    public void setGoals(Integer goals) { this.goals = goals; }

    public Integer getAssists() { return assists; }
    public void setAssists(Integer assists) { this.assists = assists; }
}
