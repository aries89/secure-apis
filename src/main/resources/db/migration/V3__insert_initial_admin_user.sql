-- =========================
-- Insert initial roles
-- =========================
INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN');
INSERT INTO roles (id, name) VALUES (2, 'ROLE_USER');

-- =========================
-- Insert initial admin user
-- =========================
INSERT INTO users (id, username, password, active)
VALUES (1, 'admin', '$2a$10$E0N2F7z1KjvD0.Zqz3xuDOa7GgK1M7h3H8vIvE0RlUblfZsE9bF1K', TRUE);

-- =========================
-- Assign ROLE_ADMIN to admin user
-- =========================
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);