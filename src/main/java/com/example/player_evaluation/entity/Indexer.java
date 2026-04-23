package com.example.player_evaluation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "indexer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Indexer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "index_id")
    private Integer indexId;

    private String name;

    @Column(name = "valueMin")
    private Float valueMin;

    @Column(name = "valueMax")
    private Float valueMax;
}