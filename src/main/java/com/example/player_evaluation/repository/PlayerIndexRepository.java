package com.example.player_evaluation.repository;

import com.example.player_evaluation.dto.PlayerDetailDTO;
import com.example.player_evaluation.entity.PlayerIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlayerIndexRepository extends JpaRepository<PlayerIndex, Integer> {
    // Câu lệnh JOIN lấy dữ liệu đổ vào DTO để mang sang giao diện
    @Query("SELECT new com.example.player_evaluation.dto.PlayerDetailDTO(pi.id, p.name, p.age, i.name, pi.value) " +
            "FROM PlayerIndex pi JOIN pi.player p JOIN pi.indexer i")
    List<PlayerDetailDTO> getAllPlayerDetails();
}