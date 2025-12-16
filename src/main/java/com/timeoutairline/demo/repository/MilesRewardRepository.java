package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.MilesReward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MilesRewardRepository extends JpaRepository<MilesReward, Long> {
    @Query("SELECT m FROM MilesReward m WHERE m.client.idClient = ?1 AND YEAR(m.date) = ?2")
    List<MilesReward> findByClientIdAndYear(Long clientId, int year);
}