CREATE TABLE trip_requests (
    id UUID PRIMARY KEY,

    name VARCHAR(30) NOT NULL,
    author VARCHAR(50) NOT NULL,
    department VARCHAR(50) NOT NULL,
    description VARCHAR(100) NOT NULL,
    category VARCHAR(30) NOT NULL,

    budget NUMERIC(12, 2) NOT NULL
        CHECK (budget > 0),

    status VARCHAR(30) NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);