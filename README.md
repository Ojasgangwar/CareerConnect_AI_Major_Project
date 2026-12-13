# 🚀 CareerConnect AI
### AI-Powered Placement Management & Job Aggregation Platform

CareerConnect AI is an intelligent job discovery and placement management platform designed to connect students, freshers, and job seekers with relevant employment opportunities. The platform combines AI-powered resume analysis, personalized job recommendations, job aggregation, application tracking, and candidate profile management into a unified experience.

Built using React, Java Spring Boot, MySQL, and Python FastAPI, CareerConnect AI aims to simplify the job search and application process while helping candidates discover opportunities aligned with their skills, qualifications, and career goals.

---

## 📌 Project Overview

Traditional job searching requires candidates to visit multiple employment portals, manually compare vacancies, and repeatedly enter their application information.

CareerConnect AI addresses these challenges by providing a centralized platform where candidates can:

- Discover relevant job opportunities.
- Analyze resumes using AI-assisted techniques.
- Receive skill-based job recommendations.
- Explore fresher, internship, and experienced positions.
- Manage their professional profiles.
- Track applications from a unified dashboard.
- Receive application confirmation emails.
- Access genuine job listings from configured external providers.

The platform is designed with a scalable backend architecture and a responsive frontend experience.

---

## ✨ Key Features

### 👤 Candidate Management
- Secure user registration and login.
- JWT-based authentication.
- Candidate profile management.
- Academic information and professional skills.
- Resume upload and management.
- Projects, achievements, certifications, and experience.
- LinkedIn, GitHub, and portfolio links.

### 🤖 AI Resume Analyzer
- Resume text extraction.
- Skill identification.
- Resume-job relevance analysis.
- Skill gap identification.
- Resume-based job recommendations.
- Candidate profile and career alignment.

### 💼 Job Aggregation and Discovery
- Integration-ready architecture for external job providers.
- India-focused job discovery.
- Fresher and internship opportunities.
- Software development and IT vacancies.
- Search by job title, skills, company, and location.
- Job filtering by experience, employment type, and work mode.
- Job source and original application links.
- Duplicate listing prevention.
- Scheduled job synchronization where configured.

### 🎯 Intelligent Job Matching
- Skill-based recommendations.
- Resume-job matching.
- Experience compatibility.
- Education and qualification matching.
- Preferred location matching.
- Matching percentage and skill gap information.

### 📝 Application Management
- Job application submission through supported workflows.
- Candidate application dashboard.
- Application ID generation.
- Application status tracking.
- Application history.
- Archive and restore application functionality.
- Internal and external application workflow distinction.
- Secure application tracking.

### 📧 Email Notifications
- Application submission confirmation.
- Email notifications through configured SMTP.
- Application tracking links.
- Notification configuration and error handling.

### 🛡️ Security
- JWT authentication.
- Password hashing.
- Role-based access control.
- Protected backend APIs.
- Candidate ownership validation.
- Secure environment configuration.
- Input validation.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| React.js | Frontend user interface |
| Java | Backend programming language |
| Spring Boot | REST API and backend services |
| Spring Security | Authentication and authorization |
| MySQL | Relational database |
| Python | AI and resume analysis |
| FastAPI | AI service APIs |
| JWT | Authentication tokens |
| Maven | Java dependency management |
| npm | Frontend dependency management |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

```text
                ┌─────────────────────────┐
                │       Candidate         │
                │       Admin             │
                └────────────┬────────────┘
                             │
                             ▼
                ┌─────────────────────────┐
                │      React Frontend     │
                │                         │
                │ Dashboard               │
                │ Job Search             │
                │ Resume Analyzer         │
                │ Application Tracker    │
                └────────────┬────────────┘
                             │ REST APIs
                             ▼
                ┌─────────────────────────┐
                │   Spring Boot Backend  │
                │                         │
                │ Authentication          │
                │ Job Management          │
                │ Application Management  │
                │ Job Aggregation         │
                │ Email Notifications     │
                └───────┬─────────┬───────┘
                        │         │
                ┌───────▼───┐ ┌───▼────────────┐
                │  MySQL   │ │ Python FastAPI │
                │ Database │ │ AI Resume      │
                │          │ │ Analysis       │
                └──────────┘ └────────────────┘
```

---

## 📂 Project Structure

```text
CareerConnect-AI/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── hooks/
│   │   ├── context/
│   │   ├── assets/
│   │   └── App.jsx
│   ├── package.json
│   └── vite.config.js
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── controllers/
│   │   │   │   └── services/
│   │   │   │   └── repositories/
│   │   │   │   └── entities/
│   │   │   │   └── security/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
│
├── ai-service/
│   ├── app/
│   ├── requirements.txt
│   └── main.py
│
├── database/
│   └── schema.sql
│
├── docs/
│
├── .env.example
├── .gitignore
├── docker-compose.yml
└── README.md
```

