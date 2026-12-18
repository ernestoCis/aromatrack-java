package com.aromatrack.aromatrack;

import com.aromatrack.aromatrack.model.Perfume;
import com.aromatrack.aromatrack.repository.PerfumeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class PerfumeRepositoryTest {
    @Autowired
    private PerfumeRepository perfumeRepository;

    @Test
    void shouldSaveAndFindLowStockPerfumes() {
        Perfume p = new Perfume();
        p.setBrand("Dior");
        p.setName("Sauvage");
        p.setConcentration("EDP");
        p.setSizeMl(100);
        p.setPrice(new BigDecimal("145.00"));
        p.setStockQuantity(2);

        perfumeRepository.save(p);

        List<Perfume> lowStock = perfumeRepository.findByStockQuantityLessThanEqual(3);
        assertEquals(1, lowStock.size());
        assertEquals("Sauvage", lowStock.get(0).getName());
    }
}
