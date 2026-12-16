
import { useEffect, useState } from "react";
import api from "../api/axios";

export default function LeaveManagement() {
    const [leaves, setLeaves] = useState([]);
    const [employees, setEmployees] = useState([]);
    const [form, setForm] = useState({
        employeeId: "",
        leaveType: "CASUAL",
        startDate: "",
        endDate: "",
        reason: "",
    });
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const loadData = async () => {
        try {
            const [leaveResponse, employeeResponse] = await Promise.all([
                api.get("/leaves"),
                api.get("/employees"),
            ]);

            setLeaves(leaveResponse.data);
            setEmployees(employeeResponse.data);
        } catch (err) {
            console.error("Leave loading error:", err);
            setError("Unable to load leave applications.");
        }
    };

    useEffect(() => {
        loadData();
    }, []);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const applyLeave = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/leaves", {
                ...form,
                employeeId: Number(form.employeeId),
            });

            alert("Leave application submitted successfully!");

            setForm({
                employeeId: "",
                leaveType: "CASUAL",
                startDate: "",
                endDate: "",
                reason: "",
            });

            await loadData();
        } catch (err) {
            console.error("Apply leave error:", err);
            setError(err.response?.data?.message || "Unable to apply for leave.");
        } finally {
            setLoading(false);
        }
    };

    const updateLeaveStatus = async (id, status) => {
        const remarks = window.prompt("Enter remarks:") || "";

        try {
            await api.put(
                `/leaves/${id}/${status.toLowerCase()}?remarks=${encodeURIComponent(remarks)}`
            );

            alert(`Leave ${status.toLowerCase()} successfully!`);
            await loadData();
        } catch (err) {
            console.error("Leave status update error:", err);
            alert(err.response?.data?.message || "Unable to update leave status.");
        }
    };

    return (
        <div>
            <div className="page-heading">
                <h1>Leave Management</h1>
                <p>Apply for leave and manage employee leave applications.</p>
            </div>

            {error && <div className="error-message">{error}</div>}

            <form className="leave-form" onSubmit={applyLeave}>
                <h2>Apply for Leave</h2>

                <label>Employee</label>
                <select
                    name="employeeId"
                    value={form.employeeId}
                    onChange={handleChange}
                    required
                >
                    <option value="">Select Employee</option>
                    {employees.map((employee) => (
                        <option key={employee.id} value={employee.id}>
                            {employee.fullName}
                        </option>
                    ))}
                </select>

                <label>Leave Type</label>
                <select
                    name="leaveType"
                    value={form.leaveType}
                    onChange={handleChange}
                >
                    <option value="CASUAL">Casual</option>
                    <option value="SICK">Sick</option>
                    <option value="EARNED">Earned</option>
                </select>

                <div className="leave-date-grid">
                    <div>
                        <label>Start Date</label>
                        <input
                            type="date"
                            name="startDate"
                            value={form.startDate}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div>
                        <label>End Date</label>
                        <input
                            type="date"
                            name="endDate"
                            value={form.endDate}
                            onChange={handleChange}
                            min={form.startDate}
                            required
                        />
                    </div>
                </div>

                <label>Reason</label>
                <textarea
                    name="reason"
                    value={form.reason}
                    onChange={handleChange}
                    placeholder="Enter reason for leave"
                    required
                />

                <button type="submit" disabled={loading}>
                    {loading ? "Submitting..." : "Apply for Leave"}
                </button>
            </form>

            <h2 className="leave-list-heading">Leave Applications</h2>

            <div className="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>Employee</th>
                        <th>Leave Type</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Reason</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                    </thead>

                    <tbody>
                    {leaves.map((leave) => (
                        <tr key={leave.id}>
                            <td>{leave.employeeName}</td>
                            <td>{leave.leaveType}</td>
                            <td>{leave.startDate}</td>
                            <td>{leave.endDate}</td>
                            <td>{leave.reason}</td>
                            <td>
                  <span className={`status-badge ${leave.status?.toLowerCase()}`}>
                    {leave.status}
                  </span>
                            </td>
                            <td>
                                {leave.status === "PENDING" ? (
                                    <div className="leave-actions">
                                        <button
                                            className="approve-btn"
                                            onClick={() => updateLeaveStatus(leave.id, "approve")}
                                        >
                                            Approve
                                        </button>
                                        <button
                                            className="reject-btn"
                                            onClick={() => updateLeaveStatus(leave.id, "reject")}
                                        >
                                            Reject
                                        </button>
                                    </div>
                                ) : (
                                    "-"
                                )}
                            </td>
                        </tr>
                    ))}

                    {leaves.length === 0 && (
                        <tr>
                            <td colSpan="7">No leave applications found.</td>
                        </tr>
                    )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
