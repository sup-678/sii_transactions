Transaction  Service API

This is a Spring Boot RESTful API for managing transactions. It includes functionality to create, update, delete, retrieve, and search transactions.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Lombok
- Jakarta Validation

---

## API Endpoints

### Transaction Endpoints

#### Create Transaction

- **URL:** `/transaction`
- **Method:** `POST`
- **Content-Type:** `application/json`
- **Request Body Example:**
```json
 {
        "id": 1,
        "timestamp": "2025-08-05T14:23:34.000+00:00",
        "type": "LOGIN",
        "actor": "user1",
        "data": {
            "ip": "192.168.1.1",
            "device": "Chrome"
        }
    }
    
```

#### Search Transaction

- **URL:** `/search?<key>=<value>`
- **Method:** `GET`
- **Content-Type:** `application/json`
- **Request Example:** `/api/search?device=Firefox`
`
