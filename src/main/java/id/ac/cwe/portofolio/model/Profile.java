package id.ac.cwe.portofolio.model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String fotoUrl;
    private String deskripsiSingkat;
    private String email;
    private String githubUrl;
    private String lokasi;
    private String tagline;
    private List<Education> pendidikan;

    public Profile() {
    }

    public Profile(String nama, String nim, String programStudi, String fotoUrl,
                   String deskripsiSingkat, String email, String githubUrl,
                   String lokasi, String tagline, List<Education> pendidikan) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.fotoUrl = fotoUrl;
        this.deskripsiSingkat = deskripsiSingkat;
        this.email = email;
        this.githubUrl = githubUrl;
        this.lokasi = lokasi;
        this.tagline = tagline;
        this.pendidikan = pendidikan;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }

    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }

    public String getDeskripsiSingkat() { return deskripsiSingkat; }
    public void setDeskripsiSingkat(String deskripsiSingkat) { this.deskripsiSingkat = deskripsiSingkat; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }

    public List<Education> getPendidikan() { return pendidikan; }
    public void setPendidikan(List<Education> pendidikan) { this.pendidikan = pendidikan; }
}
