-- Online Job Portal : MySQL 8 schema
CREATE DATABASE IF NOT EXISTS job_portal CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE job_portal;

CREATE TABLE IF NOT EXISTS users (
  id            INT AUTO_INCREMENT PRIMARY KEY,
  name          VARCHAR(100) NOT NULL,
  email         VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role          VARCHAR(20)  NOT NULL,           -- SEEKER or RECRUITER
  created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS jobs (
  id           INT AUTO_INCREMENT PRIMARY KEY,
  recruiter_id INT           NOT NULL,
  title        VARCHAR(150)  NOT NULL,
  company      VARCHAR(100)  NOT NULL,
  location     VARCHAR(100)  NOT NULL,
  salary       VARCHAR(50),
  description  TEXT          NOT NULL,
  posted_at    TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_jobs_recruiter FOREIGN KEY (recruiter_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS applications (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  job_id     INT         NOT NULL,
  seeker_id  INT         NOT NULL,
  status     VARCHAR(20) NOT NULL DEFAULT 'APPLIED',   -- APPLIED, SHORTLISTED, REJECTED
  applied_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_app_job    FOREIGN KEY (job_id)    REFERENCES jobs(id)  ON DELETE CASCADE,
  CONSTRAINT fk_app_seeker FOREIGN KEY (seeker_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT uq_job_seeker UNIQUE (job_id, seeker_id)  -- one application per job per seeker
);
