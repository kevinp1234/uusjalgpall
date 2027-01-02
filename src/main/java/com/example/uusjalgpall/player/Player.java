package com.example.uusjalgpall.player;

import com.example.uusjalgpall.playerRecord.PlayerRecord;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@JsonPropertyOrder({
        "id", "name", "nationality", "club", "birthdate", "age",
        "height", "position", "preferredFoot", "imageUrl", "updatedAt", "latestRecord", "records"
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
    private LocalDateTime updatedAt;

    // Player.java
    @Column(length = 500)
    private String imageUrl;

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }



    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("recordDate DESC")
    @JsonManagedReference
    private List<PlayerRecord> records = new ArrayList<>();

    public Player() {}

    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    public int getAge() {
        if (this.birthdate == null) return 0;
        return Period.between(this.birthdate, LocalDate.now()).getYears();
    }

    public PlayerRecord getLatestRecord() {
        return records.stream()
                .max(Comparator.comparing(PlayerRecord::getRecordDate))
                .orElse(null);
    }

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

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<PlayerRecord> getRecords() { return records; }
    public void setRecords(List<PlayerRecord> records) { this.records = records; }
}
