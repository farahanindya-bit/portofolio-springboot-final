package id.ac.cwe.portofolio.service;

import id.ac.cwe.portofolio.model.ContactMessage;
import id.ac.cwe.portofolio.model.Education;
import id.ac.cwe.portofolio.model.Profile;
import id.ac.cwe.portofolio.model.Project;
import id.ac.cwe.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();

    private final AtomicLong projectIdGenerator = new AtomicLong(1);
    private final AtomicLong messageIdGenerator = new AtomicLong(1);

    public PortfolioService() {
        // =====================================================================
        // [EDIT 1] RIWAYAT PENDIDIKAN — ganti dengan riwayat pendidikan Anda
        // =====================================================================
        List<Education> pendidikan = List.of(
                new Education(
                        "Politeknik Kelapa Sawit Citra Widya Edukasi",
                        "D4 Teknologi Rekayasa Perangkat Lunak",
                        "2025 - Sekarang",
                        "Semester 3 — fokus pada Pemrograman Terapan, arsitektur MVC, Spring Boot, dan RESTful API."
                ),
                new Education(
                        "SMA/SMK Negeri",
                        "Rekayasa Perangkat Lunak / IPA",
                        "2022 - 2025",
                        "Dasar algoritma, pemrograman web, dan pengembangan proyek kelompok berbasis HTML/CSS."
                )
        );

        // =====================================================================
        // [EDIT 2] PROFIL PRIBADI — ganti Nama, NIM, Prodi, Foto, Email, GitHub
        // Jika memakai foto asli: simpan di src/main/resources/static/images/foto.jpg
        // lalu ubah "/images/avatar.svg" menjadi "/images/foto.jpg"
        // =====================================================================
        this.profile = new Profile(
                "Nama Mahasiswa",
                "2025010001",
                "Teknologi Rekayasa Perangkat Lunak",
                "/images/avatar.svg",
                "Mahasiswa Politeknik Kelapa Sawit Citra Widya Edukasi yang berfokus membangun aplikasi web modern dengan Spring Boot, arsitektur MVC yang rapi, dan RESTful API yang teruji.",
                "mahasiswa@cwe.ac.id",
                "https://github.com/username-anda",
                "Bekasi, Jawa Barat, Indonesia",
                "Membangun aplikasi web yang tidak hanya berjalan baik di backend, tetapi juga terasa tajam dan berkelas di sisi pengguna.",
                pendidikan
        );

        // =====================================================================
        // [EDIT 3] DAFTAR KEAHLIAN (minimal 5 sesuai petunjuk tugas)
        // =====================================================================
        skills.add(new Skill(1L, "Java & Spring Boot", "Menengah - Mahir", 86,
                "Merancang backend modular berbasis arsitektur MVC, service layer, dan auto-configuration."));
        skills.add(new Skill(2L, "RESTful API", "Menengah", 82,
                "Membangun endpoint CRUD berbasis JSON dengan kode status HTTP yang tepat dan konsisten."));
        skills.add(new Skill(3L, "Thymeleaf", "Menengah", 80,
                "Menghubungkan controller Spring Boot dengan template HTML dinamis dan terstruktur."));
        skills.add(new Skill(4L, "HTML5 & CSS3", "Mahir", 90,
                "Merancang antarmuka gelap editorial yang responsif, modern, dan nyaman diakses di berbagai layar."));
        skills.add(new Skill(5L, "Bean Validation", "Menengah", 78,
                "Menjaga kualitas input API dengan anotasi @NotBlank, @Email, serta penanganan error 400."));
        skills.add(new Skill(6L, "HTTPie & Git", "Menengah", 80,
                "Menguji endpoint langsung dari terminal menggunakan HTTPie serta kolaborasi versi lewat GitHub."));

        // =====================================================================
        // [EDIT 4] DAFTAR PROYEK (minimal 3 sesuai petunjuk tugas; 4 tampil 2x2)
        // =====================================================================
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Sistem Inventaris Sawit",
                "Aplikasi web pencatatan stok Tandan Buah Segar (TBS), pupuk, dan distribusi panen berbasis MVC.",
                "Spring Boot, Thymeleaf, MySQL"
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "API Katalog Produk",
                "Layanan RESTful CRUD berbasis JSON lengkap dengan validasi data dan dokumentasi pengujian HTTPie.",
                "Java 21, Spring WebMVC, Validation"
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Portal Absensi Kampus",
                "Prototipe manajemen presensi mahasiswa dan rekap kehadiran harian yang ringkas dan responsif.",
                "Spring Boot, CSS Grid, HTML5"
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Web Portofolio Editorial",
                "Portofolio pribadi bertema gelap dengan integrasi halaman Thymeleaf, REST API Lab, dan CRUD langsung.",
                "Spring Boot 4, Thymeleaf, HTTPie"
        ));
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getAllSkills() {
        return skills;
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Project addProject(Project project) {
        project.setId(projectIdGenerator.getAndIncrement());
        projects.add(project);
        return project;
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        Optional<Project> existingOpt = getProjectById(id);
        if (existingOpt.isPresent()) {
            Project existing = existingOpt.get();
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return Optional.of(existing);
        }
        return Optional.empty();
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveContactMessage(ContactMessage message) {
        message.setId(messageIdGenerator.getAndIncrement());
        message.setWaktuKirim(LocalDateTime.now());
        messages.add(message);
        return message;
    }

    public List<ContactMessage> getAllMessages() {
        return messages;
    }
}
