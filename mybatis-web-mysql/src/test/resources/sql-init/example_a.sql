create table if not exists example_aaa
(
	id			 bigint not null primary key auto_increment,
	name		 varchar(255) not null,
	creator_id	 bigint,
	create_time	 timestamp default now(),
	update_time	 timestamp
);