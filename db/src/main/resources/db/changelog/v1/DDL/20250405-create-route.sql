create sequence route_sequence
    start with 100000
    increment by 1
    cache 50;

create table route
(
    id              bigint                  not null        default nextval('route_sequence'),
    user_id         bigint,
    start_point_id  bigint                  not null,
    finish_point_id bigint                  not null,
    distance        decimal(10, 2)          default 0,
    ------------------------------------------------------------------------------------------------------
    constraint route_id_pk              primary key(id),
    constraint route_user_id_fk         foreign key(user_id)         references users(id) on delete set null,
    constraint route_start_point_id_fk  foreign key(start_point_id)  references point(id) on delete cascade,
    constraint route_finish_point_id_fk foreign key(finish_point_id) references point(id) on delete cascade

);

comment on table  route                 is 'Таблица маршрута';
comment on column route.id              is 'ID маршрута';
comment on column route.distance        is 'Протяженность маршрута в км';
comment on column route.user_id         is 'ID создателя маршрута';
comment on column route.start_point_id  is 'ID начальной точки маршрута';
comment on column route.finish_point_id is 'ID конечной точки маршрута';