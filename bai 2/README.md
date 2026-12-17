# Bài tập 2 — RollingFileAppender

Đặt `logback-spring.xml` trong `src/main/resources`. Cấu hình chuyển sang `RollingFileAppender` với `SizeAndTimeBasedRollingPolicy`:

- File hoạt động: `logs/app.log`.
- File archive: `logs/app-YYYY-MM-DD.N.log`, trong đó `N` tăng khi log vượt 10 MB trong cùng ngày.
- `maxHistory=30`: giữ tối đa 30 chu kỳ ngày; Logback tự dọn archive cũ hơn.

Kiểm tra cấu hình bằng cách chạy ứng dụng Spring Boot và xem startup log của Logback. Nếu dùng Maven/Gradle project, file cần được đóng gói trong classpath ở `src/main/resources/logback-spring.xml`.

Lưu ý: `maxHistory` giới hạn số ngày/chu kỳ lưu, không đặt giới hạn tổng dung lượng chính xác. Nếu cần chặn tổng dung lượng archive, có thể thêm `totalSizeCap` theo chính sách lưu trữ.

Tham khảo: [Logback rolling appenders](https://logback.qos.ch/manual/appenders-rolling.html).
