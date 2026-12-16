import { useEffect, useState } from "react";
import api from "../api/axios";

const cards = [
    ["totalEmployees", "Total Employees"],
    ["activeEmployees", "Active Employees"],
    ["totalDepartments", "Departments"],
    ["presentToday", "Present Today"],
    ["pendingLeaves", "Pending Leaves"],
    ["totalPayrollRecords", "Payroll Records"],
    ["openJobs", "Open Jobs"],
    ["totalApplications", "Applications"]
];

export default function Dashboard() {
    const [data, setData] = useState({});
    const [error, setError] = useState("");

    useEffect(() => {
        api.get("/dashboard/summary")
            .then(res => setData(res.data))
            .catch(() => setError("Unable to load dashboard data."));
    }, []);

    return (
        <div className="page-container">
            <div className="page-heading">
                <h1>Dashboard</h1>
                <p>Human Resource Management Overview</p>
            </div>

            {error && <p className="error-message">{error}</p>}

            <div className="stats-grid">
                {cards.map(([key, label]) => (
                    <div className="stat-card" key={key}>
                        <h3>{label}</h3>
                        <h2>{data[key] ?? "..."}</h2>
                    </div>
                ))}
            </div>
        </div>
    );
}