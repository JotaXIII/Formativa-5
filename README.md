# Solucion Semana 7 - Microservicios con RabbitMQ

## Arquitectura

Postman

↓

EC2 MS Productor

↓

EC2 RabbitMQ

↓

EC2 MS Consumidor

↓

Oracle Autonomous Database

## Componentes

- MS Productor: recibe solicitudes REST de inscripcion, valida datos, valida duplicados, guarda la inscripcion en Oracle y publica el mensaje en RabbitMQ.
- RabbitMQ: broker de mensajeria entre productor y consumidor.
- MS Consumidor: escucha la cola de RabbitMQ, procesa mensajes de resumen y guarda el resultado en Oracle.
- Oracle Autonomous Database: base de datos para inscripciones y resumenes procesados.

## Puertos

- Productor: `8080`
- Consumidor: `8081`
- RabbitMQ AMQP: `5672`
- RabbitMQ Management: `15672`

## Variables de entorno

Cada microservicio requiere:

```env
ORACLE_DB_USERNAME=
ORACLE_DB_PASSWORD=
RABBITMQ_HOST=172.31.40.21
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=
RABBITMQ_PASSWORD=
```

## Ejecutar RabbitMQ

Desde la raiz de la solucion:

```bash
docker compose up -d
```

RabbitMQ Management queda disponible en:

```text
http://localhost:15672
```

## Ejecutar MS Productor

Desde `ms-productor-inscripciones`:

```bash
mvn spring-boot:run
```

O con JAR:

```bash
mvn clean package -DskipTests
java -jar target/ms-productor-inscripciones-0.0.1-SNAPSHOT.jar
```

Endpoints:

- `POST /api/inscripciones`
- `GET /api/inscripciones`
- `GET /api/inscripciones/{id}`

## Ejecutar MS Consumidor

Desde `ms-consumidor-inscripciones`:

```bash
mvn spring-boot:run
```

O con JAR:

```bash
mvn clean package -DskipTests
java -jar target/ms-consumidor-inscripciones-0.0.1-SNAPSHOT.jar
```

Endpoint:

- `GET /api/resumenes-inscripcion`

## Configuracion RabbitMQ

Ambos microservicios usan:

- Exchange: `inscripciones.exchange`
- Queue: `inscripciones.resumen.queue`
- Routing key: `inscripciones.resumen.key`

En EC2, productor y consumidor deben conectarse a RabbitMQ usando:

```env
RABBITMQ_HOST=172.31.40.21
RABBITMQ_PORT=5672
```
