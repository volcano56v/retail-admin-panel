# retail-admin-panel

## Tech Stack

### Backend
* **Language:** Java 21 LTS
* **Framework:** Spring Boot 4
* **Database & Auth:** Firebase (Cloud Firestore & Firebase Authentication)

### Frontend
* **Framework:** Vue 3
* **Build Tool:** Vite

---

## Architecture & Hosting

This project is designed to run completely free using cloud free tiers:

* **Frontend (`frontend/`):** Hosted on **Vercel** (or Netlify) with automatic CI/CD from GitHub and free SSL.
* **Backend (`backend/`):** Containerized with **Docker** and deployed on **Render** (or Koyeb). *(Note: Free instances spin down after 15 minutes of inactivity and may take ~30 seconds on the first cold request)
* **Database & Auth:** Managed by **Firebase Spark Plan** (Firestore NoSQL + Auth).
