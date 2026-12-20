package id.ac.cwe.portofolio.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import id.ac.cwe.portofolio.model.ContactMessage;
import id.ac.cwe.portofolio.model.Education;
import id.ac.cwe.portofolio.model.Profile;
import id.ac.cwe.portofolio.model.Project;
import id.ac.cwe.portofolio.model.Skill;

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
                        "Menempuh pendidikan di bidang rekayasa perangkat lunak dengan mempelajari dasar-dasar pemrograman, pengembangan aplikasi, perancangan sistem informasi, serta desain UI/UX. Terus mengembangkan keterampilan dalam membangun aplikasi dan memahami proses pengembangan perangkat lunak.."
                ),
                new Education(
                        "SMK Negeri 10 Medan",
                        "Desain Komuniksi Visual (DKV)",
                        "2022 - 2025",
                        "**SMK Negeri 10 Medan**\\\n" + //
                                                                "*Desain Komunikasi Visual (DKV) | 2022 – 2025*\n" + //
                                                                "\n" + //
                                                                "Mempelajari berbagai bidang kreatif dalam Desain Komunikasi Visual, meliputi fotografi, videografi, tipografi (typography), desain grafis, serta editing foto dan video. Mengembangkan kemampuan dalam komposisi visual, pengolahan gambar, penyuntingan video, dan penyampaian pesan melalui media visual. Selain itu, memperoleh pengalaman dalam mengembangkan ide kreatif menjadi karya visual yang komunikatif, estetis, dan menarik."
                )
        );

        // =====================================================================
        // [EDIT 2] PROFIL PRIBADI — ganti Nama, NIM, Prodi, Foto, Email, GitHub
        // Jika memakai foto asli: simpan di src/main/resources/static/images/foto.jpg
        // lalu ubah "/images/avatar.svg" menjadi "/images/foto.jpg"
        // =====================================================================
        this.profile = new Profile(
                "Farah Anindya Zahra",
                "202515024",
                "Teknologi Rekayasa Perangkat Lunak",
                "/images/foto.jpeg",
                "Saya adalah mahasiswa D4 Teknologi Rekayasa Perangkat Lunak yang memiliki ketertarikan pada bidang teknologi, desain, dan pengembangan aplikasi. Memiliki latar belakang Desain Komunikasi Visual serta minat dalam UI/UX Design, pemrograman, dan pengembangan web. Saya senang mempelajari hal baru, mengembangkan kreativitas, dan menciptakan solusi digital yang inovatif serta bermanfaat..",
                "farahanindya@mhs.cwe.ac.id",
                "https://github.com/farahanindya-bit",
                "Bekasi, Jawa Barat, Indonesia",
                "Membangun aplikasi web yang tidak hanya berjalan baik di backend, tetapi juga terasa tajam dan berkelas di sisi pengguna.",
                pendidikan
        );

        // =====================================================================
        // [EDIT 3] DAFTAR KEAHLIAN (minimal 5 sesuai petunjuk tugas)
        // =====================================================================
        skills.add(new Skill(1L, "Graphic Design (Desain Grafis)", "Menengah - Mahir", 86,
                "Mampu membuat desain visual yang kreatif, menarik, dan komunikatif."));
        skills.add(new Skill(2L, "UI/UX Design", "Menengah", 82,
                "Memahami dasar perancangan antarmuka dan pengalaman pengguna aplikasi."));
        skills.add(new Skill(3L, "Fotografi & Videografi", "Menengah", 80,
                "Memahami teknik pengambilan foto dan video dengan memperhatikan komposisi visual.."));
        skills.add(new Skill(4L, "Photo & Video Editing", "Mahir", 90,
                "Mampu mengolah dan menyunting foto maupun video agar lebih menarik dan informatif.."));
        skills.add(new Skill(5L, "Programming (Java, HTML & CSS)", "Menengah", 78,
                "Memahami dasar pemrograman serta pembuatan aplikasi dan halaman web."));
        skills.add(new Skill(6L, "Creative Thinking (Berpikir Kreatif)", "Menengah", 80,
                "Mampu mengembangkan ide, menemukan inspirasi, dan menghasilkan solusi kreatif dalam menyelesaikan suatu permasalahan."));

        // =====================================================================
        // [EDIT 4] DAFTAR PROYEK (minimal 3 sesuai petunjuk tugas; 4 tampil 2x2)
        // =====================================================================
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Sawit Lestari Edu UI/UX Design",
                "Merancang prototype aplikasi edukasi digital untuk membantu petani kelapa sawit mempelajari praktik budidaya berkelanjutan berdasarkan standar RSPO dan ISPO.",
                "Figma, UI/UX Design, Prototyping"
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Data Inventory Minimarket",
                "Mengembangkan aplikasi pengelolaan inventaris minimarket untuk mengelola data barang, staf, stok, serta perhitungan harga menggunakan konsep pemrograman berorientasi objek.",
                "Java, OOP, File Handling, NetBeans / VS Code."
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Personal Landing Page",
                "Membuat halaman web pribadi dengan desain bernuansa pink, ilustrasi kucing, dan animasi interaktif untuk menampilkan identitas secara kreatif.",
                "HTML, CSS, JavaScript."
        ));
        projects.add(new Project(
                projectIdGenerator.getAndIncrement(),
                "Aplikasi Prediksi Kebutuhan Pemupukan Kelapa Sawit",
                "Merancang konsep UI/UX aplikasi yang berfokus pada penyajian informasi dan prediksi kebutuhan pemupukan tanaman kelapa sawit.",
                "Figma, UI/UX Design, System Design"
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
