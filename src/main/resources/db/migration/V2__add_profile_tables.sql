create table profiles
(
    id      bigint auto_increment
        primary key,
    phone   varchar(15)  not null,
    city    varchar(255) not null,
    user_id bigint       not null,
    constraint profiles_users_id_fk
        foreign key (user_id) references users (id)
            on delete cascade
);

