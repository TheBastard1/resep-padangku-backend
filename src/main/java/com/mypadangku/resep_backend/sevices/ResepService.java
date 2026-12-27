package com.mypadangku.resep_backend.sevices;

import com.mypadangku.resep_backend.model.ModelResep;
import com.mypadangku.resep_backend.repository.ResepRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResepService {

    private final ResepRepository resepRepository;

    public ResepService(ResepRepository resepRepository) {
        this.resepRepository = resepRepository;
    }

    public List<ModelResep> getAllResep() {
        return resepRepository.findAll();
    }

    public Optional<ModelResep> getResepById(Integer id) {
        return resepRepository.findById(id);
    }

    public ModelResep createResep(ModelResep resep) {
        resep.setId(null);
        return resepRepository.save(resep);
    }

    public Optional<ModelResep> updateResep(Integer id, ModelResep dataBaru) {
        return resepRepository.findById(id).map(existing -> {
            existing.setNamaResep(dataBaru.getNamaResep());
            existing.setKategori(dataBaru.getKategori());
            existing.setDeskripsi(dataBaru.getDeskripsi());
            return resepRepository.save(existing);
        });
    }

    public boolean deleteResep(Integer id) {
        if (resepRepository.existsById(id)) {
            resepRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
