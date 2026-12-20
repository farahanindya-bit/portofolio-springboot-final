# Portofolio Web Spring Boot & RESTful API (Dark Editorial)

Aplikasi portofolio pribadi interaktif berbasis **Spring Boot 4.2.1**, **Thymeleaf**, dan **RESTful API** dengan tema *dark editorial* (hitam obsidian, tipografi display krem, aksen merah marun/crimson, tekstur film grain, modal CRUD proyek, dan drawer **REST API Lab**).

Dibuat untuk tugas mata kuliah **Pemrograman Terapan — Politeknik Kelapa Sawit Citra Widya Edukasi**.

## Persyaratan
- **Java JDK 21** (atau JDK 17 — ubah `<java.version>21</java.version>` di `pom.xml` menjadi `17`)
- **Apache Maven 3.9+**
- **HTTPie** (`pip install httpie` atau aplikasi desktop dari https://httpie.io/app)

## Cara Menjalankan Aplikasi
1. Ekstrak ZIP ini ke satu folder (langsung berisi `pom.xml`, `README.md`, dan folder `src/` — tanpa folder ganda).
2. Buka folder tersebut di **VS Code** atau **IntelliJ IDEA**.
3. Sesuaikan data pribadi Anda di:
   `src/main/java/id/ac/cwe/portofolio/service/PortfolioService.java`
   (Nama, NIM, Program Studi, Email, GitHub, Lokasi, Pendidikan, Keahlian, Proyek).
4. Untuk mengganti foto profil, simpan file foto Anda (misalnya `foto.jpg`) ke `src/main/resources/static/images/`, lalu ubah `"/images/avatar.svg"` di `PortfolioService.java` menjadi `"/images/foto.jpg"`.
5. Jalankan dari terminal di dalam folder yang memuat `pom.xml`:
   ```bash
   mvn spring-boot:run
   ```
6. Buka browser ke **`http://localhost:8080`**.

> Catatan: Data disimpan di memori (`List`), sehingga proyek baru atau pesan kontak yang ditambahkan saat runtime akan kembali ke data awal saat server direstart.

## Pengujian Endpoint dengan HTTPie
Buka terminal kedua saat aplikasi masih berjalan pada port `8080`:

```bash
# Membaca data
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1

# Menambah, mengubah, dan menghapus
http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"

# Uji kasus gagal (404 dan 400)
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```

## Atribusi Sumber & Aset
Sesuai ketentuan tugas bagian I, cantumkan sumber berikut pada laporan PDF (`NIM_Nama_PortofolioSpringBoot.pdf`):
- Struktur awal proyek, HTML/CSS/JS dark editorial, dan bantuan pengembangan: AI assistant.
- Tipografi web: Google Fonts (`Bebas Neue`, `Instrument Serif`, dan `Plus Jakarta Sans`).
- Framework & pustaka: Spring Boot 4.2.1 (`spring-boot-starter-webmvc`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-validation`, `spring-boot-starter-test`).
