# 🚖 Ride Sharing API Backend

**Name:** Piyush Kumar Mahato  
**Roll:** 24BCS10233

A Spring Boot application using MongoDB and JWT Authentication to manage a mini ride-sharing system. This project was built for the Backend Development Assignment.

## Tech Stack
* **Java:** 17 (LTS)
* **Framework:** Spring Boot 3.4.0
* **Database:** MongoDB (Local)
* **Security:** Spring Security + JWT (JSON Web Tokens)
* **Build Tool:** Maven

---

###  Postman Collection
A Postman Collection file named `RideShare_API_Collection.json` is included in this repository.
Import it into Postman to test all endpoints easily.

---

## API Endpoints

### Authentication (Public)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new User or Driver |
| `POST` | `/api/auth/login` | Login to receive a JWT Token |

### User Operations (Role: USER)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/rides` | Request a new ride (Requires Auth) |
| `GET` | `/api/v1/user/rides` | View my ride history |

### Driver Operations (Role: DRIVER)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/driver/rides/requests` | View all PENDING rides |
| `POST` | `/api/v1/driver/rides/{id}/accept` | Accept a ride |

### Shared Operations

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/rides/{id}/complete` | Mark a ride as COMPLETED |

---

## Sample JSON Payloads

### 1. Register User
**POST** `/api/auth/register`
```json
{
  "username": "passenger_john",
  "password": "password123",
  "role": "ROLE_USER"
}
```

### 2. Register Driver
**POST** `/api/auth/register`
```json
{
  "username": "driver_mike",
  "password": "secretpass",
  "role": "ROLE_DRIVER"
}
```

### 3. Request a Ride (User)
**POST** `/api/v1/rides`
*Header:* `Authorization: Bearer <USER_TOKEN>`
```json
{
  "pickupLocation": "Main Gate",
  "dropLocation": "City Center Mall"
}
```

### 4. Accept a Ride (Driver)
**POST** `/api/v1/driver/rides/{rideId}/accept`
*Header:* `Authorization: Bearer <DRIVER_TOKEN>`

### 5. Complete a Ride
**POST** `/api/v1/rides/{rideId}/complete`
*Header:* `Authorization: Bearer <TOKEN>`
