CREATE EXTENSION IF NOT EXISTS timescaledb;

CREATE TABLE sales_history (
    id         uuid             NOT NULL,
    time       timestamptz      NOT NULL,
    seller_id  uuid             NOT NULL,
    offer_id   varchar(64)      NOT NULL,
    category   varchar(64),
    event_type varchar(16)      NOT NULL,
    quantity   integer          NOT NULL,
    amount     numeric(12, 3)   NOT NULL,
    weight_kg  double precision NOT NULL,
    PRIMARY KEY (id, time)
);
SELECT create_hypertable('sales_history', by_range('time'));
CREATE INDEX idx_sales_history_seller_time ON sales_history (seller_id, time DESC);

CREATE TABLE forecast (
    id              uuid             PRIMARY KEY,
    seller_id       uuid             NOT NULL,
    forecast_date   date             NOT NULL,
    expected_unsold integer          NOT NULL,
    confidence      double precision NOT NULL,
    method          varchar(64)      NOT NULL,
    UNIQUE (seller_id, forecast_date)
);

CREATE TABLE price_suggestion (
    id              uuid             PRIMARY KEY,
    seller_id       uuid             NOT NULL,
    base_price      numeric(12, 3)   NOT NULL,
    suggested_price numeric(12, 3)   NOT NULL,
    discount_rate   double precision NOT NULL,
    hour_of_day     integer          NOT NULL,
    stock_level     integer          NOT NULL,
    computed_at     timestamptz      NOT NULL
);

CREATE TABLE impact_snapshot (
    seller_id        uuid             NOT NULL,
    period           varchar(7)       NOT NULL,
    baskets_sold     integer          NOT NULL,
    kg_saved         double precision NOT NULL,
    dinars_recovered numeric(14, 3)   NOT NULL,
    PRIMARY KEY (seller_id, period)
);

CREATE TABLE reminder_setting (
    seller_id     uuid        PRIMARY KEY,
    reminder_time time        NOT NULL,
    enabled       boolean     NOT NULL,
    last_sent_at  timestamptz
);
