# Testing

## Test API Public

Request:

```http
GET http://localhost:8080/api/v1/auth/login
```

Không cần Authentication.

Kết quả mong đợi:

```text
API Public hoạt động!
```

Status:

```http
200 OK
```

---

## Test API Private

Request:

```http
GET http://localhost:8080/api/v1/employees
```

### Trường hợp chưa đăng nhập

Không chọn Authorization.

Kết quả:

```http
401 Unauthorized
```

---

### Trường hợp đăng nhập bằng Alice

Authorization → Basic Auth

```text
Username: alice
Password: password123
```

Kết quả:

```http
200 OK
```

Console:

```text
[AUDIT LOG] Tài khoản 'alice' đã gọi hàm 'getEmployees' vào lúc ...
```

---

### Trường hợp đăng nhập bằng Bob

Authorization → Basic Auth

```text
Username: bob
Password: password456
```

Kết quả:

```http
200 OK
```

Console:

```text
[AUDIT LOG] Tài khoản 'bob' đã gọi hàm 'getEmployees' vào lúc ...
```
