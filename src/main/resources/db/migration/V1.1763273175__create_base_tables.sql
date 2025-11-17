CREATE TABLE users (
    id bigserial primary key,
    username varchar unique not null,
    password varchar not null,
    mail varchar unique not null,
    date_registration date default now()
);

CREATE TABLE profile_picture(
    id bigserial primary key,
    file_name varchar not null,
    user_id bigint references users(id) unique
);

CREATE TABLE IF NOT EXISTS kit_decks(
    id bigserial primary key,
    kit_name varchar not null,
    date_created date default now(),
    user_id bigint references users(id),
    is_public boolean default true
);

CREATE TABLE IF NOT EXISTS decks(
    id bigserial primary key,
    deck_name varchar not null,
    date_created date default now(),
    kit_id bigint references kit_decks(id)
);

CREATE TABLE IF NOT EXISTS flash_cards(
    id bigserial primary key,
    word varchar not null,
    word_translation varchar,
    date_created date default now(),
    deck_id bigint references decks(id)
);

CREATE TABLE IF NOT EXISTS user_card_progress(
    id bigserial primary key,
    user_id bigint references users(id),   -- Кто учит
    flash_card_id bigint references flash_cards(id),--Что учит
    next_review_at timestamp with time zone not null default now(),
    correct_answers int default 0,
    UNIQUE (user_id, flash_card_id) -- Гарантирует что запись не будет повторяться
);

CREATE TABLE IF NOT EXISTS picture_for_card(
    id bigserial primary key,
    file_name varchar not null,
    flash_card_id bigint references flash_cards(id)
);