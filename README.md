<h1 align="center"> Foro Hub – Challenge – Back End </h1>

## Descripción de su proyecto:
Vamos a realizar una API Rest con la temática de un Foro, un lugar donde las personas puedan crear sus tópicos, dudas, realizar sugerencias e interactuar con otras personas.

## a.- Herramienta Trello.
Utilizamos esta herramienta de colaboración/gestión para seguir una secuencia ordenada en el desarrollo del aplicativo Foro Hub - Challege java Back End.
 https://trello.com/b/9DeAlIsq/foro-hub-challenge-back-end


## b.- Utilizaremos Insomnia 
Para facilitar la interacción, diseño, depuración y pruebas con las APIs; también enviaremos solicitudes HTTP a APIs web y probaremos su funcionalidad. 
	   Tendremos las siguientes requisiciones.
	-	Registro de tópico: POST: http://localhost:8080/topicos
	-	Lista de tópicos:    GET: http://localhost:8080/topicos
	-	Actualizar tópico:  PUT: http://localhost:8080/topicos
	-	Borrar tópico:      Delete: http://localhost:8080/topicos


## c.- Tecnologías Utilizadas:
Configuración del entorno y configuración del proyecto:
    - Java JDK versión "17.0.14" 2025-01-21 LTS
    - Maven http://maven.apache.org/POM/4.0.0
	- Spring Boot 3.
	- Base de Datos MySQL Workbench 8.0 (64 bits).
    - IntelliJ IDEA 2025.1.1.1 (Community Edition)
	- Proyecto en formato JAR.

   Dependencias agregadas al proyecto:
	-	Spring Initializr.
	-	Lombok.
	-	Spring Web.
	-	Spring Boot DevTools.
	-	Spring Data JPA. 
	-	Flyway Migration.
	-	MySQL Driver. 
	-	Validation.


## d.- Configuracion del Proyecto:
	1.- Clonar el repositorio a Git Hub. 
		https://github.com/wilderjorgezegarra/Foro_Hub.git
		
	2.- Crear la Base de Datos llamada: forohub_api
		 Tendremos interacción con la Base de Datos para grabar los datos.
		 Los campos de la tabla tópico tendrán los siguientes campos:
		-	Crear un tópico.
		-	ID del Usuario.
		-	Título del tópico.
		-	Mensaje del tópico.
		-	Fecha de Creación del tópico.
		-	Autor. 
		-	Nombre del curso al que se refiere este tópico.
	
	3.- Utilizamos 2 variables para Flyway Migration:
		- V1__create-table-topicos.sql		
			create table topicos (
			       id bigint not null auto_increment,
			       titulo varchar(100) not null unique,
			       mensaje varchar(100) not null,
			       fecha_de_creacion varchar(10) not null,
			       autor varchar(30) not null,
			       curso varchar(100) not null,
			       primary key(id)
			);
	         
		- V2__alter-table-topico-add-column-activo.sql
			alter table topicos add activo tinyint;
			update topicos set activo = 1;
				
	4.- Estructura del proyecto.
			│   │   ├───java
			│   │   │     └──forohub
			│   │   │           ├───dto		 #Clases que contiene datos.
			│   │   │           ├───entities    #Entidas JPA.
			│   │   │           ├───principal	 #Lógica principal.
			│   │   │           ├───repository	 #Interfaces de Repositorio.


## e.- Este proyecto es de código abierto y está disponible bajo la licencia MIT. Siéntete libre de usarlo y adaptarlo a tus necesidades.


## f.- Persona que Desarrolla el Proyecto.
    Alumno de Alura Latam G8: Wilder, JORGE ZEGARRA.


## g.- Asesoría.
	-	Clases dictadas por el instructor Bruno Darío Fernández Ellerbach.
	-	Aplicación Discord y preguntas en el FORO de Alura Latam ONE Student Oracle.
