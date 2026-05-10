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

<img width="1919" height="1199" alt="mysql" src="https://github.com/user-attachments/assets/856136f6-9852-4cb7-ab9e-92b148ca2c52" />
<img width="1917" height="1134" alt="agentes" src="https://github.com/user-attachments/assets/f1f184e9-8809-4410-9383-a46d0e053c05" />
<img width="1919" height="1144" alt="inmuebles" src="https://github.com/user-attachments/assets/82897846-2dee-4770-b573-7e2356431dd9" />
<img width="1919" height="1197" alt="inicio" src="https://github.com/user-attachments/assets/cef0e30b-9c80-4c13-906e-6f01f058420e" />
