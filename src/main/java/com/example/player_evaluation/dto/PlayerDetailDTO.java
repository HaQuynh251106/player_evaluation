package com.example.player_evaluation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDetailDTO {
    private Integer id;
    private String playerName;
    private String playerAge;
    private String indexName;
    private Float value;
}