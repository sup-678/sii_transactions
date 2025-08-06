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
  "amount": 100.0,
  "type": "DEBIT",
  "description": "Payment to Vendor",
  "date": "2025-08-06"
}

#### Search Transaction

- **URL:** `/search?<key>=<value>`
- **Method:** `POST`
- **Content-Type:** `application/json`
- **Request Example:** `/api/search?device=Firefox`
`
