create type trip_status as enum ('available', 'completed', 'cancelled');

comment on type trip_status is 'Enum для статуса поездки';