*Note: Update this structure to match the actual folders and files in your repository.*

---

## ⚙️ Installation and Setup

### Prerequisites

Install the following:

- Node.js and npm
- Java JDK 17 or compatible version required by your backend
- Maven
- MySQL Server
- Python 3.10+
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/CareerConnect-AI.git
```

```bash
cd CareerConnect-AI
```

### 2. Configure Environment Variables

Create a `.env` file using `.env.example`.

Configure the following values as required:

```env
MYSQL_URL=jdbc:mysql://localhost:3306/careerconnect
MYSQL_USERNAME=your_mysql_username
MYSQL_PASSWORD=your_mysql_password

JWT_SECRET=your_secure_secret

GMAIL_USERNAME=your_email
GMAIL_APP_PASSWORD=your_gmail_app_password

ADZUNA_APP_ID=
ADZUNA_APP_KEY=
JOOBLE_API_KEY=
```

Do not commit actual credentials to GitHub.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE careerconnect;
```

Configure database credentials in your backend environment.

Run the project's database migrations or schema initialization procedure.

### 4. Run the Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend:

```text
http://localhost:5173
```

### 5. Run the Backend

```bash
cd backend
mvn spring-boot:run
```

Backend API:

```text
http://localhost:8080
```

### 6. Run the AI Service

```bash
cd ai-service
python -m venv venv
```

Activate the environment.

Windows:

```bash
venv\Scripts\activate
```

Install dependencies:

```bash
pip install -r requirements.txt
```

Start the service using the entry point configured in your project.

For example, if your application exposes `app` in `main.py`:

```bash
uvicorn main:app --reload --port 8000
```

AI API documentation:

```text
http://localhost:8000/docs
```

---

## 🔄 Job Aggregation

CareerConnect AI is designed to connect with legitimate job providers and authorized job feeds.

Potential integrations include:

- Adzuna
- Jooble
- Remotive
- Greenhouse
- Lever

Provider availability depends on API credentials, permitted access, and configuration.

The system can be configured to synchronize job listings periodically, normalize job records, prevent duplicates, and maintain source-specific information.

**Important:** LinkedIn, Indeed, Naukri, and Internshala integrations require appropriate authorization or permitted access. This repository should not be represented as having operational access to those providers unless the integrations are configured and verified.

---

## 🔐 Security Considerations

- Store secrets in environment variables.
- Never commit API keys or SMTP passwords.
- Protect private APIs using authentication.
- Validate candidate ownership for applications.
- Secure uploaded resumes and documents.
- Validate uploaded file types and sizes.
- Apply appropriate access controls.
- Use HTTPS when deploying publicly.
- Configure production database credentials securely.

---

## 🧪 Testing

Recommended testing areas:

- User registration and authentication.
- Candidate profile management.
- Resume upload and analysis.
- Job search and filtering.
- Job recommendation accuracy.
- Application submission.
- Application tracking.
- Application archive and restore.
- Email delivery.
- API authorization.
- Job synchronization.
- Database persistence.

Run the available frontend and backend test suites before deployment.

---

## 🚀 Future Enhancements

- Advanced semantic resume-job matching.
- Machine learning-based job recommendation.
- Employer and recruiter dashboard.
- Interview scheduling.
- Placement analytics.
- Career guidance assistant.
- Skill gap learning recommendations.
- Real-time application status updates.
- Authorized integrations with additional Indian job portals.
- Cloud deployment and CI/CD.
- Resume optimization assistance.
- AI-powered mock interviews.

---

## 🎓 Academic Project

**Project Name:** CareerConnect AI

**Project Type:** B.Tech Major Project

**Domain:** Artificial Intelligence, Full Stack Development, Job Aggregation, Placement Management

**Purpose:** To develop a centralized intelligent platform that helps candidates discover suitable employment opportunities and manage their job application journey.

---

## 👨‍💻 Author

**OJAS GANGWAR**

B.Tech – Information Technology

Interested in Java Full Stack Development, Artificial Intelligence, Backend Engineering, and Software Development.

---

## 📄 License

This project is intended for educational and portfolio purposes.

Add an appropriate open-source license if you wish to permit public reuse and redistribution.

---

## ⭐ Support

If you find this project useful, consider giving the repository a ⭐ on GitHub.

Contributions, suggestions, and feedback are welcome!
