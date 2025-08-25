# Notes App - Spring Boot Backend

A simple note-taking application built with Spring Boot that allows a single user to create, read, update, delete, and search notes.

## Features

- **Create Notes**: Add new notes with title and content
- **Read Notes**: Retrieve all notes or get a specific note by ID
- **Update Notes**: Modify existing notes
- **Delete Notes**: Remove notes from the system
- **Search Notes**: Search through notes by title or content
- **H2 Database**: In-memory database for development
- **RESTful API**: Clean REST endpoints for all operations
- **Validation**: Input validation for note creation and updates
- **Error Handling**: Comprehensive error handling with meaningful messages

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Maven**

## Project Structure

```
src/main/java/com/example/notesapp/
├── NotesApplication.java          # Main application class
├── controller/
│   └── NoteController.java       # REST API endpoints
├── service/
│   └── NoteService.java          # Business logic
├── repository/
│   └── NoteRepository.java       # Data access layer
├── model/
│   └── Note.java                 # Entity class
├── dto/
│   ├── NoteRequest.java          # Request DTO
│   └── NoteResponse.java         # Response DTO
├── exception/
│   └── GlobalExceptionHandler.java # Global exception handling
└── config/
    └── DataLoader.java           # Sample data loader
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone or download the project**
2. **Navigate to the project directory**
   ```bash
   cd SpringBootPoc
   ```
3. **Build the project**
   ```bash
   mvn clean install
   ```
4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

### H2 Database Console

Access the H2 database console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:notesdb`
- Username: `sa`
- Password: `password`

## API Endpoints

### Notes Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/notes` | Create a new note |
| GET | `/api/notes` | Get all notes |
| GET | `/api/notes/{id}` | Get note by ID |
| PUT | `/api/notes/{id}` | Update note by ID |
| DELETE | `/api/notes/{id}` | Delete note by ID |
| GET | `/api/notes/search?q={term}` | Search notes by title or content |

### Request/Response Format

#### Create/Update Note Request
```json
{
  "title": "Note Title",
  "content": "Note content goes here..."
}
```

#### Note Response
```json
{
  "id": 1,
  "title": "Note Title",
  "content": "Note content goes here...",
  "createdAt": "2024-01-01T10:00:00",
  "updatedAt": "2024-01-01T10:00:00"
}
```

## Sample API Usage

### Create a Note
```bash
curl -X POST http://localhost:8080/api/notes \
  -H "Content-Type: application/json" \
  -d '{"title": "My First Note", "content": "This is the content of my first note."}'
```

### Get All Notes
```bash
curl http://localhost:8080/api/notes
```

### Get Note by ID
```bash
curl http://localhost:8080/api/notes/1
```

### Update Note
```bash
curl -X PUT http://localhost:8080/api/notes/1 \
  -H "Content-Type: application/json" \
  -d '{"title": "Updated Title", "content": "Updated content."}'
```

### Delete Note
```bash
curl -X DELETE http://localhost:8080/api/notes/1
```

### Search Notes
```bash
curl "http://localhost:8080/api/notes/search?q=shopping"
```

## Sample Data

The application comes with 5 sample notes pre-loaded:
1. Welcome to Notes App
2. Shopping List
3. Meeting Notes
4. Ideas
5. Reminders

## Error Handling

The application provides comprehensive error handling:
- **400 Bad Request**: Validation errors (missing title, content too long)
- **404 Not Found**: Note not found
- **500 Internal Server Error**: Unexpected errors

## Development

### Adding New Features
- Add new fields to the `Note` entity
- Update DTOs accordingly
- Modify service layer for business logic
- Update controller for new endpoints
- Add appropriate validation

### Database Changes
- Modify the `Note` entity
- Update `application.properties` if needed
- The H2 database will automatically recreate tables on restart

## License

This project is for educational purposes. 