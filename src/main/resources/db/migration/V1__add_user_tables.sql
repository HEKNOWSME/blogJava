create table users
(
    id       bigint auto_increment primary key,
    email    varchar(255) not null,
    password VARCHAR(255) not null
);

