create table post_categories
(
    post_id     bigint not null,
    category_id int not null,
        primary key (post_id, category_id),
    constraint post_categories_categories_id_fk
        foreign key (category_id) references categories (id)
            on delete cascade,
    constraint post_categories_posts_id_fk
        foreign key (post_id) references posts (id)
            on delete cascade
);
alter table posts
    drop foreign key posts_users_id_fk;

alter table posts
    add constraint posts_users_id_fk
        foreign key (user_id) references users (id)
            on delete cascade;

