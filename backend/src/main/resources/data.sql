INSERT INTO player
    (id, name, affinity, position, kick, body, control, guard, stamina, guts, created_at, updated_at)
    VALUES
    ('mark-evans', 'Mark Evans', 'MOUNTAIN', 'GOALKEEPER', 72, 72, 70, 77, 69, 79, NOW(), NOW()),
    ('joseph-king', 'Joseph King', 'FIRE', 'GOALKEEPER', 72, 75, 69, 72, 74, 60, NOW(), NOW()),

    ('jack-wallside', 'Jack Wallside','MOUNTAIN', 'DEFENDER', 62, 68, 62, 66, 54, 54, NOW(), NOW()),
    ('malcom-night', 'Malcom Night', 'FIRE', 'DEFENDER', 63, 76, 68, 78, 64, 70, NOW(), NOW()),

    ('jude-sharp', 'Jude Sharp', 'WIND', 'MIDFIELD', 63, 79, 79, 79, 76, 68, NOW(), NOW()),
    ('Byron Love', 'byron-love', 'FOREST', 'MIDFIELD', 79, 69, 77, 70, 68, 67, NOW(), NOW()),

    ('axel-blaze', 'Axel Blaze', 'FIRE', 'FORWARD', 79, 66, 76, 64, 68, 60, NOW(), NOW()),
    ('shadow-cimmerian', 'Shadow Cimmerian', 'FOREST', 'FORWARD', 60, 74, 68, 73, 60, 64, NOW(), NOW())
;

INSERT INTO hissatsu
    (id, name, affinity, type, power, created_at, updated_at)
    VALUES
    ('god-hand', 'Mano celestial', 'MOUNTAIN', 'CATCH', 46, NOW(), NOW()),
    ('power-shield', 'Campo de fuerza', 'FIRE', 'CATCH', 31, NOW(), NOW()),

    ('the-wall', 'El muro', 'MOUNTAIN', 'DEFENSE', 31, NOW(), NOW()),
    ('spinning-cut', 'Corte giratorio', 'WIND', 'DEFENSE', 46, NOW(), NOW()),

    ('illusion-ball', 'Espejismo de balón', 'FOREST', 'DRIBBLE', 37, NOW(), NOW()),
    ('heavens-time', 'Hora celestial', 'WIND', 'DRIBBLE', 75, NOW(), NOW()),

    ('fire-tornado', 'Tornado de fuego', 'FIRE', 'SHOOT', 53, NOW(), NOW()),
    ('dark-tornado', 'Tornado oscuro', 'FOREST', 'SHOOT', 68, NOW(), NOW())
;
