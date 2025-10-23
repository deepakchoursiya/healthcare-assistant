# Healthcare Assistant

A full-stack Java application for symptom checking and appointment scheduling with AI-powered health insights.

## 🏗️ Architecture

### Backend (Spring Boot)
- **Java 17** with Spring Boot 3.2
- **Maven** for build management
- **REST API** with OpenAPI/Swagger documentation
- **External API Integration** for symptom analysis and appointment booking
- **Mock endpoints** for testing without external dependencies

### Frontend (React)
- **React 18** with Vite for fast development
- **Responsive design** with modern CSS
- **Axios** for API communication
- **React Router** for navigation

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.6+

### Backend Setup

1. **Navigate to project directory**
   ```bash
   cd healthcare-assistant
   ```

2. **Run the Spring Boot application**
   ```bash
   mvn spring-boot:run
   ```
   
   Backend will start on `http://localhost:8080`

3. **Access Swagger UI**
   ```
   http://localhost:8080/swagger-ui.html
   ```

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start development server**
   ```bash
   npm run dev
   ```
   
   Frontend will start on `http://localhost:3000`

## 📦 Features

### 1. Symptom Checker
- **Multi-symptom input** with dynamic form fields
- **Patient information** collection (name, age, gender)
- **AI-powered analysis** with severity assessment
- **Recommendations** based on symptom analysis
- **Disclaimer** for medical safety

### 2. Appointment Scheduler
- **Available slots** display with doctor information
- **Interactive slot selection** with visual feedback
- **Patient details** form with validation
- **Booking confirmation** with appointment details
- **Real-time availability** updates

## 🔧 Configuration

### External API Integration

Configure external APIs in `application.yml`:

```yaml
external:
  api:
    symptom-checker:
      url: ${SYMPTOM_API_URL:http://localhost:8080/api/mock/symptom-check}
      key: ${SYMPTOM_API_KEY:your-api-key}
    appointment:
      url: ${APPOINTMENT_API_URL:http://localhost:8080/api/mock/appointments}
      key: ${APPOINTMENT_API_KEY:your-api-key}
```

### Environment Variables

Set these environment variables for production:

```bash
export SYMPTOM_API_URL=https://your-symptom-api.com/analyze
export SYMPTOM_API_KEY=your-symptom-api-key
export APPOINTMENT_API_URL=https://your-appointment-api.com
export APPOINTMENT_API_KEY=your-appointment-api-key
```

## 🛠️ API Endpoints

### Symptom Checker
- `POST /api/symptoms/check` - Analyze symptoms

### Appointment Management
- `GET /api/appointments/slots` - Get available slots
- `POST /api/appointments/book` - Book appointment

### Mock Endpoints (for testing)
- `POST /api/mock/symptom-check` - Mock symptom analysis
- `GET /api/mock/appointments/slots` - Mock available slots
- `POST /api/mock/appointments/book` - Mock appointment booking

## 📊 Project Structure

```
healthcare-assistant/
├── src/main/java/com/healthcare/
│   ├── HealthcareAssistantApplication.java
│   ├── model/                    # Data models
│   ├── controller/               # REST controllers
│   ├── service/                  # Business logic
│   ├── client/                   # External API clients
│   └── config/                   # Configuration classes
├── src/main/resources/
│   └── application.yml           # Application configuration
├── frontend/
│   ├── src/
│   │   ├── components/           # React components
│   │   ├── pages/               # Page components
│   │   ├── services/            # API services
│   │   └── App.jsx              # Main app component
│   ├── package.json
│   └── vite.config.js
└── pom.xml                      # Maven configuration
```

## 🔐 Security Features

- **API Key Authentication** for external service calls
- **Input Validation** on all forms
- **CORS Configuration** for frontend integration
- **Error Handling** with appropriate HTTP status codes

## 🧪 Testing

### Mock API Testing

The application includes mock endpoints that simulate external API responses:

1. **Symptom Analysis**: Returns different diagnoses based on input symptoms
2. **Appointment Slots**: Provides sample available time slots
3. **Booking Confirmation**: Generates mock appointment confirmations

### Sample Requests

**Symptom Check:**
```json
{
  "patientName": "John Doe",
  "age": 30,
  "gender": "male",
  "symptoms": ["fever", "headache", "fatigue"]
}
```

**Appointment Booking:**
```json
{
  "patientName": "Jane Smith",
  "age": 25,
  "email": "jane@example.com",
  "phone": "+1234567890",
  "appointmentDateTime": "2024-01-15T10:00:00",
  "reason": "Regular checkup"
}
```

## 🚀 Deployment

### Backend Deployment
```bash
mvn clean package
java -jar target/healthcare-assistant-1.0.0.jar
```

### Frontend Deployment
```bash
cd frontend
npm run build
# Deploy dist/ folder to your web server
```

## ⚠️ Important Disclaimers

- This application is for **demonstration purposes only**
- **Not intended for actual medical use**
- Always consult qualified healthcare professionals for medical advice
- In emergencies, contact local emergency services immediately

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.
