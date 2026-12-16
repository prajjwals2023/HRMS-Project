
import { useEffect, useState } from "react";
import api from "../api/axios";

const initialForm = {
    name: "",
    description: "",
    managerName: ""
};

export default function Departments() {
    const [departments, setDepartments] = useState([]);
    const [form, setForm] = useState(initialForm);
    const [editingId, setEditingId] = useState(null);
    const [showForm, setShowForm] = useState(false);
    const [error, setError] = useState("");

    const loadDepartments = async () => {
        try {
            const response = await api.get("/departments");
            setDepartments(response.data);
        } catch (err) {
            console.error("Department loading error:", err);
            setError("Unable to load departments.");
        }
    };

    useEffect(() => {
        loadDepartments();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            if (editingId) {
                await api.put(`/departments/${editingId}`, form);
            } else {
                await api.post("/departments", form);
            }

            await loadDepartments();

            setForm(initialForm);
            setEditingId(null);
            setShowForm(false);
        } catch (err) {
            console.error("Department save error:", err);
            console.error("Backend response:", err.response?.data);

            setError(
                err.response?.data?.message ||
                err.response?.data?.error ||
                "Unable to save department."
            );
        }
    };

    const handleEdit = (department) => {
        setForm({
            name: department.name || "",
            description: department.description || "",
            managerName: department.managerName || ""
        });

        setEditingId(department.id);
        setShowForm(true);
    };

    const handleDelete = async (id) => {
        if (!window.confirm("Delete this department?")) return;

        try {
            await api.delete(`/departments/${id}`);
            await loadDepartments();
        } catch (err) {
            console.error("Department delete error:", err);
            setError("Unable to delete department.");
        }
    };

    return (
        <div>
            <div className="page-heading employee-heading">
                <div>
                    <h1>Department Management</h1>
                    <p>Manage organizational departments</p>
                </div>

                <button onClick={() => {
                    setForm(initialForm);
                    setEditingId(null);
                    setShowForm(!showForm);
                }}>
                    + Add Department
                </button>
            </div>

            {error && <p className="error-message">{error}</p>}

            {showForm && (
                <form className="employee-form" onSubmit={handleSubmit}>
                    <h2>{editingId ? "Edit Department" : "Create Department"}</h2>

                    <div>
                        <label>Department Name</label>
                        <input
                            value={form.name}
                            onChange={e => setForm({ ...form, name: e.target.value })}
                            required
                        />
                    </div>

                    <div>
                        <label>Manager Name</label>
                        <input
                            value={form.managerName}
                            onChange={e => setForm({ ...form, managerName: e.target.value })}
                        />
                    </div>

                    <div className="full-width">
                        <label>Description</label>
                        <textarea
                            value={form.description}
                            onChange={e => setForm({ ...form, description: e.target.value })}
                        />
                    </div>

                    <button type="submit">
                        {editingId ? "Update Department" : "Save Department"}
                    </button>

                    <button type="button" onClick={() => setShowForm(false)}>
                        Cancel
                    </button>
                </form>
            )}

            <div className="department-grid">
                {departments.map(department => (
                    <div className="department-card" key={department.id}>
                        <h2>{department.name}</h2>
                        <p>{department.description || "No description"}</p>
                        <p>
                            <strong>Manager:</strong> {department.managerName || "Not assigned"}
                        </p>

                        <div className="department-actions">
                            <button onClick={() => handleEdit(department)}>Edit</button>
                            <button onClick={() => handleDelete(department.id)}>Delete</button>
                        </div>
                    </div>
                ))}

                {departments.length === 0 && (
                    <p>No departments found. Add your first department.</p>
                )}
            </div>
        </div>
    );
}
