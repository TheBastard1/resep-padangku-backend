package com.mypadangku.resep_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "resep")
public class ModelResep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nama_resep", nullable = false, length = 100)
    private String namaResep;

    @Column(name = "kategori", nullable = false, length = 50)
    private String kategori;

    @Column(name = "deskripsi", columnDefinition = "TEXT")
    private String deskripsi;

    public ModelResep() {
    }

    public ModelResep(Integer id, String namaResep, String kategori, String deskripsi) {
        this.id = id;
        this.namaResep = namaResep;
        this.kategori = kategori;
        this.deskripsi = deskripsi;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNamaResep() {
        return namaResep;
    }

    public void setNamaResep(String namaResep) {
        this.namaResep = namaResep;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
