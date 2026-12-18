package com.aromatrack.aromatrack.controller;

import com.aromatrack.aromatrack.model.Perfume;
import com.aromatrack.aromatrack.repository.PerfumeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
public class PerfumeController {

    @Autowired
    private final PerfumeRepository perfumeRepository;

    public PerfumeController(PerfumeRepository perfumeRepository) {
        this.perfumeRepository = perfumeRepository;
    }

    @GetMapping
    public List<Perfume> getAllPerfumes() {
        return perfumeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Perfume> getPerfumeById(@PathVariable Long id) {
        return perfumeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Perfume> createPerfume(@Valid @RequestBody Perfume perfume) {
        Perfume saved = perfumeRepository.save(perfume);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerfume(@PathVariable Long id) {
        if (!perfumeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        perfumeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
