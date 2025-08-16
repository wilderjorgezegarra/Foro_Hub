create table topicos (
	id bigint not null auto_increment,
	titulo varchar(80) not null,
	mensaje varchar(800) not null,
	fecha_de_creacion varchar(10) not null,
	autor varchar(20) not null,
	curso varchar(80) not null,
	primary key(id)
);
