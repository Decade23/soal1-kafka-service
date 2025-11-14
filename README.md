# Soal 1 - Kafka Service dengan Quarkus

Layanan ini:
- Pastikan Kafka berjalan di localhost:9092
- Membaca pesan dari Kafka topic `orders-in`
- Menghitung `totalPrice = quantity * unitPrice`
- Menyimpan hasil ke database H2
- Mengirim hasil ke topic `orders-out`
- Menyediakan endpoint REST `GET /orders`

## Teknologi yang digunakan
- Java 17
- Quarkus 3.x
- Kafka (SmallRye Reactive Messaging)
- Hibernate ORM + Panache
- H2 Database
- JUnit + Quarkus Test

## Cara menjalankan

```bash
mvn clean test
mvn quarkus:dev 
mvn quarkus:dev -Dquarkus.enforceBuildGoal=false

Endpoint KAFKA
http://localhost:9092

example sent data to kafka: 
{"orderId":"ORD-1","customerId":"CUST-1","quantity":2,"unitPrice":100}

via: kafka-console-producer.sh --topic orders-in --bootstrap-server localhost:9092


Endpoint REST
GET http://localhost:8080/orders

Proyek ini dirancang untuk kebutuhan demonstrasi alur Kafka → Transformasi Data → DB → Kafka.
```
