# Franquicias - Backend

## DescripciÃ³n

Este proyecto implementa un API RESTful para la gestiÃ³n de franquicias, sus sucursales y los productos ofertados en cada
sucursal.
La aplicaciÃ³n estÃ¡ desarrollada en Java 21 con Spring Boot 3 + WebFlux, siguiendo principios de arquitectura hexagonal (
Clean Architecture) para garantizar mantenibilidad, testabilidad y separaciÃ³n de responsabilidades.

El sistema soporta operaciones CRUD sobre franquicias, sucursales y productos, incluyendo la consulta de productos con
mayor stock.
La persistencia se implementa con AWS DynamoDB, y la aplicaciÃ³n estÃ¡ lista para ser desplegada en contenedores Docker y
tambien bajo AWS CloudFormation.

##  TecnologÃ­as utilizadas

* Java 21
* Gradle
* Spring Boot 3.5.4
* Spring WebFlux
* AWS SDK v2 (DynamoDB Async Client)
* Docker
* Logback / SLF4J para logging estructurado en JSON
* JUnit 5 / Mockito para pruebas unitarias

---

##  Arquitectura

La soluciÃ³n sigue el enfoque Hexagonal bajo el enfoque del scaffold de bancolombia siendo una aplicacion modularizada
![Clean Architecture](https://miro.medium.com/max/1400/1*ZdlHz8B0-qu9Y-QO3AXR_w.png)

## Domain

Es el mÃ³dulo mÃ¡s interno de la arquitectura, pertenece a la capa del dominio y encapsula la lÃ³gica y reglas del negocio
mediante modelos y entidades del dominio.

### Usecases

Este mÃ³dulo gradle perteneciente a la capa del dominio, implementa los casos de uso del sistema, define lÃ³gica de
aplicaciÃ³n y reacciona a las invocaciones desde el mÃ³dulo de entry points, orquestando los flujos hacia el mÃ³dulo de
entities.

### Models

Este mÃ³dulo gradle perteneciente a la capa del dominio, implementa todos los modelos que se utilizan para representar
toda la informacion perteneciente a la logica del negocio

## Infrastructure

### Helpers

En el apartado de helpers se desarrollan las utilidades generales para los modulos del Driven Adapters y Entry Points.

Estas utilidades no estÃ¡n arraigadas a objetos concretos, se realiza el uso de generics para modelar comportamientos
genÃ©ricos de los diferentes objetos de persistencia que puedan existir, este tipo de implementaciones se realizan
basadas en el patrÃ³n de
diseÃ±o [Unit of Work y Repository](https://medium.com/@krzychukosobudzki/repository-design-pattern-bc490b256006)

Estas clases no puede existir solas y debe heredarse su compartimiento en los **Driven Adapters**

### Driven Adapters

Los driven adapter representan implementaciones externas a nuestro sistema, como lo son conexiones a servicios rest,
soap, bases de datos, lectura de archivos planos, y en concreto cualquier origen y fuente de datos con la que debamos
interactuar.

### Entry Points

Los entry points representan los puntos de entrada de la aplicaciÃ³n o el inicio de los flujos de negocio.

## Application

Este mÃ³dulo es el mÃ¡s externo de la arquitectura, es el encargado de ensamblar los distintos mÃ³dulos, resolver las
dependencias y crear los beans de los casos de use (UseCases) de forma automÃ¡tica, inyectando en Ã©stos instancias
concretas de las dependencias declaradas. AdemÃ¡s inicia la aplicaciÃ³n (es el Ãºnico mÃ³dulo del proyecto donde
encontraremos la funciÃ³n â€œpublic static void main(String[] args)â€.

**Los beans de los casos de uso se disponibilizan automaticamente gracias a un '@ComponentScan' ubicado en esta capa.**

---

## ðŸš€ Endpoints principales

### Franquicias

| MÃ©todo | Endpoint       | DescripciÃ³n                  | Headers           | Request Body (JSON)                                       |
|--------|----------------|------------------------------|-------------------|-----------------------------------------------------------|
| POST   | `/franquicias` | Crear nueva franquicia       | `traceId: <uuid>` | ```{"nombre": "Franquicias - Colombia"}```                      |
| PUT    | `/franquicias` | Actualizar nombre franquicia | `traceId: <uuid>` | ```{"id": "FRQ-A1B2C3", "nombre": "Franquicias - Guatemala"}``` |

### Sucursales

| MÃ©todo | Endpoint      | DescripciÃ³n                | Headers           | Request Body (JSON)                                              |
|--------|---------------|----------------------------|-------------------|------------------------------------------------------------------|
| POST   | `/sucursales` | Crear nueva sucursal       | `traceId: <uuid>` | ```{"nombre": "Neiva - San Pedro Plaza"}```                      |
| PUT    | `/sucursales` | Actualizar nombre sucursal | `traceId: <uuid>` | ```{"id": "SUC-A1B2C3", "nombre": "Neiva - Barrio Los Andes"}``` |

### Productos

| MÃ©todo | Endpoint               | DescripciÃ³n                                                   | Headers           | Request Body (JSON)                                                          |
|--------|------------------------|---------------------------------------------------------------|-------------------|------------------------------------------------------------------------------|
| POST   | `/productos`           | Crear un producto en una sucursal                             | `traceId: <uuid>` | ```{ "nombre": "Retiro", "cantidad": 8000000, "idSucursal": "SUC-A1B2C3"}``` |
| DELETE | `/productos`           | Elimina un producto de una sucursal                           | `traceId: <uuid>` | ```{"id": "PROD-A1B2C3"}```                                                  |
| PUT    | `/productos`           | Actualiza el nombre y el stock de un producto en una sucursal | `traceId: <uuid>` | ```{"id": "PROD-A1B2C3", "nombre": "Transferencia", "cantidad": 300000}```   |
| GET    | `/productos/max-stock` | Consulta los productos con mas stock por sucursal             | `traceId: <uuid>` | N.A                                                                          |

### Coleccion Postman
En el siguiente directorio del proyecto puede obtener la coleccion postman para poder probar los endpoints mencionados con anterioridad:
* `Postman -> PruebaFranquicias.postman_collection.json`.

--- 

## Docker

Para realiazr el empaquetamiento de la aplicacion y poder correrla en local a traves de docker debe ejecutar los siguientes comandos

### 1. Compilar la aplicacion
 
``` bash

./gradlew clean build 
```

### 2. Construir imagen docker
``` bash

docker build -t franquicias:1.0 -f deployment/Dockerfile .
```

### 3. Levantar la imagen docker en un contenedor
``` bash

docker run --rm -p 8080:8080 -e AWS_REGION=us-east-1 -e AWS_ACCESS_KEY=XXXXXXXXXX -e AWS_SECRET_KEY=XXXXXXXXXX --name franquicias franquicias:1.0
```

---

## â˜ï¸ Despliegue en AWS CloudFormation

AdemÃ¡s del despliegue en contenedores Docker, el proyecto tambiÃ©n fue **desplegado en AWS CloudFormation** utilizando la plantilla **`TemplateFranquicias.yaml`**, la cual se encuentra ubicada en la carpeta `deployment -> TemplateFranquicias.yaml`

En la plantilla desarrollada defino una **pila completa** que automatiza la infraestructura necesaria para ejecutar el backend de la prueba tÃ©cnica en la nube, incluyendo:
- **VPC:** ConfiguraciÃ³n de red donde se despliega el servicio.
- **Internet Gateway y Route Table:** Permiten la comunicaciÃ³n pÃºblica hacia Internet.
- **Security Group:** Habilita el acceso externo al puerto `8080` para el servicio.
- **Rol IAM (ECSExecutionRole-Franquicias):** Con permisos sobre **DynamoDB** y **CloudWatch Logs**.
- **ECS Cluster (Fargate):** Donde se ejecuta el contenedor de la aplicaciÃ³n sin necesidad de gestionar servidores.
- **Task Definition:** Define los recursos del contenedor (`512 vCPU`, `1024 MB RAM`), la imagen Docker de la aplicaciÃ³n alojada en **Amazon ECR**, y las variables de entorno requeridas (`AWS_REGION`, `AWS_ACCESS_KEY`, `AWS_SECRET_KEY`).
- **CloudWatch Log Group:** Centraliza los logs generados por la aplicaciÃ³n para su monitoreo.

Una vez creada la pila desde CloudFormation, se genera automÃ¡ticamente el servicio ECS que ejecuta la aplicaciÃ³n en contenedores Fargate dentro de la red configurada.

###  Acceso a la aplicaciÃ³n desplegada

Tras el despliegue, la aplicaciÃ³n queda accesible pÃºblicamente desde la IP configurada en la plantilla.  
Para efectos de prueba, el backend puede consultarse directamente reemplazando el host local por la siguiente direcciÃ³n:

### `<IP_PUBLICA_O_DNS_DEL_SERVICIO>:8080`

---

##  Consideraciones de diseÃ±o

- Se escogiÃ³ **Spring WebFlux** dado que fue un **requisito de la prueba tÃ©cnica** y permite trabajar de forma **reactiva y no bloqueante**, optimizando el manejo de concurrencia.
- Para la arquitectura, se utilizÃ³ el **plugin Scaffold de Bancolombia**, tambiÃ©n como requisito de la prueba, lo que garantiza una implementaciÃ³n basada en **arquitectura hexagonal (Clean Architecture)**.
- La base de datos seleccionada fue **AWS DynamoDB**, principalmente por razones de **costos y eficiencia**:
    - Posee una alta capacidad de solicitudes.
    - Su costo estimado no supera **1 USD mensual** en este escenario, lo cual es ideal para un **proyecto personal**.
- En cuanto a la seguridad, las **variables de entorno** que hacen referencia a la cuenta de AWS se gestionan mediante un **rol/perfil IAM** con los permisos necesarios para interactuar con DynamoDB.
    - Esto evita exponer credenciales en el repositorio.
    - Permite ejecutar la aplicaciÃ³n de forma segura tanto en local como en despliegues en la nube.


