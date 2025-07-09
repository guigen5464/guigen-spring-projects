create database if not exists example_abc;

use example_abc;

create table if not exists example_abc
(
    id          bigint not null primary key auto_increment,
    name        varchar(255),
    creator_id  bigint,
    create_time timestamp,
    update_time timestamp
);

insert ignore into example_abc(id, name, creator_id, create_time, update_time)
values (1, 'Zhuguli', null, now(), now()),
       (2, 'Wangdabao', 1, now(), now()),
       (3, 'Dashu', 1, now(), now());