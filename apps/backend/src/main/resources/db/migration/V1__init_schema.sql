CREATE TABLE IF NOT EXISTS shops (
    id UUID PRIMARY KEY,
    shop_domain VARCHAR(255) NOT NULL UNIQUE,
    access_token_encrypted TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id UUID PRIMARY KEY,
    shop_id UUID NOT NULL REFERENCES shops(id),
    shopify_product_id VARCHAR(128) NOT NULL,
    title VARCHAR(512) NOT NULL,
    image_url TEXT,
    handle VARCHAR(255),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS videos (
    id UUID PRIMARY KEY,
    shop_id UUID NOT NULL REFERENCES shops(id),
    source_type VARCHAR(64) NOT NULL,
    source_url TEXT NOT NULL,
    status VARCHAR(64) NOT NULL,
    duration_sec INTEGER,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS tag_suggestions (
    id UUID PRIMARY KEY,
    video_id UUID NOT NULL REFERENCES videos(id),
    timestamp_sec INTEGER NOT NULL,
    product_id UUID NOT NULL REFERENCES products(id),
    confidence DOUBLE PRECISION NOT NULL,
    bbox_json TEXT NOT NULL,
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS feeds (
    id UUID PRIMARY KEY,
    shop_id UUID NOT NULL REFERENCES shops(id),
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS feed_videos (
    feed_id UUID NOT NULL REFERENCES feeds(id),
    video_id UUID NOT NULL REFERENCES videos(id),
    sort_order INTEGER NOT NULL,
    PRIMARY KEY (feed_id, video_id)
);

CREATE INDEX IF NOT EXISTS idx_products_shop_id ON products(shop_id);
CREATE INDEX IF NOT EXISTS idx_videos_shop_id_created_at ON videos(shop_id, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_tag_suggestions_video_id_status_timestamp ON tag_suggestions(video_id, status, timestamp_sec);
CREATE INDEX IF NOT EXISTS idx_feed_videos_feed_id_sort_order ON feed_videos(feed_id, sort_order);
