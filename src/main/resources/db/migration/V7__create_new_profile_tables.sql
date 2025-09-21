create table profiles
(
    user_id bigint       not null
        primary key,
    city    varchar(255) not null,
    phone   varchar(15)  not null,
    constraint profiles_users_id_fk
        foreign key (user_id) references users (id)
            on delete cascade
);

