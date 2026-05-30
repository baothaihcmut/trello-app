CREATE TABLE users (
    id                     BIGSERIAL PRIMARY KEY,
    first_name             TEXT NOT NULL,
    last_name              TEXT NOT NULL,
    email                  TEXT UNIQUE NOT NULL,
    auth_provider          TEXT NOT NULL,
    avatar_url             TEXT NOT NULL DEFAULT '',
    current_refresh_token  TEXT NOT NULL DEFAULT '',
    last_login_at          TIMESTAMPTZ,
    created_at             TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at             TIMESTAMPTZ NOT NULL DEFAULT NOW()
);