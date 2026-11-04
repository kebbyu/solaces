ALTER TABLE connections
    DROP COLUMN mutual;

ALTER TABLE connections
    RENAME COLUMN user_id TO follower_id;

ALTER TABLE connections
    ADD COLUMN created_at TIMESTAMP NOT NULL;

ALTER TABLE posts
    RENAME COLUMN time_created TO created_at;

ALTER TABLE songs
    RENAME COLUMN time_created TO created_at;

ALTER TABLE users
    RENAME COLUMN time_created TO created_at;