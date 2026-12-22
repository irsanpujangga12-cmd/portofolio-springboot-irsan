package service;

import model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {
    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();
    private final ProjectRepository projectRepository;
    private final ContactMessageRepository contactMessageRepository;

    public PortfolioService(ProjectRepository projectRepository,
                            ContactMessageRepository contactMessageRepository) {
        this.projectRepository = projectRepository;
        this.contactMessageRepository = contactMessageRepository;

        // 1. Data Profil Irsan Pujangga
        this.profile = new Profile(
                "Irsan Pujangga",
                "202515029",
                "Teknologi Rekayasa Perangkat Lunak",
                "/images/foto.png",
                "I am a student in the D4 Software Engineering Technology program at the Citra Widya Edukasi Oil Palm Polytechnic. Driven by a strong curiosity about modern technology, I focus on exploring how software can digitize and optimize various industrial processes—particularly within the oil palm plantation sector, which is the core specialization of my institution. My academic journey is fully supported by a scholarship from the Oil Palm Plantation Fund Management Agency (BPDPKS).",
                List.of(
                        "Politeknik Kelapa Sawit Citra Widya Edukasi",
                        "SMKN 2 Pangkalpinang",
                        "SMPN 1 Mendo Barat",
                        "SDN 7 Mendo Barat"
                ),
                "irsanpujangga12@gmail.com",
                "https://github.com/irsanpujangga12-cmd"
        );

        // 2. Data Keahlian (Minimal 5)
        skills.add(new Skill("Java", "Menengah"));
        skills.add(new Skill("Cisco Packet Tracer", "Menengah"));
        skills.add(new Skill("MikroTik", "Menengah"));
        skills.add(new Skill("Spring Boot", "Pemula"));
        skills.add(new Skill("HTML & CSS", "Menengah"));

        // 3. Data Proyek Awal (hanya diisi otomatis jika tabel projects masih kosong)
        if (projectRepository.count() == 0) {
            projectRepository.saveAll(List.of(
                    new Project(null,
                            "Web Portofolio Spring Boot",
                            "Website portofolio pribadi dengan Thymeleaf dan REST API untuk manajemen data proyek serta kontak.",
                            "Java, Spring Boot, Thymeleaf, Bootstrap"),
                    new Project(null,
                            "Simulasi Jaringan",
                            "Perancangan topologi jaringan lokal dan routing antar gedung menggunakan Cisco Packet Tracer.",
                            "Cisco Packet Tracer, Networking"),
                    new Project(null,
                            "Konfigurasi Manajemen Bandwidth",
                            "Pengaturan hotspot, firewall, dan pembagian bandwidth jaringan menggunakan router MikroTik.",
                            "MikroTik, Winbox")
            ));
        }
    }

    public Profile getProfile() { return profile; }
    public List<Skill> getSkills() { return skills; }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project project) {
        project.setId(null); // pastikan selalu dianggap INSERT data baru
        return projectRepository.save(project);
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        return projectRepository.findById(id).map(existing -> {
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return projectRepository.save(existing);
        });
    }

    public boolean deleteProject(Long id) {
        if (projectRepository.existsById(id)) {
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public ContactMessage saveMessage(ContactMessage message) {
        return contactMessageRepository.save(message);
    }

    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAll();
    }

    public java.util.List<Certificate> getCertificates() {
        return java.util.List.of(
            new Certificate(
                1,
                "MTCNA",
                "Mikrotik",
                "2026",
                "/images/sertifikat/sertifikat-1.jpg",
                "",
                "Sertifikat yang dimana saya ambil dengan melakukan pengujian dalam mengerjakan beberapa soal."
            ),
            new Certificate(
                2,
                "CERTIFICATE OF COMPOTENCY ASSESSMENT",
                "SMKN 2 PANGKALPINANG",
                "2025",
                "/images/sertifikat/sertifikat-2.jpeg",
                "",
                "sertifikat uji kompotensi yang saya lakukan dengan pengujian sebagai operator perkakas mesin."
            ),
            new Certificate(
                3,
                "CERTIFICATE MPOMB",
                "POLTEK CWE",
                "2025",
                "/images/sertifikat/sertifikat-3.jpg",
                "",
                "Masa perkenalan dan orientasi mahasiswa baru"
            ),
            new Certificate(
                4,
                "CERTIFICATE NETTAS",
                "HIMA PRODI TRPL",
                "2025",
                "/images/sertifikat/sertifikat-4.jpg",
                "",
                "pada tahun pertama saya mengikuti nettas yang dimana saya masih sebagai peserta."
            ),
            new Certificate(
                5,
                "CERTIFICATE NETTAS",
                "HIMA PRODI TRPL",
                "2026",
                "/images/sertifikat/sertifikat-5.jpeg",
                "",
                "Tahun kedua mengikuti nettas dan tahun sekarang saya menjadi panitia."
            )
        );
    }
}