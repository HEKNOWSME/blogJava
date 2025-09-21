create table posts
(
    id      bigint           not null
        primary key,
    title   varchar(255)     not null,
    content varchar(5000)    not null,
    image   varchar(500)     null,
    likes   bigint default 1 not null,
    user_id bigint           not null,
    constraint posts_users_id_fk
        foreign key (user_id) references users (id)
);

