ALTER TABLE trip ALTER COLUMN status TYPE VARCHAR USING status::text;
DROP TYPE trip_status;
