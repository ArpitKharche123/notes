const form = document.getElementById("customerForm");
const saveBtn = document.getElementById("saveBtn");
const titleEl = document.getElementById("formTitle");
const subEl = document.getElementById("formSub");
const editId = getIdFromUrl();          // null => add mode

/* Mirrors the validation rules in CustomerRequestDto */
const rules = {
  name:  v => v.trim() ? "" : "Name cannot be blank",
  age:   v => (v !== "" && Number(v) >= 16) ? "" : "Minimum age must be 16",
  email: v => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v.trim()) ? "" : "Enter a valid email address",
  phone: v => /^[1-9]\d{9}$/.test(v.trim()) ? "" : "Phone number must be 10 digits",
};

function validateField(name) {
  const input = form.elements[name];
  const msg = rules[name](input.value);
  input.closest(".field").classList.toggle("invalid", !!msg);
  document.getElementById(`${name}-error`).textContent = msg;
  return !msg;
}

Object.keys(rules).forEach(n => {
  form.elements[n].addEventListener("blur", () => validateField(n));
  form.elements[n].addEventListener("input", () => {
    if (form.elements[n].closest(".field").classList.contains("invalid")) validateField(n);
  });
});

async function init() {
  if (!editId) return;                  // add mode: nothing to load
  titleEl.textContent = "Edit customer";
  subEl.textContent = "Update the details below and save your changes.";
  saveBtn.textContent = "Save changes";
  form.classList.add("hidden");
  try {
    const { data: c } = await api.getById(editId);
    form.elements.name.value  = c.name ?? "";
    form.elements.age.value   = c.age ?? "";
    form.elements.email.value = c.email ?? "";
    form.elements.phone.value = c.phone ?? "";
    form.classList.remove("hidden");
  } catch (err) {
    showToast(err.message, "error");
    setTimeout(() => (window.location.href = HOME), 1500);
  }
}

form.addEventListener("submit", async (e) => {
  e.preventDefault();
  const allValid = Object.keys(rules).map(validateField).every(Boolean);
  if (!allValid) return;

  const payload = {
    name:  form.elements.name.value.trim(),
    age:   Number(form.elements.age.value),
    email: form.elements.email.value.trim(),
    phone: Number(form.elements.phone.value.trim()),
  };

  saveBtn.disabled = true;
  const label = saveBtn.textContent;
  saveBtn.textContent = "Saving...";
  try {
    if (editId) {
      const res = await api.update(editId, payload);
      redirectHome(res?.message || "Customer updated successfully");
    } else {
      const res = await api.create(payload);
      redirectHome(res?.message || "Customer created successfully");
    }
  } catch (err) {
    showToast(err.message, "error");
    saveBtn.disabled = false;
    saveBtn.textContent = label;
  }
});

init();
