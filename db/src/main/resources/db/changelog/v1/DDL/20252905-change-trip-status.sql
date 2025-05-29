ALTER TABLE trip ALTER COLUMN status TYPE VARCHAR USING status::text;
DROP TYPE trip_status;
CREATE TYPE trip_status AS ENUM ('AVAILABLE', 'COMPLETED', 'CANCELLED');
ALTER TABLE trip ALTER COLUMN status TYPE trip_status USING status::trip_status;
