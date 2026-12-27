package com.mypadangku.resep_backend.controller;

import com.mypadangku.resep_backend.model.ModelResep;
import com.mypadangku.resep_backend.sevices.ResepService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resep")
@CrossOrigin(origins = "*")
public class ResepController {

    private final ResepService resepService;

    public ResepController(ResepService resepService) {
        this.resepService = resepService;
    }

    @GetMapping
    public List<ModelResep> getAll() {
        return resepService.getAllResep();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModelResep> getById(@PathVariable Integer id) {
        return resepService.getResepById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ModelResep> create(@RequestBody ModelResep resep) {
        ModelResep saved = resepService.createResep(resep);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelResep> update(@PathVariable Integer id, @RequestBody ModelResep resep) {
        return resepService.updateResep(id, resep)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        return resepService.deleteResep(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
