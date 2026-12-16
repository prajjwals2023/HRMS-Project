
import { useEffect, useState } from "react";
import api from "../api/axios";

export default function Performance() {
    const [reviews, setReviews] = useState([]);
    const [employees, setEmployees] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const [form, setForm] = useState({
        employeeId: "",
        reviewerName: "",
        reviewPeriod: "",
        rating: "GOOD",
        strengths: "",
        areasForImprovement: "",
        feedback: "",
    });

    const loadData = async () => {
        try {
            const [reviewResponse, employeeResponse] = await Promise.all([
                api.get("/performance-reviews"),
                api.get("/employees"),
            ]);

            setReviews(reviewResponse.data);
            setEmployees(employeeResponse.data);
            setError("");
        } catch (err) {
            console.error("Performance loading error:", err);
            setError("Unable to load performance reviews.");
        }
    };

    useEffect(() => {
        const fetchData = async () => {
            await loadData();
        };

        fetchData();
    }, []);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const createReview = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/performance-reviews", {
                ...form,
                employeeId: Number(form.employeeId),
            });

            alert("Performance review created successfully!");

            setForm({
                employeeId: "",
                reviewerName: "",
                reviewPeriod: "",
                rating: "GOOD",
                strengths: "",
                areasForImprovement: "",
                feedback: "",
            });

            await loadData();
        } catch (err) {
            console.error("Create review error:", err);
            setError(err.response?.data?.message || "Unable to create performance review.");
        } finally {
            setLoading(false);
        }
    };

    const getRatingClass = (rating) => {
        if (rating === "EXCELLENT") return "excellent";
        if (rating === "GOOD") return "good";
        if (rating === "AVERAGE") return "average";
        return "poor";
    };

    return (
        <div>
            <div className="page-heading">
                <h1>Performance Management</h1>
                <p>Evaluate employee performance and maintain review records.</p>
            </div>

            {error && <div className="error-message">{error}</div>}

            <div className="performance-summary">
                <div className="performance-summary-card">
                    <span>Total Reviews</span>
                    <h2>{reviews.length}</h2>
                </div>
                <div className="performance-summary-card">
                    <span>Excellent Reviews</span>
                    <h2>{reviews.filter((r) => r.rating === "EXCELLENT").length}</h2>
                </div>
                <div className="performance-summary-card">
                    <span>Needs Improvement</span>
                    <h2>{reviews.filter((r) => r.rating === "NEEDS_IMPROVEMENT" || r.rating === "POOR").length}</h2>
                </div>
            </div>

            <form className="performance-form" onSubmit={createReview}>
                <h2>Create Performance Review</h2>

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

                <div className="performance-grid">
                    <div>
                        <label>Reviewer Name</label>
                        <input
                            name="reviewerName"
                            value={form.reviewerName}
                            onChange={handleChange}
                            placeholder="Enter reviewer name"
                            required
                        />
                    </div>

                    <div>
                        <label>Review Period</label>
                        <input
                            name="reviewPeriod"
                            value={form.reviewPeriod}
                            onChange={handleChange}
                            placeholder="Example: Q4 2026"
                            required
                        />
                    </div>
                </div>

                <label>Performance Rating</label>
                <select name="rating" value={form.rating} onChange={handleChange}>
                    <option value="EXCELLENT">Excellent</option>
                    <option value="GOOD">Good</option>
                    <option value="AVERAGE">Average</option>
                    <option value="NEEDS_IMPROVEMENT">Needs Improvement</option>
                    <option value="POOR">Poor</option>
                </select>

                <label>Strengths</label>
                <textarea
                    name="strengths"
                    value={form.strengths}
                    onChange={handleChange}
                    placeholder="Describe employee strengths"
                    required
                />

                <label>Areas for Improvement</label>
                <textarea
                    name="areasForImprovement"
                    value={form.areasForImprovement}
                    onChange={handleChange}
                    placeholder="Describe areas for improvement"
                    required
                />

                <label>Feedback</label>
                <textarea
                    name="feedback"
                    value={form.feedback}
                    onChange={handleChange}
                    placeholder="Enter overall feedback"
                    required
                />

                <button type="submit" disabled={loading}>
                    {loading ? "Saving..." : "Create Review"}
                </button>
            </form>

            <h2 className="performance-list-heading">Performance Reviews</h2>

            <div className="performance-grid-cards">
                {reviews.map((review) => (
                    <div className="performance-review-card" key={review.id}>
                        <div className="performance-card-header">
                            <div>
                                <h3>{review.employeeName}</h3>
                                <p>{review.reviewPeriod}</p>
                            </div>
                            <span className={`rating-badge ${getRatingClass(review.rating)}`}>
                {review.rating?.replaceAll("_", " ")}
              </span>
                        </div>

                        <div className="review-detail">
                            <strong>Reviewer:</strong> {review.reviewerName}
                        </div>

                        <div className="review-detail">
                            <strong>Strengths:</strong>
                            <p>{review.strengths}</p>
                        </div>

                        <div className="review-detail">
                            <strong>Areas for Improvement:</strong>
                            <p>{review.areasForImprovement}</p>
                        </div>

                        <div className="review-detail">
                            <strong>Feedback:</strong>
                            <p>{review.feedback}</p>
                        </div>

                        <div className="review-date">
                            Review Date: {review.reviewDate}
                        </div>
                    </div>
                ))}

                {reviews.length === 0 && (
                    <p>No performance reviews found.</p>
                )}
            </div>
        </div>
    );
}
