package com.example.player_evaluation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "player")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_id")
    private Integer playerId;

    private String name;

    @Column(name = "full_name")
    private String fullName;

    private String age;

    @ManyToOne
    @JoinColumn(name = "index_id", referencedColumnName = "index_id")
    private Indexer indexer;
}