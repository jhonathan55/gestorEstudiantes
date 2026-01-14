# Gestor de Estudiantes 

Este proyecto es una aplicación Java de consola que permite registrar estudiantes, mostrar la lista completa y filtrar los aprobados según su nota final.

## Funcionalidades

- Registrar múltiples estudiantes con nombre, edad y nota
- Validación de entradas: no se permiten notas fuera de rango ni edades inválidas
- Mostrar todos los estudiantes registrados
- Mostrar solo los estudiantes aprobados (nota ≥ 6.0)
- Menú interactivo por consola

##  Tecnologías utilizadas
- Java 17+ 
- Gradle (opcional si usaste la plantilla Gradle)
- IDE recomendado: VS Code, IntelliJ IDEA o Eclipse

##  Estructura del Proyecto

gestorestudiantes/
├── model/
│ └── Estudiante.java
├── services/
│ └── EstudianteService.java
├── App.java
└── README.md

## Requisitos

- Java JDK 17 o superior
- Gradle (si usas la versión con build automatizado)
- Terminal o consola para ejecutar

##  Ejecución

### Desde terminal

Compilar:

javac gestorestudiantes/model/Estudiante.java gestorestudiantes/services/EstudianteService.java gestorestudiantes/App.java
Autor

Jhonathan F. Gutierrez S/

Docente en Intelsoft.cl

