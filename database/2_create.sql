CREATE TABLE players (
                         id SERIAL PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         nationality VARCHAR(50) NOT NULL,
                         club VARCHAR(100) NOT NULL,
                         birthdate DATE NOT NULL,
                         height INT NOT NULL,
                         position VARCHAR(50) NOT NULL,
                         preferred_foot VARCHAR(20) NOT NULL
);

CREATE TABLE player_records (
                                id SERIAL PRIMARY KEY,
                                player_id INT NOT NULL REFERENCES players(id) ON DELETE CASCADE,
                                record_date DATE NOT NULL,
                                speed_10m DECIMAL(4, 2),
                                speed_30m DECIMAL(4, 2),
                                mas_test DECIMAL(4, 2),
                                minutes_played INT DEFAULT 0,
                                goals INT DEFAULT 0,
                                assists INT DEFAULT 0

);

