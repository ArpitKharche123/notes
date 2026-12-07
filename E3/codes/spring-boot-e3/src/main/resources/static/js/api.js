/* Shared helpers: REST calls, toast, small utilities */
const API_URL = "/api/v1/customers";
const HOME = "index.html";

/** Wraps fetch; throws Error(message) with a readable message on failure. */
async function request(url, options = {}) {
  let res;
  try {
    res = await fetch(url, {
      headers: { "Content-Type": "application/json" },
      ...options,
    });
  } catch (e) {
    throw new Error("Cannot reach the server. Is the Spring Boot app running?");
  }

  if (!res.ok) {
    let msg = `Request failed (${res.status})`;
    try {
      const body = await res.json();
      if (Array.isArray(body.errors) && body.errors.length) {
        msg = body.errors.map(e => e.defaultMessage || e.message).join(", ");
      } else if (body.message) {
        msg = body.message;
      } else if (res.status === 500) {
        msg = "Server error. The email may already be used by another customer.";
      }
    } catch (_) { /* body was not JSON */ }
    throw new Error(msg);
  }

  // DELETE returns an empty body, so only parse when there is something to parse
  const text = await res.text();
  return text ? JSON.parse(text) : null;
}

/**
 * Backend wraps every response as ApiResponseDto { message, status, data }.
 * Each helper returns the whole envelope; use .data for the payload
 * and .message for the server's success text.
 */
const api = {
  getAll:          ()              => request(API_URL),
  getById:         (id)            => request(`${API_URL}/${id}`),
  getLatest:       ()              => request(`${API_URL}/latest`),
  findByEmailAndAge: (email, age)  => request(
    `${API_URL}/email-and-age?email=${encodeURIComponent(email)}&age=${encodeURIComponent(age)}`),
  create:          (data)          => request(API_URL, { method: "POST", body: JSON.stringify(data) }),
  update:          (id, data)      => request(`${API_URL}/${id}`, { method: "PUT", body: JSON.stringify(data) }),
  updateEmail:     (id, email)     => request(`${API_URL}/${id}`, { method: "PATCH", body: JSON.stringify({ email }) }),
  remove:          (id)            => request(`${API_URL}/${id}`, { method: "DELETE" }),
};

/* ---------- Toast ---------- */
function showToast(message, type = "success") {
  let el = document.getElementById("toast");
  if (!el) {
    el = document.createElement("div");
    el.id = "toast";
    el.className = "toast";
    el.setAttribute("role", "status");
    document.body.appendChild(el);
  }
  el.textContent = message;
  el.className = `toast ${type === "error" ? "error" : ""}`;
  requestAnimationFrame(() => el.classList.add("show"));
  clearTimeout(showToast._t);
  showToast._t = setTimeout(() => el.classList.remove("show"), 3200);
}

/** Save a message, go home; home page shows it after redirect. */
function redirectHome(message) {
  try { sessionStorage.setItem("flash", message); } catch (_) {}
  window.location.href = HOME;
}

/* ---------- Utilities ---------- */
function escapeHtml(v) {
  return String(v ?? "").replace(/[&<>"']/g, c => (
    { "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c]
  ));
}

function initials(name) {
  const p = String(name || "?").trim().split(/\s+/);
  return ((p[0]?.[0] || "?") + (p.length > 1 ? p[p.length - 1][0] : "")).toUpperCase();
}

/** Stable colour per customer name */
function avatarColor(name) {
  let h = 0;
  for (const ch of String(name)) h = (h * 31 + ch.charCodeAt(0)) % 360;
  return `hsl(${h} 45% 40%)`;
}

function getIdFromUrl() {
  const id = new URLSearchParams(window.location.search).get("id");
  return id && /^\d+$/.test(id) ? id : null;
}
