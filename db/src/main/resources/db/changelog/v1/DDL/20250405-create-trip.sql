create sequence trip_sequence
    start with 100000
    increment by 1
    cache 50;

create table trip
(
    id              bigint              not null default nextval('trip_sequence'),
    user_id         bigint,
    route_id        bigint              not null,
    trip_date_time  timestamp           not null,
    available_seats int                 not null,
    price           decimal(10, 2)      not null,
    status          trip_status         not null,
    ---------------------------------------------------------------------------------------------
    constraint trip_id_pk           primary key(id),
    constraint trip_user_id_fk      foreign key (user_id)   references users(id) on delete set null,
    constraint trip_route_id_fk     foreign key (route_id)  references route(id) on delete cascade
);

comment on table  trip                 is 'Таблица поездок';
comment on column trip.id              is 'ID поездки';
comment on column trip.user_id         is 'ID создателя поездки';
comment on column trip.route_id        is 'ID маршрута поездки';
comment on column trip.trip_date_time  is 'Время начала поездки';
comment on column trip.available_seats is 'Количество свободных мест';
comment on column trip.price           is 'Цена билета';
comment on column trip.status          is 'Статус поездки';