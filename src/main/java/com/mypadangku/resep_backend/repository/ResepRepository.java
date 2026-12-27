package com.mypadangku.resep_backend.repository;

import com.mypadangku.resep_backend.model.ModelResep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResepRepository extends JpaRepository<ModelResep, Integer> {
}
