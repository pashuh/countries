CREATE
EXTENSION IF NOT EXISTS "uuid-ossp";

create table country
(
        id uuid PRIMARY KEY DEFAULT uuid_generate_v1(),
        name varchar NOT NULL,
        code varchar(3) NOT NULL UNIQUE,
        coordinates jsonb NOT NULL
);
