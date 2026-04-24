CREATE TABLE users (
    id bigint NOT NULL AUTO_INCREMENT,
    username varchar(45) NOT NULL,
    password varchar(45) NOT NULL,
    avatar_reference varchar(45)  DEFAULT NULL,
    bio varchar(225) DEFAULT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE songs (
    id bigint NOT NULL AUTO_INCREMENT,
    name varchar(45) NOT NULL,
    album_name varchar(45) DEFAULT NULL,
    cover varchar(45) DEFAULT NULL,
    length double DEFAULT NULL,
    user_id bigint NOT NULL,
    PRIMARY KEY (id, user_id),
    CONSTRAINT songs_users_id_fk
        FOREIGN KEY (user_id) REFERENCES users (id) 
            ON DELETE CASCADE
);

CREATE TABLE posts (
    id bigint NOT NULL AUTO_INCREMENT,
    body varchar(45) DEFAULT NULL,
    user_id bigint NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT posts_users_id_fk
        FOREIGN KEY (user_id) REFERENCES users (id)
            ON DELETE CASCADE
);

CREATE TABLE connections (
    id bigint NOT NULL AUTO_INCREMENT,
    following_id bigint NOT NULL,
    user_id bigint NOT NULL,
    mutual tinyint NOT NULL,
    PRIMARY KEY (id, following_id, user_id),
    CONSTRAINT connections_following_id_fk
        FOREIGN KEY (following_id) REFERENCES users (id)
            ON DELETE CASCADE,
    CONSTRAINT connections_user_id_fk
        FOREIGN KEY (user_id) REFERENCES users (id)
            ON DELETE CASCADE
);