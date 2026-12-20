package id.ac.cwe.portofolio.model;

public class Education {
    private String institusi;
    private String jurusan;
    private String tahun;
    private String keterangan;

    public Education() {
    }

    public Education(String institusi, String jurusan, String tahun, String keterangan) {
        this.institusi = institusi;
        this.jurusan = jurusan;
        this.tahun = tahun;
        this.keterangan = keterangan;
    }

    public String getInstitusi() { return institusi; }
    public void setInstitusi(String institusi) { this.institusi = institusi; }

    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }

    public String getTahun() { return tahun; }
    public void setTahun(String tahun) { this.tahun = tahun; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
}
