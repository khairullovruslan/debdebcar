create table trip_participants
(
    trip_id     bigint,
    user_id     bigint,
    ------------------------------------------------------------------------------------------------------------------
    constraint trip_participants_pk             primary key (trip_id, user_id),
    constraint trip_participants_trip_id_fk     foreign key (trip_id)           references trip(id) on delete cascade,
    constraint trip_participants_user_id_fk     foreign key (user_id)           references users(id) on delete cascade
);
comment on table  trip_participants              is 'Таблица для связи m2m Trip и Users';
comment on column trip_participants.user_id      is 'ID пользователя';
comment on column trip_participants.trip_id      is 'ID поездки';