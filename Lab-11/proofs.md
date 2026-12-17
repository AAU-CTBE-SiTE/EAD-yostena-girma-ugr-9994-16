# Lab 11 Proofs

## Spring Boot Admin

OrderService is registered and up on the admin server at `http://localhost:8888`.

![Spring Boot Admin showing OrderService up](proofs/spring-boot-admin.jpg)

## Actuator

The admin server actuator index is available at `http://localhost:8888/actuator`.

![Actuator endpoint index](proofs/actuator.jpg)

## MongoDB

The saved order is stored in `orderdb.orders` on `localhost:27017`.

![MongoDB Compass order document](proofs/mongodb-order.jpg)

## Orders API

`GET http://localhost:8081/api/orders/allorders` returns `200 OK` with the stored order.

![Postman response for all orders](proofs/postman-all-orders.jpg)
