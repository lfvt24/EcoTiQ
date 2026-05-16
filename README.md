# EcoTiQ

EcoTiQ es una aplicacion web para la gestion de tickets QR de transporte publico. El proyecto esta enfocado en la Historia de Usuario 2 del taller de Calidad de Software: venta de ticket en ventanilla.

## Informacion General

**Nombre del proyecto:** EcoTiQ  
**Tipo de aplicacion:** Aplicacion web Java empaquetada como WAR  
**Caso de negocio:** Venta fisica de tickets con codigo QR para Trole/Ecovia  
**Historia implementada:** HU2 - Venta de Ticket en ventanilla

### HU2 - Venta de Ticket en Ventanilla

Como operador de ventanilla, quiero generar y vender tickets fisicos con codigo QR a los usuarios, para permitir el acceso al transporte a quienes no compran en linea.

La implementacion permite:

- Registrar una venta de ticket desde la pantalla `/ventanilla`.
- Generar automaticamente un codigo QR unico.
- Guardar el ticket en base de datos SQLite mediante Hibernate.
- Mostrar el ticket fisico en pantalla.
- Imprimir el ticket generado desde el navegador.

## Stack Tecnologico

| Componente | Tecnologia / Version |
| --- | --- |
| Lenguaje | Java 17 |
| Build | Maven Wrapper incluido en el proyecto |
| Empaquetado | WAR |
| Backend web | Jakarta Servlet API 6.1.0 |
| Vistas | JSP + JSTL 3.0 |
| ORM | Hibernate ORM 6.4.0.Final |
| Base de datos | SQLite |
| Driver SQLite | sqlite-jdbc 3.51.1.0 |
| Persistencia | Jakarta Persistence API 3.1.0 |
| Validacion | Jakarta Validation API 3.0.2 + Hibernate Validator 8.0.0.Final |
| Servidor recomendado | Apache Tomcat 10.1.x |
| Estilos | Tailwind CSS por CDN |

## Requisitos Para Ejecutar en Otra Maquina

Instalar lo siguiente:

| Requisito | Version recomendada | Descarga oficial |
| --- | --- | --- |
| JDK | 17 | https://adoptium.net/temurin/releases/?version=17 |
| Apache Tomcat | 10.1.x | https://tomcat.apache.org/download-10.cgi |
| Git | 2.x | https://git-scm.com/downloads |
| IntelliJ IDEA Community o Ultimate | Version actual | https://www.jetbrains.com/idea/download/ |
| Maven | Opcional, 3.8+ | https://maven.apache.org/download.cgi |

Nota: Maven no es obligatorio si se usa el Maven Wrapper incluido (`mvnw.cmd` en Windows o `./mvnw` en Linux/Mac).

## Verificar Instalaciones

En PowerShell o terminal:

```powershell
java -version
git --version
```

Si instalaste Maven manualmente:

```powershell
mvn -version
```

Java debe mostrar una version 17.x.

## Estructura Principal

```text
EcoTiQ-HU2/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── src/
│   └── main/
│       ├── java/
│       │   └── org/
│       │       └── ecotiq/
│       │           ├── model/
│       │           │   ├── Ticket.java
│       │           │   ├── EstadoTicket.java
│       │           │   └── TipoVentaTicket.java
│       │           ├── repository/
│       │           ├── service/
│       │           ├── servlet/
│       │           │   ├── ServiceFactory.java
│       │           │   └── VentaVentanillaServlet.java
│       │           └── util/
│       │               └── HibernateUtil.java
│       ├── resources/
│       │   ├── hibernate.cfg.xml
│       │   └── META-INF/
│       │       └── persistence.xml
│       └── webapp/
│           ├── home.jsp
│           ├── assets/
│           │   └── img/
│           │       └── ecotiq-logo.svg
│           └── WEB-INF/
│               ├── web.xml
│               └── views/
│                   └── ecotiq/
│                       └── venta-ventanilla.jsp
```

## Base de Datos

EcoTiQ usa SQLite. No se necesita instalar un motor de base de datos adicional.

Hibernate crea/actualiza automaticamente la tabla `ticket` al iniciar la aplicacion.

Configuracion principal:

```xml
<property name="hibernate.connection.url">jdbc:sqlite:${user.home}/.ecotiq/ecotiq.db</property>
<property name="hibernate.hbm2ddl.auto">update</property>
```

Ubicacion por defecto de la base:

```text
C:\Users\TU_USUARIO\.ecotiq\ecotiq.db
```

## Compilar el Proyecto

Desde la raiz del proyecto:

```powershell
cd C:\ruta\del\proyecto\EcoTiQ-HU2
.\mvnw.cmd clean package -DskipTests
```

En Linux/Mac:

```bash
cd /ruta/del/proyecto/EcoTiQ-HU2
./mvnw clean package -DskipTests
```

El WAR se genera en:

```text
target/EcoTiQ-1.0-SNAPSHOT.war
```

## Ejecutar con IntelliJ IDEA y Tomcat

1. Abrir IntelliJ IDEA.
2. Seleccionar `File > Open`.
3. Abrir la carpeta del proyecto `EcoTiQ-HU2`.
4. Esperar a que IntelliJ cargue Maven.
5. Ir a `Run > Edit Configurations`.
6. Presionar `+`.
7. Seleccionar `Tomcat Server > Local`.
8. En `Application server`, seleccionar la carpeta donde instalaste Tomcat 10.1.x.
9. Ir a la pestana `Deployment`.
10. Presionar `+`.
11. Seleccionar `Artifact`.
12. Elegir `EcoTiQ:war exploded`.
13. En `Application context`, escribir:

```text
/EcoTiQ
```

14. Ejecutar con el boton verde.

URLs:

```text
http://localhost:8080/EcoTiQ/
http://localhost:8080/EcoTiQ/ventanilla
```

## Ejecutar Manualmente con Tomcat

1. Compilar el WAR:

```powershell
.\mvnw.cmd clean package -DskipTests
```

2. Copiar el WAR generado:

```text
target/EcoTiQ-1.0-SNAPSHOT.war
```

3. Pegar el archivo en la carpeta `webapps` de Tomcat.

Ejemplo:

```text
C:\apache-tomcat-10.1.x\webapps\
```

4. Iniciar Tomcat:

```powershell
C:\apache-tomcat-10.1.x\bin\startup.bat
```

5. Abrir en el navegador:

```text
http://localhost:8080/EcoTiQ-1.0-SNAPSHOT/
http://localhost:8080/EcoTiQ-1.0-SNAPSHOT/ventanilla
```

Para detener Tomcat:

```powershell
C:\apache-tomcat-10.1.x\bin\shutdown.bat
```

## Pantallas Disponibles

| Ruta | Descripcion |
| --- | --- |
| `/` | Pagina principal de EcoTiQ |
| `/ventanilla` | Formulario de venta de ticket en ventanilla |

## Notas Importantes

- El proyecto requiere Java 17.
- Se recomienda Tomcat 10.1.x porque el proyecto usa Jakarta Servlet 6.
- No usar Tomcat 9, ya que Tomcat 9 usa paquetes `javax.*` y este proyecto usa `jakarta.*`.
- Las pruebas unitarias no estan incluidas por ahora, porque esta entrega se centra en la implementacion funcional de la HU2.
- Tailwind CSS se carga por CDN, por lo que la interfaz necesita conexion a internet para cargar esos estilos si no estan cacheados.

## Comando Rapido de Verificacion

```powershell
.\mvnw.cmd clean package -DskipTests
```

Si todo esta correcto, Maven debe finalizar con:

```text
BUILD SUCCESS
```
