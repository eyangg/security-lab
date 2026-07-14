# IDOR 시큐어코딩 패치 가이드

## 취약점명

IDOR(Insecure Direct Object Reference)

## 수정 파일

src/main/java/com/example/securitylab/IdorOrderDetailServlet.java

## 취약 코드 위치

```java
Order order = OrderRepository.findByOrderId(orderId);

