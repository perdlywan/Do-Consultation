# 🧑‍💻 Backend Portfolio – Do Consultation

Do Consultation adalah sebuah sistem yang dirancang untuk memfasilitasi proses konsultasi antara pengguna dan pakar/spesialis pada berbagai bidang secara daring.

### Mengapa sistem ini dibutuhkan?
Pengguna sering merasa binggung atau sulit ketika ingin konsultasi atau sekedar cerita. Pengguna binggung harus melakukan konsultasi kepada siapa.

### Bagaimana sistem bekerja?
1. Pengguna mengajukan permintaan konsultasi dengan mengisi jadwal yang diinginkan.
2. Kemudian admin melakukan verifikasi jadwal.
3. Selanjutnya konsultasi dilakukan sesuai dengan waktu yang telah diverifikasi oleh admin.

### Apa manfaat dari sistem?
Pengguna dapat melakukan konsultasi kepada pakar kapanpun dan dari mana pun.

## ERD
<img width="769" height="671" alt="Untitled Diagram drawio" src="https://github.com/user-attachments/assets/5ffd8cab-3f59-4c99-b857-dbd8553d7048" />

## ⚙️Tech Stack
- Java Spring Boot
- MySQL
- Spring Security + JWT
- JPA Hibernate

## 🚀Features
- Pengajuan jadwal konsultasi oleh user
- Verifikasi jadwal konsultasi oleh admin
- Pakar melihat jadwal konsultasi

## 📌API Endpoints
- GET  `/consultations` : Untuk melihat jadwal konsultasi
  Response:
  ```bash
  {
    "id": 1,
    "userId": 10,
    "pakarProfileId": 3,
    "startTime": "2025-01-10T10:00:00",
    "endTime": "2025-01-10T11:00:00",
    "link": "meet-example.com",
    "status": "APPROVE"
  }
  ```
- POST `/users/register` : Untuk melakukan registrasi user
   Request:
  ```bash
  {
    "name": "perdly",
    "email": "perdly@test.com",
    "username": "perdly",
    "password": "12345",
    "role": "USER"
  }
  ```

  Response:
  ```bash
  {
    "status": 200,
    "message": "Registrasi user berhasil"
  }
  ```
- POST `/users/login` : Untuk login
  Request:
  ```bash
  {
    "username": "perdly",
    "password": "12345"
  }
  ```

  Response:
  ```bash
  {
    "accessToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2tvdzIyaSIsInJvbGUiOiJVU0VSIiwiaWF0IjoxNzM2MzQyMDAwLCJleHAiOjE3MzYzNDU2MDB9.abc123xyz",
    "tokenType": "Bearer"
  }
  ```
- POST `/consultations` : Untuk mengajukan jadwal konsultasi
  Request:
  ```bash
  {
    "pakarProfileId": 5,
    "startTime": "2026-01-10T09:00:00",
    "endTime": "2026-01-10T10:00:00"
  }
  ```

  Response:
  ```bash
  {
    "status": 200,
    "message": "Pengajuan jadwal konsultasi berhasil"
  }
  ```
- PATCH `/consultations/update/:consultation_schedule_id` : Untuk melakukan update pada jadwal konsultasi
- Request:
  ```bash
  {
    "status": "APPROVE"
  }
  ```

  Response:
  ```bash
  {
    "status": 200,
    "message": "Jadwal konsultasi berhasil diupdate"
  }
  ```

## How to Run
```bash
mvn spring-boot:run
