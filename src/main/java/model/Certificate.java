package model;

public class Certificate {
    private int id;
    private String judul;
    private String penerbit;
    private String tahun;
    private String gambar;
    private String kredensial;
    private String deskripsi;

    public Certificate() {}

    public Certificate(int id, String judul, String penerbit, String tahun, String gambar, String kredensial, String deskripsi) {
        this.id = id;
        this.judul = judul;
        this.penerbit = penerbit;
        this.tahun = tahun;
        this.gambar = gambar;
        this.kredensial = kredensial;
        this.deskripsi = deskripsi;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getPenerbit() { return penerbit; }
    public void setPenerbit(String penerbit) { this.penerbit = penerbit; }

    public String getTahun() { return tahun; }
    public void setTahun(String tahun) { this.tahun = tahun; }

    public String getGambar() { return gambar; }
    public void setGambar(String gambar) { this.gambar = gambar; }

    public String getKredensial() { return kredensial; }
    public void setKredensial(String kredensial) { this.kredensial = kredensial; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}