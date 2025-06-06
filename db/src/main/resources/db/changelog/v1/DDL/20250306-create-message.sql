create sequence message_sequence
    start with 100000
    increment by 1
    cache 50;

create table message
(
    id        bigint  not null default nextval('message_sequence'),
    sender_id bigint  not null,
    client_id bigint  not null,
    role      varchar not null,
    content   text,
    time      timestamp,
    ---------------------------------------------------------------
    constraint message_id_pk primary key (id),
    constraint message_sender_id_fk foreign key (sender_id) references users (id) on delete cascade,
    constraint message_client_id_fk foreign key (client_id) references users (id) on delete cascade

);