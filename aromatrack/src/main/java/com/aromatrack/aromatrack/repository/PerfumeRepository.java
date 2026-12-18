package com.aromatrack.aromatrack.repository;

import com.aromatrack.aromatrack.model.Perfume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerfumeRepository extends JpaRepository<Perfume, Long> {
    List<Perfume> findByBrandIgnoreCase(String brand);
    List<Perfume> findByStockQuantityLessThanEqual(Integer threshold);
}