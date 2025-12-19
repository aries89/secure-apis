-- =========================
-- Users table constraints
-- =========================
ALTER TABLE users
ADD CONSTRAINT uq_users_username UNIQUE (username);

-- =========================
-- Roles table constraints
-- =========================
ALTER TABLE roles
ADD CONSTRAINT uq_roles_name UNIQUE (name);

-- =========================
-- User_roles join table constraints
-- =========================
ALTER TABLE user_roles
ADD CONSTRAINT pk_user_roles PRIMARY KEY (user_id, role_id);

ALTER TABLE user_roles
ADD CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id)
REFERENCES users(id)
ON DELETE CASCADE;

ALTER TABLE user_roles
ADD CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id)
REFERENCES roles(id)
ON DELETE CASCADE;

-- =========================
-- Projects table constraints
-- =========================
ALTER TABLE projects
ADD CONSTRAINT fk_projects_user FOREIGN KEY (user_id)
REFERENCES users(id)
ON DELETE CASCADE;

-- =========================
-- Tasks table constraints
-- =========================
ALTER TABLE tasks
ADD CONSTRAINT fk_tasks_user FOREIGN KEY (user_id)
REFERENCES users(id)
ON DELETE SET NULL;

ALTER TABLE tasks
ADD CONSTRAINT fk_tasks_project FOREIGN KEY (project_id)
REFERENCES projects(id)
ON DELETE CASCADE;
