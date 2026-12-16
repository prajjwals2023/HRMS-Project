import { NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "../context/useAuth";

export default function Sidebar() {
    const { logout } = useAuth();
    const navigate = useNavigate();

    const links = [
        { to: "/dashboard", label: "▦ Dashboard" },
        { to: "/employees", label: "♙ Employees" },
        { to: "/departments", label: "▤ Departments" },
        { to: "/attendance", label: "◷ Attendance" },
        { to: "/leaves", label: "▣ Leave Management" },
        { to: "/payroll", label: "₹ Payroll" },
        { to: "/performance", label: "★ Performance" },
        { to: "/recruitment", label: "▣ Recruitment" }
    ];

    const handleLogout = () => {
        logout();
        navigate("/login");
    };

    return (
        <aside className="sidebar">
            <h2 className="sidebar-logo">HRMS Portal</h2>

            <nav>
                {links.map(item => (
                    <NavLink
                        key={item.to}
                        to={item.to}
                        className="sidebar-link"
                    >
                        {item.label}
                    </NavLink>
                ))}
            </nav>

            <button className="logout-button" onClick={handleLogout}>
                Logout
            </button>
        </aside>
    );
}