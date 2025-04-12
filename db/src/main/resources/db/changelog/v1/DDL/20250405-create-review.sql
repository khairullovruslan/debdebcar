create sequence review_sequence
    start with 100000
    increment by 1
    cache 50;

create table review
(
    id          bigint          not null default nextval('review_sequence'),
    user_id     bigint          not null,
    trip_id     bigint          not null,
    rating      int             not null    check (rating between 1 and 5),
    description text            check       (length(description) <= 350),
    ---------------------------------------------------------------
    constraint review_id_pk         primary key (id),
    constraint review_user_id_fk    foreign key (user_id)   references users(id)    on delete cascade,
    constraint review_trip_id_fk    foreign key (trip_id)   references trip(id)     on delete cascade

);

comment on table  review                 is 'Таблица отзывов';
comment on column review.id              is 'ID отзыва';
comment on column review.user_id         is 'ID создателя отзыва';
comment on column review.trip_id         is 'ID поездки, для которого был оставлен отзыв';
comment on column review.rating          is 'Рейтинг';
comment on column review.description     is 'Текст отзыва';