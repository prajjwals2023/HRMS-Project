
import { useEffect, useState } from "react";
import api from "../api/axios";

export default function Payroll() {
    const [payrolls, setPayrolls] = useState([]);
    const [employees, setEmployees] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const [form, setForm] = useState({
        employeeId: "",
        month: new Date().getMonth() + 1,
        year: new Date().getFullYear(),
        basicSalary: "",
        allowances: "0",
        deductions: "0",
    });

    const loadData = async () => {
        try {
            const [payrollResponse, employeeResponse] = await Promise.all([
                api.get("/payroll"),
                api.get("/employees"),
            ]);
            setPayrolls(payrollResponse.data);
            setEmployees(employeeResponse.data);
            setError("");
        } catch (err) {
            console.error("Payroll loading error:", err);
            setError("Unable to load payroll records.");
        }
    };

    useEffect(() => {
        loadData();
    }, []);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const netSalary =
        Number(form.basicSalary || 0) +
        Number(form.allowances || 0) -
        Number(form.deductions || 0);

    const createPayroll = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/payroll", {
                employeeId: Number(form.employeeId),
                month: Number(form.month),
                year: Number(form.year),
                basicSalary: Number(form.basicSalary),
                allowances: Number(form.allowances),
                deductions: Number(form.deductions),
            });

            alert("Payroll created successfully!");

            setForm({
                employeeId: "",
                month: new Date().getMonth() + 1,
                year: new Date().getFullYear(),
                basicSalary: "",
                allowances: "0",
                deductions: "0",
            });

            await loadData();
        } catch (err) {
            console.error("Create payroll error:", err);
            setError(err.response?.data?.message || "Unable to create payroll.");
        } finally {
            setLoading(false);
        }
    };

    const markAsPaid = async (id) => {
        if (!window.confirm("Mark this payroll as paid?")) return;

        try {
            await api.put(`/payroll/${id}/pay`);
            alert("Payroll marked as paid!");
            await loadData();
        } catch (err) {
            console.error("Payment update error:", err);
            alert(err.response?.data?.message || "Unable to update payment status.");
        }
    };

    const monthName = (month) =>
        new Date(2000, month - 1).toLocaleString("en", { month: "long" });

    const money = (amount) =>
        `₹${Number(amount || 0).toLocaleString("en-IN")}`;

    return (
        <div>
            <div className="page-heading">
                <h1>Payroll Management</h1>
                <p>Create salary records and manage employee payments.</p>
            </div>

            {error && <div className="error-message">{error}</div>}

            <div className="payroll-summary">
                <div className="payroll-summary-card">
                    <span>Total Payroll Records</span>
                    <h2>{payrolls.length}</h2>
                </div>
                <div className="payroll-summary-card">
                    <span>Pending Payments</span>
                    <h2>
                        {payrolls.filter((p) => p.status === "PENDING").length}
                    </h2>
                </div>
                <div className="payroll-summary-card">
                    <span>Total Net Payroll</span>
                    <h2>
                        {money(payrolls.reduce((sum, p) => sum + Number(p.netSalary || 0), 0))}
                    </h2>
                </div>
            </div>

            <form className="payroll-form" onSubmit={createPayroll}>
                <h2>Create Payroll</h2>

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

                <div className="payroll-grid">
                    <div>
                        <label>Month</label>
                        <select name="month" value={form.month} onChange={handleChange}>
                            {Array.from({ length: 12 }, (_, i) => (
                                <option key={i + 1} value={i + 1}>
                                    {monthName(i + 1)}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div>
                        <label>Year</label>
                        <input
                            type="number"
                            name="year"
                            min="2000"
                            value={form.year}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div>
                        <label>Basic Salary (₹)</label>
                        <input
                            type="number"
                            name="basicSalary"
                            min="1"
                            value={form.basicSalary}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div>
                        <label>Allowances (₹)</label>
                        <input
                            type="number"
                            name="allowances"
                            min="0"
                            value={form.allowances}
                            onChange={handleChange}
                        />
                    </div>

                    <div>
                        <label>Deductions (₹)</label>
                        <input
                            type="number"
                            name="deductions"
                            min="0"
                            value={form.deductions}
                            onChange={handleChange}
                        />
                    </div>
                </div>

                <div className="net-salary-preview">
                    <span>Calculated Net Salary</span>
                    <h2>{money(netSalary)}</h2>
                </div>

                <button type="submit" disabled={loading || netSalary < 0}>
                    {loading ? "Creating..." : "Create Payroll"}
                </button>
            </form>

            <h2 className="payroll-list-heading">Payroll Records</h2>

            <div className="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>Employee</th>
                        <th>Month</th>
                        <th>Basic Salary</th>
                        <th>Allowances</th>
                        <th>Deductions</th>
                        <th>Net Salary</th>
                        <th>Status</th>
                        <th>Payment Date</th>
                        <th>Action</th>
                    </tr>
                    </thead>

                    <tbody>
                    {payrolls.map((payroll) => (
                        <tr key={payroll.id}>
                            <td>{payroll.employeeName}</td>
                            <td>{monthName(payroll.month)} {payroll.year}</td>
                            <td>{money(payroll.basicSalary)}</td>
                            <td>{money(payroll.allowances)}</td>
                            <td>{money(payroll.deductions)}</td>
                            <td><strong>{money(payroll.netSalary)}</strong></td>
                            <td>
                  <span className={`status-badge ${payroll.status?.toLowerCase()}`}>
                    {payroll.status}
                  </span>
                            </td>
                            <td>{payroll.paymentDate || "-"}</td>
                            <td>
                                {payroll.status === "PENDING" ? (
                                    <button
                                        className="approve-btn"
                                        onClick={() => markAsPaid(payroll.id)}
                                    >
                                        Mark Paid
                                    </button>
                                ) : (
                                    "-"
                                )}
                            </td>
                        </tr>
                    ))}

                    {payrolls.length === 0 && (
                        <tr>
                            <td colSpan="9">No payroll records found.</td>
                        </tr>
                    )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
