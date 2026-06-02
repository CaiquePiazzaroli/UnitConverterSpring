# API Conversor de Medidas

Uma API REST desenvolvida em Spring Boot 4 para conversão de unidades de temperatura (Celsius, Fahrenheit, Kelvin), peso (Quilos, Libras) e distância (Metros, Quilômetros, Milhas).

---

## Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 4.x** (Spring Framework 7)
* **Springdoc OpenAPI 3.x** (Swagger)
* **Maven**

---
### Documentação da API (Swagger)
A API possui documentação interativa e testável gerada automaticamente pelo Swagger. Com a aplicação rodando, acesse:

http://localhost:8080/swagger-ui/index.html/

---

### EndPoints
![img.png](assets/img.png) 



---
Endpoint: POST /convert/weight
```json
{
  "from": "g",
  "to":"kg",
  "value": 1000
}
```
![img_3.png](assets/img_3.png)
---
Endpoint: POST /convert/temperature
```json
{
  "from": "c",
  "to":"f",
  "value": 100
}
```
![img_1.png](assets/img_1.png)
--- 
Endpoint: POST /convert/length
```json
{
  "from": "m",
  "to": "km",
  "value": 1000
}
```
![img_2.png](assets/img_2.png)
--- 