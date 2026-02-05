#!/bin/bash

export DB_NAME=library
export DB_USER=postgres
export PGPASSWORD=werfds#21
export PORT=5432

cd ../schema

psql -h localhost -p $PORT  -U $DB_USER -q -d $DB_NAME -f library.sql



