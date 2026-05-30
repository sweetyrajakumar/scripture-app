--liquibase formatted sql
--changeset scripture-app:1 labels:baseline comment:Create scripture_verses table
CREATE TABLE scripture_verses
(
    id      SERIAL PRIMARY KEY,
    book    VARCHAR(50),
    chapter INT,
    verse   INT,
    text    TEXT
);
--rollback DROP TABLE scripture_verses;