# Spring Boot User Authentication System

Project ini menyediakan sistem otentikasi sederhana dengan pendaftaran dan login menggunakan email + password.

## Fitur
- Registrasi akun dengan email dan password
- Login dengan email dan password
- Penyimpanan akun di memori (in-memory)
- Password terenkripsi memakai BCrypt
- Validasi input dan penanganan error

## Endpoints
- `POST /register` - registrasi user
- `POST /login` - login user

## Contoh Request
### Register
```bash
curl -X POST http://localhost:8080/register \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=user@example.com" \
  -d "password=Secret123"
```

### Login
```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=user@example.com" \
  -d "password=Secret123"
```

## Build & Run
```bash
cd /Users/mymac/auth-system
mvn clean package
java -jar target/auth-system-0.0.1-SNAPSHOT.jar
```
