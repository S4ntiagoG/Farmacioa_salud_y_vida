💊 API REST - Farmacia "Salud y Vida" Elaborado por Santiago Giraldo Bedoya
Backend desarrollado para la modernización del sistema de inventario de medicamentos de la farmacia Salud y Vida. La aplicación expone una API REST estructurada bajo una arquitectura en capas (Controller, Service, Repository, Model) que gestiona el inventario aplicando validaciones estrictas de negocio y persistencia en memoria.

🚀 Tecnologías Utilizadas
Java: Version 25
Framework: Spring Boot 4.1.x
Spring Web: Exposición de endpoints RESTful.
Spring Data JPA: Mapeo objeto-relacional (ORM) y gestión de persistencia.
H2 Database: Base de datos relacional en memoria.
Gestor de proyectos: Gradle / Maven.
🛠️ Arquitectura del Proyecto
El proyecto sigue el patrón de diseño en capas para asegurar la separación de responsabilidades:

com.farmacia.saludyvida/
├── controller/   # Expone los endpoints REST y gestiona respuestas HTTP
├── service/      # Contiene la lógica de negocio y validaciones
├── repository/   # Interfaz de acceso a datos mediante Spring Data JPA
└── model/        # Entidad Medicamentos mapeada a la BD
