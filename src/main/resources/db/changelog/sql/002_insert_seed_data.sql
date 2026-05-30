--liquibase formatted sql
--changeset scripture-app:2 labels:baseline comment:Seed initial scripture verses
INSERT INTO scripture_verses (book, chapter, verse, text) VALUES ('Genesis', 1, 1, 'In the beginning God created the heaven and the earth.');
INSERT INTO scripture_verses (book, chapter, verse, text) VALUES ('Genesis', 1, 2, 'And the earth was without form, and void; and darkness was upon the face of the deep...');
INSERT INTO scripture_verses (book, chapter, verse, text) VALUES ('Genesis', 1, 3, 'And God said, Let there be light: and there was light.');
INSERT INTO scripture_verses (book, chapter, verse, text) VALUES ('John', 3, 16, 'For God so loved the world, that he gave his only begotten Son, that whosoever believeth in him should not perish, but have everlasting life.');
--rollback DELETE FROM scripture_verses WHERE book IN ('Genesis', 'John');