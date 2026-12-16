
import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../api/axios";

export default function Register() {
    const [form, setForm] = useState({
        name: "",
        email: "",
        password: ""
    });
    const [error, setError] = useState("");
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            await api.post("/auth/register", form);
            alert("Registration successful. Please login.");
            navigate("/login");
        } catch (err) {
            setError(err.response?.data?.message || "Registration failed");
        }
    };

    return (
        <div className="auth-container">
            <form className="auth-card" onSubmit={handleSubmit}>
                <h1>Create Account</h1>
                <p>Join the HRMS Portal</p>

                {error && <div className="error-message">{error}</div>}

                <label>Full Name</label>
                <input
                    value={form.name}
                    placeholder="Enter full name"
                    onChange={e => setForm({ ...form, name: e.target.value })}
                    required
                />

                <label>Email Address</label>
                <input
                    type="email"
                    value={form.email}
                    placeholder="Enter email"
                    onChange={e => setForm({ ...form, email: e.target.value })}
                    required
                />

                <label>Password</label>
                <input
                    type="password"
                    value={form.password}
                    placeholder="Create password"
                    onChange={e => setForm({ ...form, password: e.target.value })}
                    required
                />

                <button type="submit">Register</button>

                <p className="auth-footer">
                    Already registered? <Link to="/login">Login</Link>
                </p>
            </form>
        </div>
    );
}
