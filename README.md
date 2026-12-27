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


## Project Structure

```text
retail-admin-panel/
├── backend/
│   ├── src/main/java/io/github/volcano56v/retailadminpanel/
│   │   ├── config/          # Firebase Admin SDK and CORS configuration (to connect with Vue)
│   │   ├── controller/      # REST API endpoints (e.g., ProductController.java)
│   │   ├── dto/             # Data Transfer Objects for clean requests/responses (e.g., ProductRequest.java)
│   │   ├── model/           # Firestore entities (e.g., Product.java, Category.java)
│   │   ├── repository/      # Direct data access to Firestore collections
│   │   └── service/         # Business logic (price calculations, low-stock alerts, etc.)
│   ├── src/main/resources/
│   │   └── application.yml  # Server ports and environment variables
│   └── pom.xml
│
└── frontend/
    ├── src/
    │   ├── assets/          # Logos, global styles, or Tailwind CSS
    │   ├── components/      # Reusable UI components (Navbar.vue, Sidebar.vue, ProductModal.vue)
    │   ├── router/          # Navigation routes (/login, /dashboard, /products)
    │   ├── services/        # HTTP calls to Spring Boot API (Axios/Fetch) and Firebase Auth config
    │   ├── stores/          # Global state management with Pinia (authenticated user, product list)
    │   └── views/           # Full-page views (DashboardView.vue, ProductsView.vue, LoginView.vue)
    └── package.json
```
