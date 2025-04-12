create table route_intermediate_points
(
    route_id    bigint          not null,
    point_id    bigint          not null,
    sequence    int             not null ,
    ------------------------------------------------------------------------
    constraint route_intermediate_points_pk primary key(route_id, point_id, sequence),
    constraint route_intermediate_points_route_id_fk foreign key(route_id) references route(id) on delete cascade,
    constraint route_intermediate_points_point_id_fk foreign key (point_id) references point(id) on delete cascade
);

comment on table route_intermediate_points              is 'Таблица для связи m2m Route и Point';
comment on column route_intermediate_points.route_id    is 'ID маршрута';
comment on column route_intermediate_points.point_id    is 'ID точки';
comment on column route_intermediate_points.sequence    is 'Порядковый номер промежуточной точки';
