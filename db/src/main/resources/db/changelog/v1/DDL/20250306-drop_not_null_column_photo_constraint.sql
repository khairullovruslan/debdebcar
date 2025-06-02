ALTER TABLE users
    ALTER COLUMN photo_url DROP NOT NULL;

ALTER TABLE users
    ALTER COLUMN photo_url SET DEFAULT 'd67c9a5f-ebcc-42ce-b91e-95047ab8e1aa-defaultProfilePhoto.png';