(() => {
    const toastEl = document.getElementById('toast');
    let toastTimer;

    function showToast(msg) {
        toastEl.textContent = msg;
        toastEl.classList.add('show');
        clearTimeout(toastTimer);
        toastTimer = setTimeout(() => toastEl.classList.remove('show'), 2600);
    }

    async function copyText(text, successMsg) {
        try {
            if (navigator.clipboard && window.isSecureContext) {
                await navigator.clipboard.writeText(text);
            } else {
                const ta = document.createElement('textarea');
                ta.value = text;
                ta.style.position = 'fixed';
                ta.style.opacity = '0';
                document.body.appendChild(ta);
                ta.select();
                document.execCommand('copy');
                document.body.removeChild(ta);
            }
            showToast(successMsg);
        } catch {
            showToast('Gagal menyalin teks');
        }
    }

    function escapeHtml(str = '') {
        return String(str).replace(/[&<>"']/g, m => ({
            '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
        })[m]);
    }

    // Scroll progress bar & subtle hero glow parallax
    const progress = document.getElementById('scrollProgress');
    const heroGlow = document.getElementById('heroGlow');
    window.addEventListener('scroll', () => {
        const doc = document.documentElement;
        const max = doc.scrollHeight - doc.clientHeight;
        const pct = max > 0 ? (doc.scrollTop / max) * 100 : 0;
        progress.style.width = `${Math.min(100, Math.max(0, pct))}%`;
    });

    const hero = document.getElementById('profil');
    if (hero && heroGlow) {
        hero.addEventListener('mousemove', (e) => {
            const rect = hero.getBoundingClientRect();
            const x = ((e.clientX - rect.left) / rect.width - 0.5) * 80;
            const y = ((e.clientY - rect.top) / rect.height - 0.5) * 40;
            heroGlow.style.transform = `translate(calc(-50% + ${x}px), ${y}px)`;
        });
    }

    // Mobile menu
    const menuToggle = document.getElementById('menuToggle');
    const mainNav = document.getElementById('mainNav');
    menuToggle?.addEventListener('click', () => mainNav.classList.toggle('open'));
    document.querySelectorAll('.nav-link').forEach(link =>
        link.addEventListener('click', () => mainNav.classList.remove('open'))
    );

    // Reveal animations & skill bar fills
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (!entry.isIntersecting) return;
            entry.target.classList.add('in');
            entry.target.querySelectorAll('.skill-meter-fill').forEach(bar => {
                bar.style.width = `${bar.dataset.width || 0}%`;
            });
            observer.unobserve(entry.target);
        });
    }, { threshold: 0.14 });
    document.querySelectorAll('.reveal').forEach(el => observer.observe(el));

    // Active nav scroll spy
    const sections = document.querySelectorAll('section[id]');
    const spy = new IntersectionObserver((entries) => {
        entries.forEach(e => {
            if (!e.isIntersecting) return;
            document.querySelectorAll('.nav-link').forEach(a =>
                a.classList.toggle('active', a.getAttribute('href') === `#${e.target.id}`)
            );
        });
    }, { rootMargin: '-40% 0px -50% 0px' });
    sections.forEach(s => spy.observe(s));

    // Copy email
    document.getElementById('copyEmailBtn')?.addEventListener('click', (e) => {
        const email = e.currentTarget.dataset.email;
        copyText(email, 'Email disalin: ' + email);
    });

    // ==================== PROJECT MODAL (LIVE CRUD) ====================
    const modal = document.getElementById('projectModal');
    const detailView = document.getElementById('modalDetailView');
    const projectForm = document.getElementById('projectForm');
    const projectsGrid = document.getElementById('projectsGrid');
    const statProjects = document.getElementById('statProjects');

    let currentProject = null;
    let currentHttpieCmd = '';

    const openModal = () => { modal.hidden = false; };
    const closeModal = () => { modal.hidden = true; };

    document.getElementById('closeProjectModal').addEventListener('click', closeModal);
    document.getElementById('btnCancelForm').addEventListener('click', closeModal);
    modal.addEventListener('click', (e) => { if (e.target === modal) closeModal(); });

    async function loadProjectDetail(id) {
        try {
            const res = await fetch(`/api/projects/${id}`);
            const data = await res.json();
            if (!res.ok) {
                showToast(`HTTP ${res.status}: ${data.error || 'Proyek tidak ditemukan'}`);
                return;
            }
            currentProject = data;
            currentHttpieCmd = `http GET :8080/api/projects/${id}`;
            document.getElementById('modalEyebrow').textContent = `Proyek #${data.id}`;
            document.getElementById('modalHeading').textContent = data.judul;
            document.getElementById('detailStatus').textContent = `GET ${res.status} OK`;
            document.getElementById('detailDesc').textContent = data.deskripsi;
            document.getElementById('detailTech').textContent = data.teknologi;
            document.getElementById('detailJson').textContent = JSON.stringify(data, null, 2);
            detailView.hidden = false;
            projectForm.hidden = true;
            openModal();
        } catch {
            showToast('Gagal mengambil detail proyek dari server');
        }
    }

    projectsGrid.addEventListener('click', (e) => {
        const card = e.target.closest('.project-card');
        if (card) loadProjectDetail(card.dataset.id);
    });
    projectsGrid.addEventListener('keydown', (e) => {
        if (e.key !== 'Enter' && e.key !== ' ') return;
        const card = e.target.closest('.project-card');
        if (card) {
            e.preventDefault();
            loadProjectDetail(card.dataset.id);
        }
    });

    document.getElementById('copyHttpieBtn').addEventListener('click', () => {
        copyText(currentHttpieCmd, 'Perintah HTTPie disalin');
    });

    function clearProjectErrors() {
        ['judul', 'teknologi', 'deskripsi'].forEach(f => {
            document.getElementById(`err-p-${f}`).textContent = '';
            document.getElementById(`p${f[0].toUpperCase()}${f.slice(1)}`).classList.remove('is-invalid');
        });
    }

    document.getElementById('btnAddProject').addEventListener('click', () => {
        currentProject = null;
        clearProjectErrors();
        document.getElementById('modalEyebrow').textContent = 'POST /api/projects';
        document.getElementById('modalHeading').textContent = 'Tambah Proyek Baru';
        document.getElementById('pId').value = '';
        document.getElementById('pJudul').value = '';
        document.getElementById('pTeknologi').value = '';
        document.getElementById('pDeskripsi').value = '';
        detailView.hidden = true;
        projectForm.hidden = false;
        openModal();
    });

    document.getElementById('btnEditMode').addEventListener('click', () => {
        if (!currentProject) return;
        clearProjectErrors();
        document.getElementById('modalEyebrow').textContent = `PUT /api/projects/${currentProject.id}`;
        document.getElementById('modalHeading').textContent = 'Edit Proyek';
        document.getElementById('pId').value = currentProject.id;
        document.getElementById('pJudul').value = currentProject.judul;
        document.getElementById('pTeknologi').value = currentProject.teknologi;
        document.getElementById('pDeskripsi').value = currentProject.deskripsi;
        detailView.hidden = true;
        projectForm.hidden = false;
    });

    function buildCoverHtml(p, idx) {
        const id = escapeHtml(p.id);
        const judul = escapeHtml(p.judul);
        const mode = idx % 4;
        if (mode === 1) {
            return `
                <div class="cover-top"><span>GET /api/projects/${id}</span><span class="cover-pill">JSON</span></div>
                <div class="cover-code">{ <span>"id"</span>: ${id}, <span>"status"</span>: "ok" }</div>
                <div class="cover-footer"><span>Klik untuk detail &amp; edit</span><span>&rarr;</span></div>`;
        }
        if (mode === 2) {
            return `
                <div class="cover-top"><span>PROJECT #${id}</span><span class="cover-pill">MVC</span></div>
                <div class="cover-title">${judul}</div>
                <div class="cover-footer"><span>Klik untuk detail &amp; edit</span><span>&rarr;</span></div>`;
        }
        if (mode === 3) {
            return `
                <div class="cover-top"><span>BUILD #${id}</span><span class="cover-pill">LIVE API</span></div>
                <svg class="cover-spark" viewBox="0 0 220 46" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
                    <polyline points="0,36 28,30 52,34 80,20 108,24 140,11 172,16 220,5" stroke="#DC4A4A" stroke-width="2" fill="none"/>
                    <polygon points="0,36 28,30 52,34 80,20 108,24 140,11 172,16 220,5 220,46 0,46" fill="#B83838" opacity="0.22"/>
                </svg>
                <div class="cover-footer"><span>Klik untuk detail &amp; edit</span><span>&rarr;</span></div>`;
        }
        return `
            <div class="cover-top"><span>CASE #${id}</span><span class="cover-pill">LIVE API</span></div>
            <div class="cover-title">${judul}</div>
            <div class="cover-footer"><span>Klik untuk detail &amp; edit</span><span>&rarr;</span></div>`;
    }

    async function refreshProjects() {
        const res = await fetch('/api/projects');
        const list = await res.json();
        statProjects.textContent = list.length;
        projectsGrid.innerHTML = list.map((p, i) => `
            <article class="project-card reveal in" data-id="${escapeHtml(p.id)}" role="button" tabindex="0">
                <div class="project-cover cover-${i % 4}">${buildCoverHtml(p, i)}</div>
                <div class="project-info">
                    <div class="project-tech">${escapeHtml(p.teknologi)}</div>
                    <h3 class="project-title">${escapeHtml(p.judul)}</h3>
                    <p class="project-desc">${escapeHtml(p.deskripsi)}</p>
                </div>
            </article>
        `).join('');
    }

    projectForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        clearProjectErrors();
        const id = document.getElementById('pId').value;
        const payload = {
            judul: document.getElementById('pJudul').value.trim(),
            teknologi: document.getElementById('pTeknologi').value.trim(),
            deskripsi: document.getElementById('pDeskripsi').value.trim()
        };
        try {
            const res = await fetch(id ? `/api/projects/${id}` : '/api/projects', {
                method: id ? 'PUT' : 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });
            const data = await res.json();
            if (!res.ok) {
                if (data.detail) {
                    Object.entries(data.detail).forEach(([k, v]) => {
                        const errEl = document.getElementById(`err-p-${k}`);
                        const inputEl = document.getElementById(`p${k[0].toUpperCase()}${k.slice(1)}`);
                        if (errEl) errEl.textContent = v;
                        if (inputEl) inputEl.classList.add('is-invalid');
                    });
                }
                showToast(`HTTP ${res.status}: Validasi gagal`);
                return;
            }
            await refreshProjects();
            closeModal();
            showToast(id ? `HTTP 200: Proyek #${id} diperbarui` : 'HTTP 201: Proyek ditambahkan');
        } catch {
            showToast('Gagal terhubung ke server');
        }
    });

    document.getElementById('btnDeleteProject').addEventListener('click', async () => {
        if (!currentProject) return;
        if (!confirm(`Yakin ingin menghapus "${currentProject.judul}"?`)) return;
        try {
            const res = await fetch(`/api/projects/${currentProject.id}`, { method: 'DELETE' });
            if (res.status === 204) {
                await refreshProjects();
                closeModal();
                showToast(`HTTP 204: Proyek #${currentProject.id} dihapus`);
            } else {
                showToast(`Gagal menghapus (HTTP ${res.status})`);
            }
        } catch {
            showToast('Gagal terhubung ke server');
        }
    });

    // ==================== API LAB DRAWER ====================
    const drawer = document.getElementById('apiDrawer');
    const labStatus = document.getElementById('labStatus');
    const labCmd = document.getElementById('labCmd');
    const labOutput = document.getElementById('labOutput');

    const openDrawer = () => { drawer.hidden = false; };
    const closeDrawer = () => { drawer.hidden = true; };

    document.getElementById('openApiLab').addEventListener('click', openDrawer);
    document.getElementById('heroApiBtn').addEventListener('click', openDrawer);
    document.getElementById('closeApiDrawer').addEventListener('click', closeDrawer);
    drawer.addEventListener('click', (e) => { if (e.target === drawer) closeDrawer(); });

    // Close overlays on Escape key
    document.addEventListener('keydown', (e) => {
        if (e.key === 'Escape') {
            if (!modal.hidden) closeModal();
            if (!drawer.hidden) closeDrawer();
        }
    });

    async function runLab(method, path, isInvalid = false) {
        openDrawer();
        const cmd = isInvalid
            ? `http POST :8080${path} nama="" email="salah" pesan=""`
            : `http ${method} :8080${path}`;
        labCmd.textContent = cmd;
        labStatus.textContent = 'Loading...';
        labStatus.className = 'http-badge';

        try {
            const opts = method === 'POST'
                ? { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ nama: '', email: 'salah', pesan: '' }) }
                : { method };
            const res = await fetch(path, opts);
            const body = await res.json();
            labStatus.textContent = `${method} ${res.status} ${res.statusText}`;
            labStatus.className = `http-badge ${res.ok ? 'ok' : 'err'}`;
            labOutput.textContent = JSON.stringify(body, null, 2);
        } catch {
            labStatus.textContent = 'CONNECTION ERROR';
            labStatus.className = 'http-badge err';
            labOutput.textContent = '// Gagal terhubung ke http://localhost:8080';
        }
    }

    document.querySelectorAll('.ep-btn').forEach(btn =>
        btn.addEventListener('click', () => runLab(btn.dataset.method, btn.dataset.path, btn.dataset.bad === '1'))
    );
    document.querySelectorAll('[data-api-trigger]').forEach(btn =>
        btn.addEventListener('click', () => runLab('GET', btn.dataset.apiTrigger))
    );
    document.getElementById('copyLabCmd').addEventListener('click', () => {
        copyText(labCmd.textContent, 'Perintah HTTPie disalin');
    });

    // ==================== CONTACT FORM ====================
    const contactForm = document.getElementById('contactForm');
    const feedback = document.getElementById('contactFeedback');

    contactForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        ['nama', 'email', 'pesan'].forEach(f => {
            document.getElementById(`err-${f}`).textContent = '';
            document.getElementById(`c${f[0].toUpperCase()}${f.slice(1)}`).classList.remove('is-invalid');
        });
        feedback.textContent = 'Mengirim pesan...';
        feedback.className = 'form-feedback';

        const payload = {
            nama: document.getElementById('cNama').value.trim(),
            email: document.getElementById('cEmail').value.trim(),
            pesan: document.getElementById('cPesan').value.trim()
        };

        try {
            const res = await fetch('/api/contact', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });
            const data = await res.json();
            if (res.ok) {
                feedback.textContent = `HTTP ${res.status} — ${data.pesanSistem || 'Pesan diterima.'}`;
                feedback.className = 'form-feedback ok';
                contactForm.reset();
                showToast('Pesan berhasil dikirim (201 Created)');
            } else {
                feedback.textContent = `HTTP ${res.status} — ${data.error || 'Periksa kembali input Anda.'}`;
                feedback.className = 'form-feedback err';
                if (data.detail) {
                    Object.entries(data.detail).forEach(([k, v]) => {
                        const err = document.getElementById(`err-${k}`);
                        const inp = document.getElementById(`c${k[0].toUpperCase()}${k.slice(1)}`);
                        if (err) err.textContent = v;
                        if (inp) inp.classList.add('is-invalid');
                    });
                }
            }
        } catch {
            feedback.textContent = 'Koneksi gagal. Pastikan server berjalan di port 8080.';
            feedback.className = 'form-feedback err';
        }
    });
})();
