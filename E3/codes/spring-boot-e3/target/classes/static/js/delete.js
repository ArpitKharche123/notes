const box = document.getElementById("confirmBox");
const detailsEl = document.getElementById("details");
const deleteBtn = document.getElementById("deleteBtn");
const id = getIdFromUrl();

async function init() {
  if (!id) { window.location.href = HOME; return; }
  try {
    const { data: c } = await api.getById(id);
    detailsEl.innerHTML = `
      <div><dt>ID</dt><dd>#${c.id}</dd></div>
      <div><dt>Name</dt><dd>${escapeHtml(c.name)}</dd></div>
      <div><dt>Age</dt><dd>${c.age ?? "-"}</dd></div>
      <div><dt>Email</dt><dd>${escapeHtml(c.email)}</dd></div>
      <div><dt>Phone</dt><dd>${c.phone ?? "-"}</dd></div>`;
    box.classList.remove("hidden");
  } catch (err) {
    showToast(err.message, "error");
    setTimeout(() => (window.location.href = HOME), 1500);
  }
}

deleteBtn.addEventListener("click", async () => {
  deleteBtn.disabled = true;
  deleteBtn.textContent = "Deleting...";
  try {
    await api.remove(id);
    redirectHome("Customer deleted");
  } catch (err) {
    showToast(err.message, "error");
    deleteBtn.disabled = false;
    deleteBtn.textContent = "Yes, delete";
  }
});

init();
