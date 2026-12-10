# IHURIROID – IDENTITY MANAGEMENT PROTOTYPE

**Student:** GAKURU Pierre  
**Registration Number:** 26RP00014  
**Institution:** Rwanda Polytechnic – Karongi College  
**Module:** Software Engineering

## 1. Project Overview
IhuriroID is a prototype of a centralized identity management system. It provides user authentication, access control, profile access and audit logging.

The prototype demonstrates how different users can log in and access resources according to their assigned roles.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- SQLite Database
- JSON Web Token (JWT)
- Maven
- Postman

## 3. Project Requirements

Before running the application, ensure that the following are installed:

- Java Development Kit (JDK) 21
- Maven (or use the included Maven Wrapper)
- Postman for API testing

## 4. Running the Application

1. Extract the project folder.
2. Open the `ihuriroid-prototype` directory in a terminal.
3. Run the following command:

```powershell
.\mvnw.cmd spring-boot:runv
```

4. Wait for Spring Boot to start.
5. The application will be available at:

`http://localhost:8080`

The SQLite database is created automatically, and the prototype initializes three test accounts when it starts for the first time.

## 5. Test Accounts

| User | Email | Password | Role |
|---|---|---|---|
| Administrator | admin@ihuriroid.rw | Admin@123 | ADMINISTRATOR |
| Auditor | auditor@ihuriroid.rw | Auditor@123 | AUDITOR |
| Citizen | citizen@ihuriroid.rw | Citizen@123 | CITIZEN |

These are development test credentials and must not be used in production.

## 6. API Endpoints

### 6.1 User Login

**Method:** POST  
**Endpoint:** `/auth/login`

Example request:

```json
{
  "email": "admin@ihuriroid.rw",
  "password": "Admin@123"
}
```

Expected response: `200 OK` with an access token and expiration time.

Invalid credentials return `401 Unauthorized`.

### 6.2 View User Profile

**Method:** GET  
**Endpoint:** `/api/profile`

Requires a valid Bearer token.

Expected response: `200 OK` with the authenticated user's details.

### 6.3 View Audit Logs

**Method:** GET  
**Endpoint:** `/api/admin/audit`

Requires a valid Bearer token.

Only users with the ADMINISTRATOR or AUDITOR role can access this endpoint. Other authenticated users receive `403 Forbidden`.

### 6.4 User Logout

**Method:** POST  
**Endpoint:** `/auth/logout`

Requires a valid Bearer token.

Expected response:

```json
{
  "message": "Successfully logged out"
}
```

The token is revoked. Further requests using that token return `401 Unauthorized`.

## 7. Audit Logging

The prototype records important security events, including:

- Successful login.
- Failed login.
- Logout.
- Unauthorized access attempts.

Each audit record contains the user email, event, result and timestamp.

## 8. Testing Summary

The following functions were tested using Postman:

| Test | Expected Result |
|---|---|
| Administrator login with valid credentials | 200 OK |
| Access authenticated user profile | 200 OK |
| Administrator access to audit logs | 200 OK |
| Citizen access to administrator audit logs | 403 Forbidden |
| Logout | 200 OK |
| Reuse revoked token | 401 Unauthorized |
| Login with incorrect password | 401 Unauthorized |

## 9. Limitations

This is a basic academic prototype. It demonstrates the main authentication, authorization, token revocation and audit logging functions. It does not implement every feature of the proposed production IhuriroID platform.

## 10. Conclusion

The prototype demonstrates the main identity management functions required for the assessment. It uses JWT authentication, role-based access control and SQLite audit logging to provide a basic working implementation of IhuriroID.