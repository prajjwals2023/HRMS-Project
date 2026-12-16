
import { useEffect, useState } from "react";
import api from "../api/axios";

export default function Recruitment() {
    const [activeTab, setActiveTab] = useState("jobs");
    const [jobs, setJobs] = useState([]);
    const [candidates, setCandidates] = useState([]);
    const [applications, setApplications] = useState([]);
    const [interviews, setInterviews] = useState([]);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const [jobForm, setJobForm] = useState({
        jobTitle: "",
        description: "",
        department: "",
        location: "",
        employmentType: "FULL_TIME",
        vacancies: 1,
        salaryMin: 0,
        salaryMax: 0,
        applicationDeadline: "",
    });

    const [candidateForm, setCandidateForm] = useState({
        fullName: "",
        email: "",
        phone: "",
        resumeUrl: "",
        skills: "",
        experienceYears: 0,
        currentCompany: "",
        highestQualification: "",
    });

    const [applicationForm, setApplicationForm] = useState({
        candidateId: "",
        jobOpeningId: "",
        remarks: "",
    });

    const [interviewForm, setInterviewForm] = useState({
        applicationId: "",
        interviewerName: "",
        interviewDateTime: "",
        interviewType: "ONLINE",
        meetingLink: "",
    });

    const loadData = async () => {
        try {
            const [jobRes, candidateRes, applicationRes, interviewRes] =
                await Promise.all([
                    api.get("/jobs"),
                    api.get("/candidates"),
                    api.get("/job-applications"),
                    api.get("/interviews"),
                ]);

            setJobs(jobRes.data);
            setCandidates(candidateRes.data);
            setApplications(applicationRes.data);
            setInterviews(interviewRes.data);
            setError("");
        } catch (err) {
            console.error("Recruitment loading error:", err);
            setError("Unable to load recruitment data.");
        }
    };

    useEffect(() => {
        const fetchData = async () => {
            await loadData();
        };
        fetchData();
    }, []);

    const updateForm = (setter) => (e) => {
        setter((prev) => ({ ...prev, [e.target.name]: e.target.value }));
    };

    const submitJob = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/jobs", {
                ...jobForm,
                vacancies: Number(jobForm.vacancies),
                salaryMin: Number(jobForm.salaryMin),
                salaryMax: Number(jobForm.salaryMax),
            });

            alert("Job opening created!");
            setJobForm({
                jobTitle: "",
                description: "",
                department: "",
                location: "",
                employmentType: "FULL_TIME",
                vacancies: 1,
                salaryMin: 0,
                salaryMax: 0,
                applicationDeadline: "",
            });
            await loadData();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to create job opening.");
        } finally {
            setLoading(false);
        }
    };

    const submitCandidate = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/candidates", {
                ...candidateForm,
                experienceYears: Number(candidateForm.experienceYears),
            });

            alert("Candidate created!");
            setCandidateForm({
                fullName: "",
                email: "",
                phone: "",
                resumeUrl: "",
                skills: "",
                experienceYears: 0,
                currentCompany: "",
                highestQualification: "",
            });
            await loadData();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to create candidate.");
        } finally {
            setLoading(false);
        }
    };

    const submitApplication = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/job-applications", {
                ...applicationForm,
                candidateId: Number(applicationForm.candidateId),
                jobOpeningId: Number(applicationForm.jobOpeningId),
            });

            alert("Job application created!");
            setApplicationForm({
                candidateId: "",
                jobOpeningId: "",
                remarks: "",
            });
            await loadData();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to create application.");
        } finally {
            setLoading(false);
        }
    };

    const submitInterview = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError("");

        try {
            await api.post("/interviews", {
                ...interviewForm,
                applicationId: Number(interviewForm.applicationId),
            });

            alert("Interview scheduled!");
            setInterviewForm({
                applicationId: "",
                interviewerName: "",
                interviewDateTime: "",
                interviewType: "ONLINE",
                meetingLink: "",
            });
            await loadData();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to schedule interview.");
        } finally {
            setLoading(false);
        }
    };

    const updateApplicationStatus = async (id, status) => {
        try {
            await api.put(
                `/job-applications/${id}/status?status=${status}&remarks=Updated%20from%20HRMS`
            );
            await loadData();
        } catch (err) {
            alert(err.response?.data?.message || "Unable to update application.");
        }
    };

    const updateInterviewResult = async (id, status) => {
        const feedback = window.prompt("Enter interview feedback:");
        if (feedback === null) return;

        const ratingInput = window.prompt("Enter rating from 1 to 5:");
        if (ratingInput === null) return;

        const rating = Number(ratingInput);
        if (!Number.isInteger(rating) || rating < 1 || rating > 5) {
            alert("Rating must be a number from 1 to 5.");
            return;
        }

        try {
            await api.put(
                `/interviews/${id}/result?feedback=${encodeURIComponent(feedback)}&rating=${rating}&status=${status}`
            );
            await loadData();
        } catch (err) {
            alert(err.response?.data?.message || "Unable to update interview.");
        }
    };

    return (
        <div>
            <div className="page-heading">
                <h1>Recruitment Management</h1>
                <p>Manage job openings, candidates, applications and interviews.</p>
            </div>

            {error && <div className="error-message">{error}</div>}

            <div className="recruitment-tabs">
                {[
                    ["jobs", "Job Openings"],
                    ["candidates", "Candidates"],
                    ["applications", "Applications"],
                    ["interviews", "Interviews"],
                ].map(([key, label]) => (
                    <button
                        key={key}
                        className={activeTab === key ? "active" : ""}
                        onClick={() => setActiveTab(key)}
                    >
                        {label}
                    </button>
                ))}
            </div>

            {activeTab === "jobs" && (
                <>
                    <form className="recruitment-form" onSubmit={submitJob}>
                        <h2>Create Job Opening</h2>
                        <div className="recruitment-grid">
                            <input name="jobTitle" placeholder="Job Title" value={jobForm.jobTitle} onChange={updateForm(setJobForm)} required />
                            <input name="department" placeholder="Department" value={jobForm.department} onChange={updateForm(setJobForm)} required />
                            <input name="location" placeholder="Location" value={jobForm.location} onChange={updateForm(setJobForm)} />
                            <select name="employmentType" value={jobForm.employmentType} onChange={updateForm(setJobForm)}>
                                <option value="FULL_TIME">Full Time</option>
                                <option value="PART_TIME">Part Time</option>
                                <option value="CONTRACT">Contract</option>
                                <option value="INTERNSHIP">Internship</option>
                            </select>
                            <input type="number" name="vacancies" min="1" placeholder="Vacancies" value={jobForm.vacancies} onChange={updateForm(setJobForm)} required />
                            <input type="number" name="salaryMin" min="0" placeholder="Minimum Salary" value={jobForm.salaryMin} onChange={updateForm(setJobForm)} />
                            <input type="number" name="salaryMax" min="0" placeholder="Maximum Salary" value={jobForm.salaryMax} onChange={updateForm(setJobForm)} />
                            <input type="date" name="applicationDeadline" value={jobForm.applicationDeadline} onChange={updateForm(setJobForm)} required />
                        </div>
                        <textarea name="description" placeholder="Job Description" value={jobForm.description} onChange={updateForm(setJobForm)} required />
                        <button disabled={loading}>{loading ? "Saving..." : "Create Job"}</button>
                    </form>

                    <h2 className="recruitment-list-heading">Job Openings</h2>
                    <div className="table-container">
                        <table>
                            <thead>
                            <tr><th>Title</th><th>Department</th><th>Location</th><th>Vacancies</th><th>Deadline</th><th>Status</th></tr>
                            </thead>
                            <tbody>
                            {jobs.map((job) => (
                                <tr key={job.id}>
                                    <td>{job.jobTitle}</td><td>{job.department}</td><td>{job.location}</td>
                                    <td>{job.vacancies}</td><td>{job.applicationDeadline}</td><td>{job.status}</td>
                                </tr>
                            ))}
                            {jobs.length === 0 && <tr><td colSpan="6">No jobs found.</td></tr>}
                            </tbody>
                        </table>
                    </div>
                </>
            )}

            {activeTab === "candidates" && (
                <>
                    <form className="recruitment-form" onSubmit={submitCandidate}>
                        <h2>Add Candidate</h2>
                        <div className="recruitment-grid">
                            <input name="fullName" placeholder="Full Name" value={candidateForm.fullName} onChange={updateForm(setCandidateForm)} required />
                            <input type="email" name="email" placeholder="Email" value={candidateForm.email} onChange={updateForm(setCandidateForm)} required />
                            <input name="phone" placeholder="Phone" value={candidateForm.phone} onChange={updateForm(setCandidateForm)} />
                            <input name="resumeUrl" placeholder="Resume URL" value={candidateForm.resumeUrl} onChange={updateForm(setCandidateForm)} />
                            <input name="skills" placeholder="Skills" value={candidateForm.skills} onChange={updateForm(setCandidateForm)} />
                            <input type="number" min="0" name="experienceYears" placeholder="Experience Years" value={candidateForm.experienceYears} onChange={updateForm(setCandidateForm)} />
                            <input name="currentCompany" placeholder="Current Company" value={candidateForm.currentCompany} onChange={updateForm(setCandidateForm)} />
                            <input name="highestQualification" placeholder="Highest Qualification" value={candidateForm.highestQualification} onChange={updateForm(setCandidateForm)} />
                        </div>
                        <button disabled={loading}>{loading ? "Saving..." : "Add Candidate"}</button>
                    </form>

                    <h2 className="recruitment-list-heading">Candidates</h2>
                    <div className="table-container">
                        <table>
                            <thead><tr><th>Name</th><th>Email</th><th>Phone</th><th>Skills</th><th>Experience</th></tr></thead>
                            <tbody>
                            {candidates.map((candidate) => (
                                <tr key={candidate.id}>
                                    <td>{candidate.fullName}</td><td>{candidate.email}</td>
                                    <td>{candidate.phone}</td><td>{candidate.skills}</td>
                                    <td>{candidate.experienceYears} years</td>
                                </tr>
                            ))}
                            {candidates.length === 0 && <tr><td colSpan="5">No candidates found.</td></tr>}
                            </tbody>
                        </table>
                    </div>
                </>
            )}

            {activeTab === "applications" && (
                <>
                    <form className="recruitment-form" onSubmit={submitApplication}>
                        <h2>Create Job Application</h2>
                        <div className="recruitment-grid">
                            <select name="candidateId" value={applicationForm.candidateId} onChange={updateForm(setApplicationForm)} required>
                                <option value="">Select Candidate</option>
                                {candidates.map((c) => <option key={c.id} value={c.id}>{c.fullName}</option>)}
                            </select>
                            <select name="jobOpeningId" value={applicationForm.jobOpeningId} onChange={updateForm(setApplicationForm)} required>
                                <option value="">Select Job</option>
                                {jobs.map((j) => <option key={j.id} value={j.id}>{j.jobTitle}</option>)}
                            </select>
                        </div>
                        <textarea name="remarks" placeholder="Remarks" value={applicationForm.remarks} onChange={updateForm(setApplicationForm)} />
                        <button disabled={loading}>{loading ? "Saving..." : "Create Application"}</button>
                    </form>

                    <h2 className="recruitment-list-heading">Applications</h2>
                    <div className="table-container">
                        <table>
                            <thead><tr><th>Candidate</th><th>Job</th><th>Applied</th><th>Status</th><th>Update Status</th></tr></thead>
                            <tbody>
                            {applications.map((a) => (
                                <tr key={a.id}>
                                    <td>{a.candidateName}</td><td>{a.jobTitle}</td>
                                    <td>{a.appliedAt}</td><td>{a.status}</td>
                                    <td>
                                        <select value={a.status} onChange={(e) => updateApplicationStatus(a.id, e.target.value)}>
                                            {["APPLIED", "UNDER_REVIEW", "SHORTLISTED", "INTERVIEW_SCHEDULED", "SELECTED", "REJECTED"].map((s) => <option key={s} value={s}>{s.replaceAll("_", " ")}</option>)}
                                        </select>
                                    </td>
                                </tr>
                            ))}
                            {applications.length === 0 && <tr><td colSpan="5">No applications found.</td></tr>}
                            </tbody>
                        </table>
                    </div>
                </>
            )}

            {activeTab === "interviews" && (
                <>
                    <form className="recruitment-form" onSubmit={submitInterview}>
                        <h2>Schedule Interview</h2>
                        <div className="recruitment-grid">
                            <select name="applicationId" value={interviewForm.applicationId} onChange={updateForm(setInterviewForm)} required>
                                <option value="">Select Application</option>
                                {applications.map((a) => <option key={a.id} value={a.id}>{a.candidateName} - {a.jobTitle}</option>)}
                            </select>
                            <input name="interviewerName" placeholder="Interviewer Name" value={interviewForm.interviewerName} onChange={updateForm(setInterviewForm)} required />
                            <input type="datetime-local" name="interviewDateTime" value={interviewForm.interviewDateTime} onChange={updateForm(setInterviewForm)} required />
                            <select name="interviewType" value={interviewForm.interviewType} onChange={updateForm(setInterviewForm)}>
                                <option value="ONLINE">Online</option>
                                <option value="IN_PERSON">In Person</option>
                                <option value="PHONE">Phone</option>
                            </select>
                            <input name="meetingLink" placeholder="Meeting Link (optional)" value={interviewForm.meetingLink} onChange={updateForm(setInterviewForm)} />
                        </div>
                        <button disabled={loading}>{loading ? "Scheduling..." : "Schedule Interview"}</button>
                    </form>

                    <h2 className="recruitment-list-heading">Interviews</h2>
                    <div className="table-container">
                        <table>
                            <thead><tr><th>Candidate</th><th>Job</th><th>Interviewer</th><th>Date</th><th>Status</th><th>Result</th></tr></thead>
                            <tbody>
                            {interviews.map((i) => (
                                <tr key={i.id}>
                                    <td>{i.candidateName}</td><td>{i.jobTitle}</td>
                                    <td>{i.interviewerName}</td><td>{i.interviewDateTime}</td><td>{i.status}</td>
                                    <td>
                                        {i.status === "SCHEDULED" ? (
                                            <select defaultValue="" onChange={(e) => {
                                                if (e.target.value) updateInterviewResult(i.id, e.target.value);
                                            }}>
                                                <option value="" disabled>Update result</option>
                                                <option value="COMPLETED">Completed</option>
                                                <option value="CANCELLED">Cancelled</option>
                                            </select>
                                        ) : "-"}
                                    </td>
                                </tr>
                            ))}
                            {interviews.length === 0 && <tr><td colSpan="6">No interviews found.</td></tr>}
                            </tbody>
                        </table>
                    </div>
                </>
            )}
        </div>
    );
}
