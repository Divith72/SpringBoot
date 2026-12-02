
const API = "http://localhost:8880";


const $ = (id) => document.getElementById(id);

function toast(msg, type = "success") {
    const el = $("toast");
    el.textContent = msg;
    el.className = `toast show ${type}`;
    clearTimeout(el._t);
    el._t = setTimeout(() => (el.className = "toast"), 2500);
}

async function apiFetch(path, options = {}) {
    const res = await fetch(`${API}${path}`, {
        headers: { "Content-Type": "application/json" },
        ...options,
    });

    if (!res.ok) {
        let errMsg = `HTTP ${res.status}`;
        try {
            const data = await res.json();
            errMsg = data.message || data.error || errMsg;
        } catch { /* ignore */ }
        throw new Error(errMsg);
    }

    // 204 No Content
    if (res.status === 204) return null;

    return res.json();
}

// ============================================================
// STATE
// ============================================================
let authors = [];
let books = [];

// ============================================================
// AUTHORS
// ============================================================
async function loadAuthors() {
    try {
        authors = await apiFetch("/authors");
        renderAuthors();
        renderAuthorDropdown();
    } catch (e) {
        toast("Failed to load authors: " + e.message, "error");
    }
}

function renderAuthors() {
    const tbody = $("authors-tbody");
    tbody.innerHTML = "";

    if (authors.length === 0) {
        tbody.innerHTML = `<tr><td colspan="4" class="empty">No authors yet. Add one above 👆</td></tr>`;
        return;
    }

    authors.forEach((a) => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${a.id}</td>
            <td>${escapeHtml(a.name)}</td>
            <td>${escapeHtml(a.email)}</td>
            <td>
                <div class="actions">
                    <button class="edit" onclick="editAuthor(${a.id})">Edit</button>
                    <button class="danger" onclick="deleteAuthor(${a.id})">Delete</button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

function renderAuthorDropdown() {
    const sel = $("book-author");
    const current = sel.value;
    sel.innerHTML = `<option value="">-- Select Author --</option>`;
    authors.forEach((a) => {
        const opt = document.createElement("option");
        opt.value = a.id;
        opt.textContent = `${a.name} (${a.email})`;
        sel.appendChild(opt);
    });
    sel.value = current;
}

$("author-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const id = $("author-id").value;
    const body = {
        name: $("author-name").value.trim(),
        email: $("author-email").value.trim(),
    };

    try {
        if (id) {
            await apiFetch(`/authors/${id}`, { method: "PUT", body: JSON.stringify(body) });
            toast("Author updated ✅");
        } else {
            await apiFetch("/authors", { method: "POST", body: JSON.stringify(body) });
            toast("Author added ✅");
        }
        resetAuthorForm();
        await loadAuthors();
    } catch (err) {
        toast("Error: " + err.message, "error");
    }
});

function editAuthor(id) {
    const a = authors.find((x) => x.id === id);
    if (!a) return;
    $("author-id").value = a.id;
    $("author-name").value = a.name;
    $("author-email").value = a.email;
    $("author-submit-btn").textContent = "Update Author";
    $("author-cancel-btn").classList.remove("hidden");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function deleteAuthor(id) {
    if (!confirm("Delete this author? Their books will also be deleted.")) return;
    try {
        await apiFetch(`/authors/${id}`, { method: "DELETE" });
        toast("Author deleted 🗑️");
        await loadAuthors();
        await loadBooks();
    } catch (e) {
        toast("Error: " + e.message, "error");
    }
}

function resetAuthorForm() {
    $("author-form").reset();
    $("author-id").value = "";
    $("author-submit-btn").textContent = "Add Author";
    $("author-cancel-btn").classList.add("hidden");
}

$("author-cancel-btn").addEventListener("click", resetAuthorForm);


async function loadBooks() {
    try {
        books = await apiFetch("/books");
        renderBooks();
    } catch (e) {
        toast("Failed to load books: " + e.message, "error");
    }
}

function renderBooks() {
    const tbody = $("books-tbody");
    tbody.innerHTML = "";

    if (books.length === 0) {
        tbody.innerHTML = `<tr><td colspan="7" class="empty">No books yet. Add one above 👆</td></tr>`;
        return;
    }

    books.forEach((b) => {
        // Note: Jackson with isAvailable boolean → "available" key by default
        const available = b.available ?? b.isAvailable;
        const authorName = b.author?.name ?? "—";
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${b.id}</td>
            <td>${escapeHtml(b.title)}</td>
            <td>$${Number(b.price).toFixed(2)}</td>
            <td>${b.publishedYear}</td>
            <td>
                <span class="badge ${available ? "yes" : "no"}">
                    ${available ? "Yes" : "No"}
                </span>
            </td>
            <td>${escapeHtml(authorName)}</td>
            <td>
                <div class="actions">
                    <button class="edit" onclick="editBook(${b.id})">Edit</button>
                    <button class="danger" onclick="deleteBook(${b.id})">Delete</button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

$("book-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const id = $("book-id").value;
    const authorId = $("book-author").value;

    if (!authorId) {
        toast("Please select an author", "error");
        return;
    }

    const body = {
        title: $("book-title").value.trim(),
        price: parseFloat($("book-price").value),
        publishedYear: parseInt($("book-year").value),
        isAvailable: $("book-available").checked,
    };

    try {
        if (id) {
            await apiFetch(`/books/${id}`, { method: "PUT", body: JSON.stringify(body) });
            toast("Book updated ✅");
        } else {
            await apiFetch(`/books/author/${authorId}`, {
                method: "POST",
                body: JSON.stringify(body),
            });
            toast("Book added ✅");
        }
        resetBookForm();
        await loadBooks();
    } catch (err) {
        toast("Error: " + err.message, "error");
    }
});

function editBook(id) {
    const b = books.find((x) => x.id === id);
    if (!b) return;
    $("book-id").value = b.id;
    $("book-title").value = b.title;
    $("book-price").value = b.price;
    $("book-year").value = b.publishedYear;
    $("book-available").checked = b.available ?? b.isAvailable;
    if (b.author?.id) $("book-author").value = b.author.id;
    $("book-submit-btn").textContent = "Update Book";
    $("book-cancel-btn").classList.remove("hidden");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function deleteBook(id) {
    if (!confirm("Delete this book?")) return;
    try {
        await apiFetch(`/books/${id}`, { method: "DELETE" });
        toast("Book deleted 🗑️");
        await loadBooks();
    } catch (e) {
        toast("Error: " + e.message, "error");
    }
}

function resetBookForm() {
    $("book-form").reset();
    $("book-id").value = "";
    $("book-submit-btn").textContent = "Add Book";
    $("book-cancel-btn").classList.add("hidden");
}

$("book-cancel-btn").addEventListener("click", resetBookForm);


function escapeHtml(str) {
    if (str === undefined || str === null) return "";
    return String(str)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}


(async function init() {
    await loadAuthors();
    await loadBooks();
})();