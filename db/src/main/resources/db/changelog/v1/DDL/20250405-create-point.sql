create sequence point_sequence
    start with 100000
    increment by 1
    cache 50;

create table point
(
    id        bigint            not null default nextval('point_sequence'),
    lat       double precision  not null,
    lng       double precision  not null,
    name      VARCHAR(255)      not null,
    country   VARCHAR(100)      not null,
    state     VARCHAR(100)      not null,
    osm_value VARCHAR(255)      not null,
    ----------------------------------------------------------------------
    constraint point_id_pk          primary key (id),
    constraint point_lat_lng_uq     unique (lat, lng)
);

comment on table  point              is 'Таблица точки на карте';
comment on column point.id           is 'ID точки';
comment on column point.lat          is 'Широта точки';
comment on column point.lng          is 'Долгота точки';
comment on column point.name         is 'Наименование точки';
comment on column point.country      is 'Страна точки';
comment on column point.state        is 'State точки'; --республика
comment on column point.osm_value    is 'Тип точки';