package id.ac.cwe.portofolio.model;

public class Skill {
    private Long id;
    private String nama;
    private String tingkat;
    private int persentase;
    private String deskripsi;

    public Skill() {
    }

    public Skill(Long id, String nama, String tingkat, int persentase, String deskripsi) {
        this.id = id;
        this.nama = nama;
        this.tingkat = tingkat;
        this.persentase = persentase;
        this.deskripsi = deskripsi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getTingkat() { return tingkat; }
    public void setTingkat(String tingkat) { this.tingkat = tingkat; }

    public int getPersentase() { return persentase; }
    public void setPersentase(int persentase) { this.persentase = persentase; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}
