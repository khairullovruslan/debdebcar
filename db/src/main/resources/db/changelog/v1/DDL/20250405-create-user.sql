-- users
create sequence users_sequence
    start with 100000
    increment by 1
    cache 50;

create table users
(
    id           bigint         not null default nextval('users_sequence'),
    login        varchar(100)   not null,
    password     varchar(256)   not null,
    email        varchar(256)   not null,
    phone_number varchar(15),
    photo_url    varchar(256),
    ----------------------------------------------------------------------
    constraint users_id_pk          primary key (id),
    constraint users_login_uq       unique(login),
    constraint users_email_uq       unique(email)
);

comment on table  users              is 'Таблица пользователей';
comment on column users.id           is 'ID пользователя';
comment on column users.password     is 'Пароль пользователя';
comment on column users.email        is 'Email пользователя';
comment on column users.phone_number is 'Телефонный номер пользователя';
comment on column users.photo_url    is 'Ссылка на фотографию профиля пользователя';