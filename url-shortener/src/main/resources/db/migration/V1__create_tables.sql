CREATE TABLE IF NOT EXISTS Users
(
    id         BIGSERIAL primary key,
    name       VARCHAR(100) not null,
    password   VARCHAR(100) not null,
    email      VARCHAR(100) not null unique,
    role       VARCHAR(20)  not null default 'ROLE_USER',
    created_at timestamp    not null default current_timestamp
);

CREATE TABLE IF NOT EXISTS short_urls
(
    id           BIGSERIAL primary key,
    short_key    VARCHAR(100) NOT NULL unique,
    original_key TEXT         NOT NULL,
    is_private   BOOLEAN      not null default false,
    expires_at   timestamp,
    created_by   BIGINT,
    click_count  BIGINT       NOT NULL DEFAULT 0,
    created_at   timestamp    not null default CURRENT_TIMESTAMP,
    CONSTRAINT fk_short_urls_users foreign key (created_by) REFERENCES Users (id)
);