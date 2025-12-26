-- Создание базы данных если не существует
CREATE DATABASE IF NOT EXISTS db;

-- Создание таблицы для событий
CREATE TABLE IF NOT EXISTS db.user_events
(
    event_date  Date,
    event_time  DateTime,
    id          UInt64,
    event_type  String
)
ENGINE = MergeTree
PARTITION BY toYYYYMM(event_date)
ORDER BY (event_date, id);

-- Создание материализованного представления для быстрых агрегаций
CREATE MATERIALIZED VIEW IF NOT EXISTS db.daily_event_stats
ENGINE = SummingMergeTree
PARTITION BY toYYYYMM(event_date)
ORDER BY (event_date, event_type)
AS SELECT
    event_date,
    event_type,
    count() as event_count
FROM db.user_events
GROUP BY event_date, event_type;