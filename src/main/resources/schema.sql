DROP TABLE IF EXISTS trip_view;
DROP VIEW IF EXISTS trip_view;

CREATE VIEW trip_view AS
SELECT id,source,destination FROM trip
