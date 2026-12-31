# ToolTracker

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=flat-square&logo=sqlite&logoColor=white)
![Status](https://img.shields.io/badge/Estado-En%20desarrollo-yellow?style=flat-square)

Aplicación móvil nativa para **Android** orientada al control y seguimiento de herramientas, maquinaria y partes diarios de trabajo en **Centre Verd**.

> Proyecto Integrado — 2º curso de Desarrollo de Aplicaciones Multiplataforma (DAM) · CIPFP de Mislata

---

## 🎯 Objetivo del proyecto
Digitalizar el registro diario de salida y devolución de herramientas entre el almacén y las cuadrillas de trabajo, evitando pérdidas de material, agilizando el control de stock en tiempo real y manteniendo trazabilidad sobre incidencias y averías.

## ✨ Funcionalidades planificadas
* **Control de acceso por rol:** Inicio de sesión diferenciado para *Encargado* y *Jefe de Equipo* (los *Operarios* se registran en plantilla sin credenciales de acceso).
* **Gestión de inventario:** Alta, consulta y control de stock total y disponible de herramientas y maquinaria.
* **Gestión de personal:** Registro de empleados y asignación de roles.
* **Partes diarios y checklist de retorno:** Apertura de parte con asignación de cuadrilla y herramientas, y cierre con validación de estado (*Devuelta*, *Averiada*, *No devuelta*) y registro de incidencias.
* **Transacciones SQLite:** Descuento y reposición de stock atómicos con validación previa de disponibilidad para garantizar la integridad de los datos.

## 🛠️ Tecnologías y herramientas
* **Lenguaje:** Java
* **Entorno:** Android Studio
* **Persistencia local:** SQLite (`SQLiteOpenHelper`) con claves foráneas habilitadas (`PRAGMA foreign_keys = ON`)
* **Control de versiones:** Git y GitHub (estrategia de ramas `main`, `develop` y `feat/*`)

## 🗄️ Modelo de datos
La base de datos (`tooltracker.db`) está compuesta por 5 tablas relacionadas:
* `EMPLEADO`: Personal de la empresa, rol y credenciales opcionales de acceso.
* `HERRAMIENTA`: Catálogo de herramientas/maquinaria, stock total, disponible y estado.
* `PARTE_DIARIO`: Cabecera del parte de jornada asociado a un jefe de equipo.
* `PARTE_OPERARIO`: Tabla intermedia (N:M) que vincula cada parte con los operarios asignados.
* `DETALLE_PARTE`: Líneas de herramientas retiradas, estado de retorno e incidencias.

El script DDL completo está disponible en [`sql/tooltracker.sql`](sql/tooltracker.sql).

## 📂 Estructura del proyecto
```text
ToolTracker/
├── app/src/main/java/.../
│   ├── db/        # Helper SQLite (GestionDB) con CRUD y transacciones
│   └── model/     # Modelos: Empleado, Herramienta, ParteDiario, DetalleParte
├── sql/
│   └── tooltracker.sql
└── README.md
