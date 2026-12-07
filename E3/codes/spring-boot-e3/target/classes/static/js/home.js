const tbody = document.getElementById("customerBody");
const stateBox = document.getElementById("stateBox");
const tableWrap = document.getElementById("tableWrap");
const countEl = document.getElementById("count");

function showSkeleton() {
  tbody.innerHTML = Array.from({ length: 4 }, () =>
    `<tr class="skeleton">${"<td><span></span></td>".repeat(6)}</tr>`).join("");
}

function showState(html) {
  stateBox.innerHTML = html;
  stateBox.classList.remove("hidden");
  tableWrap.classList.add("hidden");
}

function renderRows(customers) {
  tbody.innerHTML = customers.map(c => `
    <tr>
      <td class="num muted">#${c.id}</td>
      <td>
        <div class="person">
          <span class="avatar" style="background:${avatarColor(c.name)}">${escapeHtml(initials(c.name))}</span>
          ${escapeHtml(c.name)}
        </div>
      </td>
      <td><span class="chip">${c.age ?? "-"}</span></td>
      <td>${escapeHtml(c.email)}</td>
      <td class="num">${c.phone ?? "-"}</td>
      <td class="actions">
        <a class="btn btn-sm btn-edit" href="customer-form.html?id=${c.id}">Edit</a>
        <a class="btn btn-sm btn-del" href="delete-customer.html?id=${c.id}">Delete</a>
      </td>
    </tr>`).join("");
}

async function loadCustomers() {
  stateBox.classList.add("hidden");
  tableWrap.classList.remove("hidden");
  showSkeleton();
  try {
    const res = await api.getAll();
    const customers = res.data ?? [];
    countEl.textContent = `${customers.length} ${customers.length === 1 ? "customer" : "customers"}`;
    if (!customers.length) {
      showState(`
        <h3>No customers yet</h3>
        <p>Add your first customer to see them listed here.</p>
        <a class="btn" href="customer-form.html">+ Add customer</a>`);
      return;
    }
    renderRows(customers);
  } catch (err) {
    countEl.textContent = "";
    showState(`
      <h3>Could not load customers</h3>
      <p>${escapeHtml(err.message)}</p>
      <button class="btn" id="retry">Try again</button>`);
    document.getElementById("retry").addEventListener("click", loadCustomers);
  }
}

// Show the message left by the previous operation (save / update / delete)
const flash = sessionStorage.getItem("flash");
if (flash) {
  sessionStorage.removeItem("flash");
  showToast(flash);
}
loadCustomers();
