INSERT INTO users(username, password, mail)
VALUES ('Sweezy', 'qweqwe', 'dautov.292009@gmail.com'),
       ('Nyrs', 'qweqwe', 'Nyrs.132008@gmail.com'),
       ('Spongebob', 'qweqwe', 'spongebob.102008@gmail.com'),
       ('Patrick', 'qweqwe', 'patrick.92008@gmail.com');

INSERT INTO profile_picture (file_name, user_id)
VALUES ('darthvader_photo', 1),
       ('Nyrs_photo', 2),
       ('Spongebob', 3),
       ('Patrick', 4);

INSERT INTO kit_decks(kit_name, user_id)
VALUES ('Kit to learn Spanish language vocabulary', 1),
       ('Kit to learn English language vocabulary', 1),
       ('Kit to learn Japanese language vocabulary', 1),
       ('Kit to learn French language vocabulary', 2),
       ('Kit to learn Italian language vocabulary', 2),
       ('Kit to learn Russian language vocabulary', 2),
       ('Kit to learn Kyrgyz language vocabulary', 3);

SELECT * FROM kit_decks where user_id = 2;

INSERT INTO decks (deck_name, kit_id)
VALUES ('Day 1 of learning Spanish', 1),
       ('Day 2 of learning Spanish', 1),
       ('Day 3 of learning Spanish', 1),
       ('Day 4 of learning Spanish', 1),

       ('Day 1 of learning English', 2),
       ('Day 2 of learning English', 2),
       ('Day 3 of learning English', 2),
       ('Day 4 of learning English', 2),

       ('Day 1 of learning Russian', 6),
       ('Day 2 of learning Russian', 6),
       ('Day 3 of learning Russian', 6),
       ('Day 4 of learning Russian', 6);

SELECT deck_name, kit_name, user_id FROM decks join kit_decks k on decks.kit_id = k.id where kit_id = 6;
