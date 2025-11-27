# Library Management System (LMS)

A comprehensive Library Management System built with Spring Boot, MongoDB, and modern web technologies. The system supports both Students and Teachers with role-based access and functionality.

## 🚀 Features

### Common Functions (Students & Teachers)
- **Search Catalog**: Search books by title, author, subject, or ISBN
- **View Book Details**: Complete book information including availability, location, and metadata
- **Issue Books**: Borrow available books with role-based limits
- **Return Books**: Return borrowed books
- **Renew Books**: Extend borrowing period (unless reserved)
- **Reserve Books**: Place holds on unavailable books
- **View Borrowing History**: Complete transaction history
- **View and Pay Fines**: Manage overdue book fines
- **Update Profile**: Modify personal information and passwords

### Student-Specific Functions
- **Book Recommendations**: Personalized suggestions based on academic level and subjects
- **Access Course Resources**: Required reading materials linked to courses
- **Suggest New Books**: Recommend titles for library acquisition

### Teacher-Specific Functions
- **Priority Reservation**: Extended reservation timeframes
- **Create Reading Lists**: Assign reading lists for specific subjects/classes
- **Request Class Sets**: Multiple copies for classroom use
- **Access Restricted Materials**: Reference and archival materials
- **Submit Book Reviews**: Contribute reviews and recommendations
- **Suggest New Purchases**: Propose additions to library collection

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.5.3**: Main framework
- **Spring Security**: Authentication and authorization
- **Spring Data MongoDB**: Database operations
- **JWT**: Token-based authentication
- **MongoDB Atlas**: Cloud database
- **Lombok**: Code generation
- **Maven**: Dependency management

### Frontend
- **HTML5**: Structure
- **CSS3**: Modern, responsive styling
- **JavaScript (ES6+)**: Client-side functionality
- **Font Awesome**: Icons

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- MongoDB Atlas account
- Modern web browser

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd demo
```

### 2. Configure MongoDB Atlas
1. Create a MongoDB Atlas account at [mongodb.com](https://mongodb.com)
2. Create a new cluster
3. Create a database user with read/write permissions
4. Get your connection string

### 3. Update Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.data.mongodb.uri=mongodb+srv://your_username:your_password@your_cluster.mongodb.net/lms?retryWrites=true&w=majority
spring.security.jwt.secret=your_super_secret_jwt_key_here
spring.security.jwt.expiration=86400000
```

### 4. Build and Run
```bash
# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 5. Access the Application
- Open your browser and navigate to `http://localhost:8080`
- Register as a new user (Student or Teacher)
- Start using the LMS!

## 📚 API Documentation

### Authentication Endpoints

#### Login
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "string",
  "password": "string"
}
```

#### Register
```
POST /api/auth/register
Content-Type: application/json

{
  "username": "string",
  "password": "string",
  "email": "string",
  "firstName": "string",
  "lastName": "string",
  "role": "STUDENT|TEACHER",
  "studentId": "string", // for students
  "teacherId": "string", // for teachers
  "grade": "string", // for students
  "major": "string", // for students
  "department": "string" // for teachers
}
```

### Book Endpoints

#### Get All Books
```
GET /api/books
```

#### Search Books
```
GET /api/books/search?query=search_term&page=0&size=10
```

#### Get Book by ID
```
GET /api/books/{id}
```

#### Add New Book
```
POST /api/books
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "string",
  "author": "string",
  "isbn": "string",
  "subject": "string",
  "totalCopies": number,
  "availableCopies": number
}
```

### Transaction Endpoints

#### Borrow Book
```
POST /api/transactions/borrow?userId={userId}&bookId={bookId}
Authorization: Bearer {token}
```

#### Return Book
```
POST /api/transactions/return?userId={userId}&bookId={bookId}
Authorization: Bearer {token}
```

#### Renew Book
```
POST /api/transactions/renew?userId={userId}&bookId={bookId}
Authorization: Bearer {token}
```

#### Reserve Book
```
POST /api/transactions/reserve?userId={userId}&bookId={bookId}
Authorization: Bearer {token}
```

#### Get User Transactions
```
GET /api/transactions/user/{userId}
Authorization: Bearer {token}
```

### Reading List Endpoints

#### Create Reading List (Teachers Only)
```
POST /api/reading-lists
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "string",
  "description": "string",
  "subject": "string",
  "courseCode": "string",
  "books": [...]
}
```

#### Get Reading Lists
```
GET /api/reading-lists
GET /api/reading-lists/teacher/{teacherId}
GET /api/reading-lists/student/{studentId}
```

### Review Endpoints

#### Submit Review
```
POST /api/reviews
Authorization: Bearer {token}
Content-Type: application/json

{
  "bookId": "string",
  "title": "string",
  "content": "string",
  "rating": number
}
```

#### Get Book Reviews
```
GET /api/reviews/book/{bookId}
GET /api/reviews/book/{bookId}/approved
```

## 🗄️ Database Schema

### Collections

#### Users
- Basic user information
- Role-based fields (student/teacher specific)
- Borrowing limits and fine tracking

#### Books
- Complete book metadata
- Availability tracking
- Course associations and restrictions

#### Transactions
- Borrowing, returning, renewing, and reservation records
- Fine calculations and payment tracking

#### Reading Lists
- Teacher-created reading lists
- Book associations and student access

#### Book Reviews
- User reviews and ratings
- Moderation and approval system

## 🔐 Security Features

- JWT-based authentication
- Role-based access control
- Password encryption with BCrypt
- CORS configuration for frontend integration
- Input validation and sanitization

## 🎨 Frontend Features

- Responsive design for all devices
- Modern UI with smooth animations
- Real-time search functionality
- Interactive book management
- User-friendly transaction tracking
- Modal-based forms and dialogs

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Deployment
1. Build the JAR file:
```bash
mvn clean package
```

2. Run the JAR:
```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Environment Variables
- `MONGODB_URI`: MongoDB connection string
- `JWT_SECRET`: JWT signing secret
- `JWT_EXPIRATION`: Token expiration time

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact: library@example.com

## 🔄 Version History

- **v1.0.0**: Initial release with core LMS functionality
- Complete user management system
- Book catalog and search
- Transaction management
- Role-based access control
- Modern responsive frontend 