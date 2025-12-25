# IntegrAthlete 🏋️‍♂️💊

**IntegrAthlete** is a modern Android application designed to suggest the best sports supplements tailored to your specific profile (Sport, Frequency, Body Stats).

[🇮🇹 Leggi in Italiano](README_IT.md)

## 🌟 Key Features

### 👤 Personalized Experience
- **Smart Onboarding**: Define your Sport, Training Frequency, Weight, and Height to get tailored recommendations.
- **Dynamic Suggestions**: The "Home" tab filters supplements relevant to your main activity.

### 📚 Comprehensive Knowledge Base
- **Supplement Encyclopedia**: Detailed descriptions, scientific studies, and recommended forms for many supplements.
- **Product Integration**: View recommended commercial products and real-time prices (via Backend).

### ⚙️ advanced Functionality
- **Favorites**: Save your top supplements for quick access (Values persist across restarts).
- **Offline-First**: Browse the database even without an internet connection.
- **Sync**: Automatically updates content from a remote server when online.
- **Multi-Language**: Fully localized in **English** and **Italian**.
- **Dark Mode**: Seamlessly adapts to your system theme.

---

## 📖 Step-by-Step User Guide

### 1. Installation & Setup
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/yourusername/integrathlete.git
   ```
2. **Open in Android Studio**: Ensure you have the latest version (Ladybug or newer recommended).
3. **Build the Project**: Wait for Gradle sync to complete.
4. **Backend Setup (Optional)**:
   - Ensure your backend microservice is running on port `8080`.
   - If running on a real device, change `BASE_URL` in `NetworkModule.kt` to your PC's local IP.
   - Default Emulator URL: `http://10.0.2.2:8080/`.

### 2. First Run (Onboarding)
- Launch the app. You will see a slide-intro.
- **Profile Setup**:
  - Select your **Sport** (e.g., Crossfit, Calisthenics).
  - Enter **Weight** and **Height**. *Validation is active: buttons stay disabled until inputs are valid.*
  - Click **Save & Continue**.

### 3. Exploring Recommendations
- **Suggestions Tab**: Shows specific supplements for your chosen sport.
- **Supplements Tab**: Browse the full alphabetical list of all available supplements.
- **Detail View**: Implementation of **Coil** allows you to see high-quality images. Scroll down to see:
  - **Banner**: High-res image.
  - **Description & Forms**: Learn what to take.
  - **Scientific Studies**: Clickable links to reputable papers.
  - **Recommended Products**: Real-time list of products fetched from the backend.

### 4. Managing Favorites
- Tap the **Heart Icon** ❤️ in the detail screen.
- Watch it bounce (Micro-animation!).
- Go to the **Favorites Tab** to see your saved items.

### 5. Settings
- Go to **Profile Tab**.
- **Edit Profile**: Change your stats to update recommendations.
- **Language**: Switch between Italian and English.
- **Theme**: Toggle Dark Mode / Light Mode.

---

## � Technical Manual & Endpoints

### Backend Integration
The app uses **Retrofit** to communicate with a microservice.

| Method | Endpoint | Description |
|:---|:---|:---|
| `GET` | `/supplements` | Fetches the master list of supplements. Updates the local Room DB. |
| `GET` | `/supplements/{id}/products` | Fetches real-time product/price data for a specific supplement. |

**Configuration**:
- File: `com.app.integrathlete.di.NetworkModule`
- default Base URL: `http://10.0.2.2:8080/`

### 🛠️ Tech Stack & Requirements to Develop
To work on this project, you need:

- **Language**: Kotlin 1.9+
- **Minimum SDK**: API 26 (Android 8.0)
- **Target SDK**: API 34 (Android 14)
- **Architecture**:
  - **MVVM** (Model-View-ViewModel)
  - **Repository Pattern** (Single Source of Truth)
  - **Hilt** (Dependency Injection)
- **Libraries**:
  - **Jetpack Compose** (UI)
  - **Room** (Local Database)
  - **Retrofit + Gson** (Networking)
  - **Coil** (Image Loading)
  - **Coroutines + Flow** (Concurrency)

---

## 🚀 TODO / Roadmap

### 🧪 Quality Assurance
- [ ] **Unit Tests**: Add JUnit tests for `SupplementViewModel` and `Repository`.
- [ ] **UI Tests**: Add Espresso/Compose tests for critical flows.

---

**Developed with ❤️ by IntegrAthlete Team**