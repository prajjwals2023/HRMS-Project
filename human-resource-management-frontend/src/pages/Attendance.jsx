
import { useEffect, useState } from "react";
import api from "../api/axios";

export default function Attendance() {
    const [attendance, setAttendance] = useState([]);
    const [employees, setEmployees] = useState([]);
    const [employeeId, setEmployeeId] = useState("");
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const loadData = async () => {
        try {
            const [attendanceRes, employeesRes] = await Promise.all([
                api.get("/attendance"),
                api.get("/employees")
            ]);

            setAttendance(attendanceRes.data);
            setEmployees(employeesRes.data);
        } catch (err) {
            console.error("Attendance loading error:", err);
            setError("Unable to load attendance records.");
        }
    };

    useEffect(() => {
        loadData();
    }, []);

    const handleAttendance = async (action) => {
        if (!employeeId) {
            setError("Please select an employee.");
            return;
        }

        setError("");
        setLoading(true);

        try {
            await api.post(`/attendance/${action}/${employeeId}`);
            await loadData();
        } catch (err) {
            console.error("Attendance action error:", err);
            setError(
                err.response?.data?.message ||
                err.response?.data?.error ||
                "Unable to process attendance."
            );
        } finally {
            setLoading(false);
        }
    };

    const formatTime = (time) => {
        if (!time) return "--";
        return String(time).substring(0, 5);
    };

    return (
        <div>
            <div className="page-heading">
                <div>
                    <h1>Attendance Management</h1>
                    <p>Track employee attendance and working hours</p>
                </div>
            </div>

            {error && <p className="error-message">{error}</p>}

            <div className="employee-form attendance-form">
                <h2>Mark Attendance</h2>

                <label>Select Employee</label>

                <select
                    value={employeeId}
                    onChange={(e) => setEmployeeId(e.target.value)}
                    required
                >
                    <option value="">Choose Employee</option>
                    {employees.map((employee) => (
                        <option key={employee.id} value={employee.id}>
                            {employee.fullName} - {employee.employeeCode}
                        </option>
                    ))}
                </select>

                <div className="attendance-buttons">
                    <button
                        disabled={loading}
                        onClick={() => handleAttendance("check-in")}
                    >
                        {loading ? "Processing..." : "Check In"}
                    </button>

                    <button
                        disabled={loading}
                        onClick={() => handleAttendance("check-out")}
                    >
                        {loading ? "Processing..." : "Check Out"}
                    </button>
                </div>
            </div>

            <div className="page-heading attendance-list-heading">
                <div>
                    <h2>Attendance Records</h2>
                    <p>Total records: {attendance.length}</p>
                </div>
                <button onClick={loadData}>Refresh</button>
            </div>

            <div className="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>Employee</th>
                        <th>Date</th>
                        <th>Check In</th>
                        <th>Check Out</th>
                        <th>Working Hours</th>
                        <th>Status</th>
                    </tr>
                    </thead>

                    <tbody>
                    {attendance.map((record) => (
                        <tr key={record.id}>
                            <td>{record.employeeName}</td>
                            <td>{record.attendanceDate}</td>
                            <td>{formatTime(record.checkIn)}</td>
                            <td>{formatTime(record.checkOut)}</td>
                            <td>
                                {record.workingMinutes != null
                                    ? `${Math.floor(record.workingMinutes / 60)}h ${record.workingMinutes % 60}m`
                                    : "--"}
                            </td>
                            <td>
                  <span className="status-badge">
                    {record.status}
                  </span>
                            </td>
                        </tr>
                    ))}

                    {attendance.length === 0 && (
                        <tr>
                            <td colSpan="6">No attendance records found.</td>
                        </tr>
                    )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
