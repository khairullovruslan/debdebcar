UPDATE users
SET photo_url = 'd67c9a5f-ebcc-42ce-b91e-95047ab8e1aa-defaultProfilePhoto.png'
WHERE photo_url IS NULL;

ALTER TABLE users
    ALTER COLUMN photo_url
        SET NOT NULL;

ALTER TABLE users
    ALTER COLUMN photo_url
        SET DEFAULT 'd67c9a5f-ebcc-42ce-b91e-95047ab8e1aa-defaultProfilePhoto.png';