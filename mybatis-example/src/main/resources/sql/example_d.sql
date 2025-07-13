create table if not exists example_d
(
	id			 bigint not null primary key auto_increment,
	name		 varchar(80) not null,
	age			 bigint,
	create_time	 timestamp default now()
);