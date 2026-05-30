FROM postgres:17

ENV POSTGRES_DB=scripture_db
ENV POSTGRES_USER=scripture_user
ENV POSTGRES_PASSWORD=scripture_pass

COPY init.sql /docker-entrypoint-initdb.d/01_init.sql

EXPOSE 5432
