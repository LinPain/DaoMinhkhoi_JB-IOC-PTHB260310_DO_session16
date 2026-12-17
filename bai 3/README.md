# Bài tập 3 — Logback JSON với LogstashEncoder

## Các file

- `build.gradle`: dependency `net.logstash.logback:logstash-logback-encoder:9.0` (thêm vào block dependencies của ứng dụng hiện có).
- `src/main/resources/logback-spring.xml`: ConsoleAppender xuất từng event thành một JSON object trên một dòng. `stackTrace` được đặt tên field là `stack_trace`.
- `src/main/java/com/example/demo/LoggingTestController.java`: endpoint kiểm tra `GET /test/log-exception`, log một exception có chủ đích.

Encoder JSON escape newline trong stack trace, vì vậy exception nhiều dòng trong output không làm vỡ framing một JSON object mỗi dòng. Khi gửi exception, hãy truyền throwable vào lời gọi log như mẫu controller để encoder đưa stack trace vào field `stack_trace`.

## Chạy kiểm tra thủ công

```bash
./gradlew bootRun
curl -i http://localhost:8080/test/log-exception
```

Đọc console của ứng dụng: mỗi event phải là một dòng JSON; event lỗi phải có `stack_trace`. Endpoint trả HTTP 500 có chủ ý chỉ dùng trong bài thực hành. Không để test endpoint này tồn tại trong production.

Nếu ứng dụng dùng Maven, dependency tương đương là:

```xml
<dependency>
  <groupId>net.logstash.logback</groupId>
  <artifactId>logstash-logback-encoder</artifactId>
  <version>9.0</version>
</dependency>
```

Phiên bản encoder 9.0 yêu cầu Java 17+. Kiểm tra phiên bản Java của dự án trước khi dùng; với Java thấp hơn hãy chọn phiên bản encoder tương thích.

Nguồn: [logstash-logback-encoder README](https://github.com/logfellow/logstash-logback-encoder).
