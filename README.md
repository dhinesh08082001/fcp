# FaceSecure Attendance Pro 🛡️

Welcome to the ultimate upgrade for your attendance tracking project. **FaceSecure** isn't just basic facial recognition; it integrates **Emotion AI**, robust **Anti-Spoofing (Liveness)**, and a highly secure **Java-based Fraud Detection Engine** connected to a MySQL database.

## 🌟 The "Wow" Factor Features

1. **Emotion Analytics Dashboard:** Real-time emotion tagging (Happy, Neutral, Stressed) helps administrators gauge general employee/student well-being and morale.
2. **Proxy & Fraud Detection Engine (Java Backend):**
   - **Liveness Detection:** Fails if someone holds up a phone with a photo (2D vs 3D detection).
   - **Location & Time Anomalies:** Backend Java logic flags if the same user attempts to "Check-In" from impossible distances within minutes, or rapidly repeatedly.
3. **Glassmorphism Premium UI:** The frontend feels responsive, alive, and highly modern with a rich dark-mode aesthetic and dynamic tracking animations.

## 📂 Project Structure Created For You

- `index.html`, `style.css`, `app.js`: The **Premium Frontend Dashboard**. You can open `index.html` in your web browser *right now* to see the dynamic UI, tracking overlay, and live data simulation.
- `database_schema.sql`: Your custom **MySQL Database Schema**, highly optimized for face vectors, logging attendance, and storing fraud alerts.

## ☕ The Java Backend Architecture (Fraud Engine)

To implement the true power of this system, you'll want to build out the Java backend next. Here's how it works:

### Tech Stack
*   **Java 17+ / Spring Boot 3** (REST APIs and Services)
*   **Spring Data JPA** (To interact with the MySQL DB)
*   **Spring Security** (To secure the endpoints and dashboards)

### How the Flow Works
1. **Frontend Captures:** The webcam captures the video stream and uses a library like [face-api.js](https://github.com/justadudewhohacks/face-api.js) to perform detection *locally* in the browser. It extracts a 128-dimension numerical array (face embedding), a liveness score, and an emotion reading.
2. **API Call:** The Frontend sends this structured JSON payload (`{ embedding: [...], emotion: "happy", livenessScore: 0.95 }`) to the Java Spring Boot Backend endpoint (e.g., `POST /api/v1/attendance/verify`).
3. **Java Engine Kicks In (Fraud Check):**
    - **Check 1 (Liveness):** If `livenessScore < 0.80`, immediately block and insert a record into the `fraud_alerts` MySQL table. Return an alert to the UI.
    - **Check 2 (Cosine Similarity):** The Java backend loads known embeddings from the `users` MySQL table and checks for the closest match geometry.
    - **Check 3 (Time/Velocity):** Ensures the user hasn't successfully checked in less than 5 minutes ago (preventing rapid duplicate logs).
4. **Success/Failure:** If all secure bounds pass, Java inserts a row into the `attendance_logs` table with the emotion attached. The frontend UI shows a green success toast.

## 🚀 How to Run the Demo Right Now

1. **Double-click `index.html`** in your File Explorer inside the project folder.
2. The premium dashboard will load. Watch the simulated AI scanning lines and the real-time activity feed.
3. Click the **"Force Capture"** button to see how the frontend interacts (simulated) with the Java backend logic through toasts!

*(Let me know if you want me to write the actual Java Spring Boot Controller class files for the backend next!)*
