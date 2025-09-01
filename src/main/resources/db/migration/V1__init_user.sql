CREATE SEQUENCE IF NOT EXISTS app_user_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE app_user
(
    id       BIGINT NOT NULL,
    username VARCHAR(255),
    password VARCHAR(255),
    role     VARCHAR(255),
    CONSTRAINT pk_app_user PRIMARY KEY (id)
);

-- Utente di test (password: 'admin')
INSERT INTO app_user (id, username, password, role) VALUES
    (nextval('app_user_seq'), 'admin', '$2a$12$cpWoYYbftzSP/QMSZ8L3l.CAZu5kJ/6MKlrByljVDJ.cvoo7u3odG', 'admin');

