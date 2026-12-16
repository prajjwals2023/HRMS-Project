
import { useEffect, useState } from "react";
import api from "../api/axios";

const initialForm = {
    fullName: "",
    email: "",
    phone: "",
    department: "",
    designation: "",
    address: "",
    joiningDate: ""
};

export default function Employees() {
    const [employees, setEmployees] = useState([]);
    const [form, setForm] = useState(initialForm);
    const [editingId, setEditingId] = useState(null);
    const [search, setSearch] = useState("");
    const [showForm, setShowForm] = useState(false);
    const [error, setError] = useState("");

    const loadEmployees = async () => {
        try {
            const response = await api.get("/employees");
            setEmployees(response.data);
            setError("");
        } catch {
            setError("Unable to load employees.");
        }
    };

    useEffect(() => {
        loadEmployees();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            if (editingId) {
                await api.put(`/employees/${editingId}`, form);
            } else {
                await api.post("/employees", form);
            }

            setForm(initialForm);
            setEditingId(null);
            setShowForm(false);
            loadEmployees();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to save employee.");
        }
    };

    const handleEdit = (employee) => {
        setForm({
            fullName: employee.fullName || "",
            email: employee.email || "",
            phone: employee.phone || "",
            department: employee.department || "",
            designation: employee.designation || "",
            address: employee.address || "",
            joiningDate: employee.joiningDate || ""
        });

        setEditingId(employee.id);
        setShowForm(true);
    };

    const handleDelete = async (id) => {
        if (!window.confirm("Delete this employee?")) return;

        try {
            await api.delete(`/employees/${id}`);
            loadEmployees();
        } catch {
            setError("Unable to delete employee.");
        }
    };

    const filteredEmployees = employees.filter(employee =>
        `${employee.fullName} ${employee.email} ${employee.department}`
            .toLowerCase()
            .includes(search.toLowerCase())
    );

    return (
        <div>
            <div className="page-heading employee-heading">
                <div>
                    <h1>Employee Management</h1>
                    <p>Manage your organization's employees</p>
                </div>

                <button onClick={() => {
                    setForm(initialForm);
                    setEditingId(null);
                    setShowForm(!showForm);
                }}>
                    + Add Employee
                </button>
            </div>

            {error && <p className="error-message">{error}</p>}

            {showForm && (
                <form className="employee-form" onSubmit={handleSubmit}>
                    <h2>{editingId ? "Edit Employee" : "Add New Employee"}</h2>

                    {Object.keys(initialForm).map(field => (
                        <div key={field}>
                            <label>{field.replace(/([A-Z])/g, " $1")}</label>
                            <input
                                type={field === "joiningDate" ? "date" : "text"}
                                value={form[field]}
                                onChange={e => setForm({
                                    ...form,
                                    [field]: e.target.value
                                })}
                                required={["fullName", "email", "department", "designation", "joiningDate"].includes(field)}
                            />
                        </div>
                    ))}

                    <button type="submit">
                        {editingId ? "Update Employee" : "Save Employee"}
                    </button>

                    <button type="button" onClick={() => setShowForm(false)}>
                        Cancel
                    </button>
                </form>
            )}

            <input
                className="search-input"
                placeholder="Search employees..."
                value={search}
                onChange={e => setSearch(e.target.value)}
            />

            <div className="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>Employee Code</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Department</th>
                        <th>Designation</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                    </thead>

                    <tbody>
                    {filteredEmployees.map(employee => (
                        <tr key={employee.id}>
                            <td>{employee.employeeCode}</td>
                            <td>{employee.fullName}</td>
                            <td>{employee.email}</td>
                            <td>{employee.department}</td>
                            <td>{employee.designation}</td>
                            <td>
                                    <span className="status-badge">
                                        {employee.employmentStatus || employee.status || "ACTIVE"}
                                    </span>
                            </td>
                            <td>
                                <button onClick={() => handleEdit(employee)}>Edit</button>
                                <button onClick={() => handleDelete(employee.id)}>Delete</button>
                            </td>
                        </tr>
                    ))}

                    {filteredEmployees.length === 0 && (
                        <tr>
                            <td colSpan="7">No employees found.</td>
                        </tr>
                    )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
