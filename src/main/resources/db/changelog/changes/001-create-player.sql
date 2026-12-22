CREATE TABLE players (
    id BIGINT UNIQUE NOT NULL PRIMARY KEY,
    steam_id BIGINT UNIQUE NOT NULL,
    display_name VARCHAR(500) NOT NULL,
    avatar_url VARCHAR(500),
    xp BIGINT NOT NULL DEFAULT 0,
    seconds_typed BIGINT NOT NULL DEFAULT 0,
    hidden_from_boards BOOL NOT NULL DEFAULT false,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
--rollback DROP TABLE players;
