package model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Judul tidak boleh kosong")
    @Column(nullable = false)
    private String judul;

    @NotBlank(message = "Deskripsi tidak boleh kosong")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String deskripsi;

    @NotBlank(message = "Teknologi tidak boleh kosong")
    @Column(nullable = false)
    private String teknologi;

    public Project() {}

    public Project(Long id, String judul, String deskripsi, String teknologi) {
        this.id = id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.teknologi = teknologi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getTeknologi() { return teknologi; }
    public void setTeknologi(String teknologi) { this.teknologi = teknologi; }
}