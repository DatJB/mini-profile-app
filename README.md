# Mini Profile App
Ứng dụng Spring Boot demo chức năng **Session** và **Cookie** cơ bản.

---
## API

### GET `/`
Trang chủ - hiển thị trạng thái đăng nhập và theme hiện tại.

**Response khi chưa đăng nhập:**
```json
{
  "title": "Mini Profile App",
  "loggedIn": false,
  "message": "Bạn chưa đăng nhập",
  "theme": "light"
}
```

**Response khi đã đăng nhập:**
```json
{
  "title": "Mini Profile App",
  "loggedIn": true,
  "message": "Xin chào, DatJB",
  "theme": "dark"
}
```

---

### POST `/login`
Đăng nhập - lưu username và loginTime vào session.

**Request body:**
```json
{
  "username": "dat"
}
```

**Response:**
```json
{
  "message": "Login successful",
  "username": "dat",
  "loginTime": "2026-04-09T14:30:00"
}
```


---

### GET `/profile`
Trang cá nhân - chỉ truy cập được khi đã đăng nhập. Mỗi lần gọi, bộ đếm tăng thêm 1.

**Response:**
```json
{
  "username": "dat",
  "loginTime": "2026-04-09T14:30:00",
  "profileVisitCount": 3
}
```

**Chưa đăng nhập:**
```json
{
  "error": "Unauthorized"
}
```

---

### POST `/logout`
Đăng xuất - xóa toàn bộ session.

**Response:**
```json
{
  "message": "Logged out successfully"
}
```

---

### GET `/set-theme/{theme}`
Lưu theme vào cookie, sống trong 10 phút. Chỉ chấp nhận `light` hoặc `dark`.

**Ví dụ:** `GET /set-theme/dark`

**Response:**
```json
{
  "message": "Theme set successfully",
  "theme": "dark"
}
```

**Theme không hợp lệ:**
```json
{
  "error": "Invalid theme. Accepted values: light, dark"
}
```

---

## Test bằng Postman

1. `POST /login` → lấy cookie `JSESSIONID`
2. `GET /set-theme/dark` → lấy cookie `theme`
3. `GET /` → thấy message + theme
4. `GET /profile` → bộ đếm tăng mỗi lần refresh
5. `POST /logout` → session bị xóa
6. `GET /profile` → trả về 401