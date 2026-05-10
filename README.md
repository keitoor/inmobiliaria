# Práctica UT8 - Gestión Inmobiliaria

Aplicación web desarrollada con Spring Boot para gestionar inmuebles y agentes inmobiliarios.
Desarrollado por Manuel Keitor Vasquez Moran - DAW 2024/25

## URL
https://inmobiliaria-production-889c.up.railway.app

## Tecnologías usadas
- Java 17
- Spring Boot 3.3.5
- JPA / Hibernate
- Thymeleaf
- MySQL 8
- Bootstrap 5

## Cómo ejecutarlo en local

1. Clona el repositorio
2. Abre MySQL Workbench y ejecuta el archivo `schema.sql` que está en la raíz del proyecto
3. Abre `src/main/resources/application.properties` y pon tus credenciales de MySQL
4. Arranca la app desde STS con Run As > Spring Boot App
5. Entra en http://localhost:8080/inicio

Al arrancar se cargan automáticamente 10 inmuebles y 10 agentes de prueba.

## Páginas

| URL | Descripción |
|-----|-------------|
| /inicio | Página principal |
| /listadoInmuebles | Tabla con todos los inmuebles |
| /listadoAgentes | Tabla con todos los agentes |
| /altaInmueble | Formulario para añadir un inmueble |
| /altaAgente | Formulario para añadir un agente |

## Capturas
<img width="886" height="528" alt="image" src="https://github.com/user-attachments/assets/cc444395-1f98-4385-9eb6-c46dc1e1e517" />
<img width="886" height="524" alt="image" src="https://github.com/user-attachments/assets/82e6fdee-197c-4eb9-ad2d-ae798eb090f1" />
<img width="886" height="522" alt="image" src="https://github.com/user-attachments/assets/b9a91192-fc63-4bb3-bc91-69a91a00a2c1" />
<img width="886" height="522" alt="image" src="https://github.com/user-attachments/assets/e9921631-a438-43a3-96fd-13ddcc657dc4" />




