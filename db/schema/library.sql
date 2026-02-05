-- ** Database generated with pgModeler (PostgreSQL Database Modeler).
-- ** pgModeler version: 1.2.0
-- ** PostgreSQL version: 17.0
-- ** Project Site: pgmodeler.io
-- ** Model Author: ---

-- ** Database creation must be performed outside a multi lined SQL file. 
-- ** These commands were put in this file only as a convenience.

-- object: new_database | type: DATABASE --
-- DROP DATABASE IF EXISTS new_database;
CREATE DATABASE new_database;
-- ddl-end --


-- object: library | type: SCHEMA --
-- DROP SCHEMA IF EXISTS library CASCADE;
CREATE SCHEMA library;
-- ddl-end --
ALTER SCHEMA library OWNER TO postgres;
-- ddl-end --

SET search_path TO pg_catalog,public,library;
-- ddl-end --

-- object: library.authors | type: TABLE --
-- DROP TABLE IF EXISTS library.authors CASCADE;
CREATE TABLE library.authors (
	sid bigserial NOT NULL,
	first_name varchar(60) NOT NULL,
	last_name varchar(60) NOT NULL,
	CONSTRAINT author_pk PRIMARY KEY (sid)
);
-- ddl-end --
ALTER TABLE library.authors OWNER TO postgres;
-- ddl-end --

-- object: idx_author_last_name | type: INDEX --
-- DROP INDEX IF EXISTS library.idx_author_last_name CASCADE;
CREATE INDEX idx_author_last_name ON library.author
USING btree
(
	last_name
);
-- ddl-end --

-- object: library.books | type: TABLE --
-- DROP TABLE IF EXISTS library.books CASCADE;
CREATE TABLE library.books (
	sid bigserial NOT NULL,
	title varchar(255) NOT NULL,
	isbn varchar(20) NOT NULL,
	publication_date date,
	author_sid bigint NOT NULL,
	CONSTRAINT book_isbn_unique UNIQUE (isbn),
	CONSTRAINT book_pk PRIMARY KEY (sid)
);
-- ddl-end --
ALTER TABLE library.books OWNER TO postgres;
-- ddl-end --

-- object: idx_book_title | type: INDEX --
-- DROP INDEX IF EXISTS library.idx_book_title CASCADE;
CREATE INDEX idx_book_title ON library.books
USING btree
(
	title
);
-- ddl-end --

-- object: idx_isbn | type: INDEX --
-- DROP INDEX IF EXISTS library.idx_isbn CASCADE;
CREATE INDEX idx_isbn ON library.books
USING btree
(
	isbn
);
-- ddl-end --

-- object: fk_book_author | type: CONSTRAINT --
-- ALTER TABLE library.books DROP CONSTRAINT IF EXISTS fk_book_author CASCADE;
ALTER TABLE library.books ADD CONSTRAINT fk_book_author FOREIGN KEY (author_sid)
REFERENCES library.authors (sid) MATCH SIMPLE
ON DELETE RESTRICT ON UPDATE CASCADE;
-- ddl-end --


