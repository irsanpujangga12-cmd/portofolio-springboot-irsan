package model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String prodi;
    private String foto;
    private String deskripsi;
    private List<String> pendidikan;
    private String email;
    private String github;

    public Profile(String nama, String nim, String prodi, String foto, String deskripsi,
                   List<String> pendidikan, String email, String github) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
        this.foto = foto;
        this.deskripsi = deskripsi;
        this.pendidikan = pendidikan;
        this.email = email;
        this.github = github;
    }

    // Getter
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getProdi() { return prodi; }
    public String getFoto() { return foto; }
    public String getDeskripsi() { return deskripsi; }
    public List<String> getPendidikan() { return pendidikan; }
    public String getEmail() { return email; }
    public String getGithub() { return github; }
}