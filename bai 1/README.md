# Bài 1 — Log level theo Spring Profile

- `application.yml`: cấu hình chung, không đặt log level.
- `application-dev.yml`: root log ở `DEBUG` để hỗ trợ debug.
- `application-prod.yml`: root và `com.example` ở `INFO`, nên DEBUG/TRACE không được ghi cho các logger này.

Chạy ứng dụng với profile `prod`:

```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Hoặc chạy JAR:

```bash
java -jar app.jar --spring.profiles.active=prod
```

Có thể xác nhận profile đang active từ dòng Spring Boot startup trong console. Thư mục bài nộp hiện chỉ có các file cấu hình, chưa có source/build của ứng dụng, nên chưa thể chạy ứng dụng thật tại đây.
