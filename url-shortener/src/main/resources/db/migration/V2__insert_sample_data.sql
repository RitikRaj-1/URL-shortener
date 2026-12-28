INSERT INTO Users (name, password, email, role)
VALUES ('Ritik Raj', 'password123', 'ritik@example.com', 'ROLE_USER'),
       ('Rahul Sharma', 'password456', 'rahul@example.com', 'ROLE_USER'),
       ('Admin User', 'admin123', 'admin@example.com', 'ROLE_ADMIN'),
       ('Priya Singh', 'priya123', 'priya@example.com', 'ROLE_USER'),
       ('Amit Kumar', 'amit123', 'amit@example.com', 'ROLE_USER');

INSERT INTO short_urls
(short_key, original_key, is_private, expires_at, created_by, click_count)
VALUES ('abc123', 'https://www.google.com', false, NULL, 1, 25),

       ('spring101', 'https://spring.io/projects/spring-boot', false,
        '2026-12-31 23:59:59', 1, 142),

       ('github01', 'https://github.com', true, NULL, 2, 57),

       ('youtube99', 'https://www.youtube.com', false,
        '2027-01-15 12:00:00', 3, 321),

       ('leetcode1', 'https://leetcode.com', false, NULL, 4, 89),

       ('private01', 'https://example.com/private-page', true,
        '2026-09-30 23:59:59', 5, 12),

       ('docs001', 'https://docs.spring.io/spring-boot/index.html',
        false, NULL, 1, 203);