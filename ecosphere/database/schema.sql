-- ============================================================
-- EcoSphere ESG Platform | MySQL 8 Schema | v1.0.0
-- Fully ordered - no FK violations on fresh run
-- Usage:  mysql -u root -p < schema.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS ecosphere_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecosphere_db;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS audit_logs;
DROP TABLE IF EXISTS notification_settings;
DROP TABLE IF EXISTS notifications;
DROP TABLE IF EXISTS esg_configurations;
DROP TABLE IF EXISTS reward_redemptions;
DROP TABLE IF EXISTS employee_badges;
DROP TABLE IF EXISTS challenge_participations;
DROP TABLE IF EXISTS employee_participations;
DROP TABLE IF EXISTS policy_acknowledgements;
DROP TABLE IF EXISTS compliance_issues;
DROP TABLE IF EXISTS audits;
DROP TABLE IF EXISTS esg_policies;
DROP TABLE IF EXISTS diversity_metrics;
DROP TABLE IF EXISTS department_scores;
DROP TABLE IF EXISTS carbon_transactions;
DROP TABLE IF EXISTS environmental_goals;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS emission_factors;
DROP TABLE IF EXISTS challenges;
DROP TABLE IF EXISTS csr_activities;
DROP TABLE IF EXISTS rewards;
DROP TABLE IF EXISTS badges;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS password_reset_tokens;
DROP TABLE IF EXISTS refresh_tokens;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS departments;
SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================
-- TABLE 1: departments (self-referencing parent)
-- ============================================================
CREATE TABLE departments (
    id             BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(150) NOT NULL,
    code           VARCHAR(50)  NOT NULL,
    head_name      VARCHAR(150),
    parent_id      BIGINT UNSIGNED DEFAULT NULL,
    employee_count INT          NOT NULL DEFAULT 0,
    status         ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    deleted        TINYINT(1)   NOT NULL DEFAULT 0,
    created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by     VARCHAR(100),
    updated_by     VARCHAR(100),
    CONSTRAINT uq_dept_code   UNIQUE (code),
    CONSTRAINT fk_dept_parent FOREIGN KEY (parent_id)
        REFERENCES departments(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_dept_status ON departments(status);
CREATE INDEX idx_dept_parent ON departments(parent_id);

-- ============================================================
-- TABLE 2: users
-- ============================================================
CREATE TABLE users (
    id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    employee_id       VARCHAR(50)  NOT NULL,
    first_name        VARCHAR(100) NOT NULL,
    last_name         VARCHAR(100) NOT NULL,
    email             VARCHAR(255) NOT NULL,
    password_hash     VARCHAR(255) NOT NULL,
    role              ENUM('SUPER_ADMIN','ADMIN','ESG_MANAGER',
                           'HR_MANAGER','EMPLOYEE','AUDITOR')
                      NOT NULL DEFAULT 'EMPLOYEE',
    department_id     BIGINT UNSIGNED DEFAULT NULL,
    job_title         VARCHAR(150),
    gender            ENUM('MALE','FEMALE','OTHER','PREFER_NOT_TO_SAY'),
    date_of_joining   DATE,
    phone             VARCHAR(30),
    avatar_url        VARCHAR(500),
    xp_points         INT UNSIGNED NOT NULL DEFAULT 0,
    redeemable_points INT UNSIGNED NOT NULL DEFAULT 0,
    is_active         TINYINT(1)   NOT NULL DEFAULT 1,
    email_verified    TINYINT(1)   NOT NULL DEFAULT 0,
    deleted           TINYINT(1)   NOT NULL DEFAULT 0,
    created_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by        VARCHAR(100),
    updated_by        VARCHAR(100),
    CONSTRAINT uq_user_email  UNIQUE (email),
    CONSTRAINT uq_user_emp_id UNIQUE (employee_id),
    CONSTRAINT fk_user_dept   FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_user_role   ON users(role);
CREATE INDEX idx_user_dept   ON users(department_id);
CREATE INDEX idx_user_active ON users(is_active);

-- ============================================================
-- TABLE 3: refresh_tokens
-- ============================================================
CREATE TABLE refresh_tokens (
    id         BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    user_id    BIGINT UNSIGNED NOT NULL,
    token      VARCHAR(512)    NOT NULL,
    expires_at DATETIME        NOT NULL,
    revoked    TINYINT(1)      NOT NULL DEFAULT 0,
    created_at DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_refresh_token UNIQUE (token),
    CONSTRAINT fk_rt_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 4: password_reset_tokens
-- ============================================================
CREATE TABLE password_reset_tokens (
    id         BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    user_id    BIGINT UNSIGNED NOT NULL,
    token      VARCHAR(255)    NOT NULL,
    expires_at DATETIME        NOT NULL,
    used       TINYINT(1)      NOT NULL DEFAULT 0,
    created_at DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_prt_token UNIQUE (token),
    CONSTRAINT fk_prt_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 5: categories
-- ============================================================
CREATE TABLE categories (
    id          BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    code        VARCHAR(50)  NOT NULL,
    type        ENUM('CSR_ACTIVITY','CHALLENGE','GENERAL') NOT NULL,
    description TEXT,
    status      ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    deleted     TINYINT(1)  NOT NULL DEFAULT 0,
    created_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by  VARCHAR(100),
    updated_by  VARCHAR(100),
    CONSTRAINT uq_category_code UNIQUE (code)
) ENGINE=InnoDB;
CREATE INDEX idx_category_type ON categories(type);

-- ============================================================
-- TABLE 6: emission_factors
-- ============================================================
CREATE TABLE emission_factors (
    id           BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(200) NOT NULL,
    category     VARCHAR(100) NOT NULL,
    source_type  ENUM('PURCHASE','MANUFACTURING','EXPENSE','FLEET','OTHER') NOT NULL,
    factor_value DECIMAL(18,6) NOT NULL,
    unit         VARCHAR(50)  NOT NULL,
    co2_unit     VARCHAR(50)  NOT NULL DEFAULT 'kgCO2e',
    description  TEXT,
    valid_from   DATE,
    valid_to     DATE,
    status       ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    deleted      TINYINT(1)  NOT NULL DEFAULT 0,
    created_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by   VARCHAR(100),
    updated_by   VARCHAR(100)
) ENGINE=InnoDB;
CREATE INDEX idx_ef_source ON emission_factors(source_type);
CREATE INDEX idx_ef_status ON emission_factors(status);

-- ============================================================
-- TABLE 7: products
-- ============================================================
CREATE TABLE products (
    id                 BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name               VARCHAR(200) NOT NULL,
    sku                VARCHAR(100),
    emission_factor_id BIGINT UNSIGNED DEFAULT NULL,
    carbon_footprint   DECIMAL(18,4),
    recyclable         TINYINT(1) DEFAULT 0,
    sustainable_source TINYINT(1) DEFAULT 0,
    esg_rating         ENUM('A','B','C','D','F'),
    description        TEXT,
    status             ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    deleted            TINYINT(1)  NOT NULL DEFAULT 0,
    created_at         DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by         VARCHAR(100),
    updated_by         VARCHAR(100),
    CONSTRAINT fk_product_ef FOREIGN KEY (emission_factor_id)
        REFERENCES emission_factors(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 8: environmental_goals
-- ============================================================
CREATE TABLE environmental_goals (
    id            BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(255) NOT NULL,
    description   TEXT,
    department_id BIGINT UNSIGNED DEFAULT NULL,
    target_value  DECIMAL(18,4) NOT NULL,
    current_value DECIMAL(18,4) NOT NULL DEFAULT 0,
    unit          VARCHAR(50)  NOT NULL,
    metric_type   ENUM('CARBON_REDUCTION','ENERGY_SAVING',
                       'WASTE_REDUCTION','WATER_SAVING','OTHER') NOT NULL,
    start_date    DATE NOT NULL,
    end_date      DATE NOT NULL,
    status        ENUM('ACTIVE','ACHIEVED','MISSED','CANCELLED') NOT NULL DEFAULT 'ACTIVE',
    deleted       TINYINT(1)  NOT NULL DEFAULT 0,
    created_at    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by    VARCHAR(100),
    updated_by    VARCHAR(100),
    CONSTRAINT fk_goal_dept FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_goal_dept   ON environmental_goals(department_id);
CREATE INDEX idx_goal_status ON environmental_goals(status);

-- ============================================================
-- TABLE 9: carbon_transactions
-- ============================================================
CREATE TABLE carbon_transactions (
    id                 BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    reference_no       VARCHAR(100) NOT NULL,
    source_type        ENUM('PURCHASE','MANUFACTURING','EXPENSE','FLEET','MANUAL') NOT NULL,
    source_ref_id      VARCHAR(100),
    department_id      BIGINT UNSIGNED DEFAULT NULL,
    emission_factor_id BIGINT UNSIGNED DEFAULT NULL,
    product_id         BIGINT UNSIGNED DEFAULT NULL,
    quantity           DECIMAL(18,4) NOT NULL,
    unit               VARCHAR(50)   NOT NULL,
    emission_value     DECIMAL(18,6) NOT NULL,
    co2_unit           VARCHAR(50)   NOT NULL DEFAULT 'kgCO2e',
    transaction_date   DATE          NOT NULL,
    notes              TEXT,
    auto_calculated    TINYINT(1)    NOT NULL DEFAULT 0,
    deleted            TINYINT(1)    NOT NULL DEFAULT 0,
    created_at         DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by         VARCHAR(100),
    updated_by         VARCHAR(100),
    CONSTRAINT uq_ct_ref_no UNIQUE (reference_no),
    CONSTRAINT fk_ct_dept   FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE SET NULL,
    CONSTRAINT fk_ct_ef     FOREIGN KEY (emission_factor_id)
        REFERENCES emission_factors(id) ON DELETE SET NULL,
    CONSTRAINT fk_ct_prod   FOREIGN KEY (product_id)
        REFERENCES products(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_ct_dept   ON carbon_transactions(department_id);
CREATE INDEX idx_ct_date   ON carbon_transactions(transaction_date);
CREATE INDEX idx_ct_source ON carbon_transactions(source_type);

-- ============================================================
-- TABLE 10: csr_activities
-- ============================================================
CREATE TABLE csr_activities (
    id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(255) NOT NULL,
    category_id       BIGINT UNSIGNED DEFAULT NULL,
    description       TEXT,
    organizer_id      BIGINT UNSIGNED DEFAULT NULL,
    department_id     BIGINT UNSIGNED DEFAULT NULL,
    activity_date     DATE        NOT NULL,
    deadline          DATE,
    points_reward     INT UNSIGNED NOT NULL DEFAULT 0,
    max_participants  INT UNSIGNED,
    evidence_required TINYINT(1)  NOT NULL DEFAULT 0,
    status            ENUM('DRAFT','ACTIVE','COMPLETED','CANCELLED') NOT NULL DEFAULT 'DRAFT',
    deleted           TINYINT(1)  NOT NULL DEFAULT 0,
    created_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by        VARCHAR(100),
    updated_by        VARCHAR(100),
    CONSTRAINT fk_csr_cat  FOREIGN KEY (category_id)
        REFERENCES categories(id)   ON DELETE SET NULL,
    CONSTRAINT fk_csr_org  FOREIGN KEY (organizer_id)
        REFERENCES users(id)        ON DELETE SET NULL,
    CONSTRAINT fk_csr_dept FOREIGN KEY (department_id)
        REFERENCES departments(id)  ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_csr_status ON csr_activities(status);
CREATE INDEX idx_csr_dept   ON csr_activities(department_id);
CREATE INDEX idx_csr_date   ON csr_activities(activity_date);

-- ============================================================
-- TABLE 11: employee_participations (CSR)
-- ============================================================
CREATE TABLE employee_participations (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    employee_id     BIGINT UNSIGNED NOT NULL,
    activity_id     BIGINT UNSIGNED NOT NULL,
    proof_url       VARCHAR(500),
    proof_file_name VARCHAR(255),
    approval_status ENUM('PENDING','APPROVED','REJECTED') NOT NULL DEFAULT 'PENDING',
    approved_by     BIGINT UNSIGNED DEFAULT NULL,
    approved_at     DATETIME,
    points_earned   INT UNSIGNED NOT NULL DEFAULT 0,
    completion_date DATE,
    remarks         TEXT,
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100),
    CONSTRAINT uq_emp_part UNIQUE (employee_id, activity_id),
    CONSTRAINT fk_ep_emp   FOREIGN KEY (employee_id)
        REFERENCES users(id)          ON DELETE CASCADE,
    CONSTRAINT fk_ep_act   FOREIGN KEY (activity_id)
        REFERENCES csr_activities(id) ON DELETE CASCADE,
    CONSTRAINT fk_ep_appr  FOREIGN KEY (approved_by)
        REFERENCES users(id)          ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_ep_status ON employee_participations(approval_status);
CREATE INDEX idx_ep_emp    ON employee_participations(employee_id);

-- ============================================================
-- TABLE 12: diversity_metrics
-- ============================================================
CREATE TABLE diversity_metrics (
    id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    department_id     BIGINT UNSIGNED DEFAULT NULL,
    period_year       SMALLINT    NOT NULL,
    period_quarter    TINYINT,
    total_employees   INT UNSIGNED NOT NULL DEFAULT 0,
    male_count        INT UNSIGNED NOT NULL DEFAULT 0,
    female_count      INT UNSIGNED NOT NULL DEFAULT 0,
    other_count       INT UNSIGNED NOT NULL DEFAULT 0,
    minority_count    INT UNSIGNED NOT NULL DEFAULT 0,
    disability_count  INT UNSIGNED NOT NULL DEFAULT 0,
    avg_tenure_months DECIMAL(6,2),
    notes             TEXT,
    deleted           TINYINT(1)  NOT NULL DEFAULT 0,
    created_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by        VARCHAR(100),
    updated_by        VARCHAR(100),
    CONSTRAINT fk_dm_dept FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_dm_dept_year ON diversity_metrics(department_id, period_year);

-- ============================================================
-- TABLE 13: esg_policies
-- ============================================================
CREATE TABLE esg_policies (
    id             BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    title          VARCHAR(255) NOT NULL,
    policy_code    VARCHAR(100) NOT NULL,
    category       ENUM('ENVIRONMENTAL','SOCIAL','GOVERNANCE','GENERAL') NOT NULL,
    description    TEXT,
    document_url   VARCHAR(500),
    owner_id       BIGINT UNSIGNED DEFAULT NULL,
    effective_date DATE         NOT NULL,
    review_date    DATE,
    expiry_date    DATE,
    version        VARCHAR(20)  NOT NULL DEFAULT '1.0',
    status         ENUM('DRAFT','ACTIVE','UNDER_REVIEW','EXPIRED','ARCHIVED') NOT NULL DEFAULT 'DRAFT',
    mandatory      TINYINT(1)   NOT NULL DEFAULT 1,
    deleted        TINYINT(1)   NOT NULL DEFAULT 0,
    created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by     VARCHAR(100),
    updated_by     VARCHAR(100),
    CONSTRAINT uq_policy_code  UNIQUE (policy_code),
    CONSTRAINT fk_policy_owner FOREIGN KEY (owner_id)
        REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_policy_status   ON esg_policies(status);
CREATE INDEX idx_policy_category ON esg_policies(category);

-- ============================================================
-- TABLE 14: policy_acknowledgements
-- ============================================================
CREATE TABLE policy_acknowledgements (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    policy_id       BIGINT UNSIGNED NOT NULL,
    employee_id     BIGINT UNSIGNED NOT NULL,
    acknowledged_at DATETIME,
    status          ENUM('PENDING','ACKNOWLEDGED','OVERDUE') NOT NULL DEFAULT 'PENDING',
    ip_address      VARCHAR(45),
    remarks         TEXT,
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100),
    CONSTRAINT uq_pol_ack   UNIQUE (policy_id, employee_id),
    CONSTRAINT fk_pa_policy FOREIGN KEY (policy_id)
        REFERENCES esg_policies(id) ON DELETE CASCADE,
    CONSTRAINT fk_pa_emp    FOREIGN KEY (employee_id)
        REFERENCES users(id)        ON DELETE CASCADE
) ENGINE=InnoDB;
CREATE INDEX idx_pa_status ON policy_acknowledgements(status);

-- ============================================================
-- TABLE 15: audits
-- ============================================================
CREATE TABLE audits (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    audit_code      VARCHAR(100) NOT NULL,
    category        ENUM('ENVIRONMENTAL','SOCIAL','GOVERNANCE',
                         'FINANCIAL','IT','OTHER') NOT NULL,
    department_id   BIGINT UNSIGNED DEFAULT NULL,
    lead_auditor_id BIGINT UNSIGNED DEFAULT NULL,
    audit_date      DATE        NOT NULL,
    start_date      DATE,
    end_date        DATE,
    findings        TEXT,
    recommendations TEXT,
    score           DECIMAL(5,2),
    status          ENUM('PLANNED','IN_PROGRESS','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PLANNED',
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100),
    CONSTRAINT uq_audit_code  UNIQUE (audit_code),
    CONSTRAINT fk_audit_dept  FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE SET NULL,
    CONSTRAINT fk_audit_lead  FOREIGN KEY (lead_auditor_id)
        REFERENCES users(id)       ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_audit_status ON audits(status);
CREATE INDEX idx_audit_dept   ON audits(department_id);
CREATE INDEX idx_audit_date   ON audits(audit_date);

-- ============================================================
-- TABLE 16: compliance_issues
-- ============================================================
CREATE TABLE compliance_issues (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    audit_id        BIGINT UNSIGNED DEFAULT NULL,
    title           VARCHAR(255) NOT NULL,
    description     TEXT         NOT NULL,
    severity        ENUM('LOW','MEDIUM','HIGH','CRITICAL') NOT NULL DEFAULT 'MEDIUM',
    category        ENUM('ENVIRONMENTAL','SOCIAL','GOVERNANCE',
                         'FINANCIAL','IT','OTHER') NOT NULL,
    owner_id        BIGINT UNSIGNED NOT NULL,
    department_id   BIGINT UNSIGNED DEFAULT NULL,
    due_date        DATE        NOT NULL,
    resolved_at     DATETIME,
    resolution_note TEXT,
    overdue_flagged TINYINT(1)  NOT NULL DEFAULT 0,
    status          ENUM('OPEN','IN_PROGRESS','RESOLVED','CLOSED','OVERDUE') NOT NULL DEFAULT 'OPEN',
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100),
    CONSTRAINT fk_ci_audit  FOREIGN KEY (audit_id)
        REFERENCES audits(id)       ON DELETE SET NULL,
    CONSTRAINT fk_ci_owner  FOREIGN KEY (owner_id)
        REFERENCES users(id),
    CONSTRAINT fk_ci_dept   FOREIGN KEY (department_id)
        REFERENCES departments(id)  ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_ci_status  ON compliance_issues(status);
CREATE INDEX idx_ci_owner   ON compliance_issues(owner_id);
CREATE INDEX idx_ci_due     ON compliance_issues(due_date);
CREATE INDEX idx_ci_overdue ON compliance_issues(overdue_flagged);

-- ============================================================
-- TABLE 17: badges
-- ============================================================
CREATE TABLE badges (
    id          BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    description TEXT,
    icon_url    VARCHAR(500),
    unlock_rule ENUM('XP_THRESHOLD','CHALLENGE_COUNT','CSR_COUNT','MANUAL') NOT NULL,
    rule_value  INT UNSIGNED NOT NULL DEFAULT 0,
    category    VARCHAR(100),
    status      ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    deleted     TINYINT(1)  NOT NULL DEFAULT 0,
    created_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by  VARCHAR(100),
    updated_by  VARCHAR(100)
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 18: employee_badges
-- ============================================================
CREATE TABLE employee_badges (
    id           BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    employee_id  BIGINT UNSIGNED NOT NULL,
    badge_id     BIGINT UNSIGNED NOT NULL,
    awarded_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    awarded_by   VARCHAR(100),
    auto_awarded TINYINT(1)  NOT NULL DEFAULT 0,
    CONSTRAINT uq_emp_badge UNIQUE (employee_id, badge_id),
    CONSTRAINT fk_eb_emp    FOREIGN KEY (employee_id)
        REFERENCES users(id)   ON DELETE CASCADE,
    CONSTRAINT fk_eb_badge  FOREIGN KEY (badge_id)
        REFERENCES badges(id)  ON DELETE CASCADE
) ENGINE=InnoDB;
CREATE INDEX idx_eb_emp ON employee_badges(employee_id);

-- ============================================================
-- TABLE 19: rewards
-- ============================================================
CREATE TABLE rewards (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(200) NOT NULL,
    description     TEXT,
    points_required INT UNSIGNED NOT NULL,
    stock           INT UNSIGNED NOT NULL DEFAULT 0,
    image_url       VARCHAR(500),
    category        VARCHAR(100),
    expiry_date     DATE,
    status          ENUM('ACTIVE','INACTIVE','OUT_OF_STOCK') NOT NULL DEFAULT 'ACTIVE',
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100)
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 20: reward_redemptions
-- ============================================================
CREATE TABLE reward_redemptions (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    employee_id     BIGINT UNSIGNED NOT NULL,
    reward_id       BIGINT UNSIGNED NOT NULL,
    points_deducted INT UNSIGNED    NOT NULL,
    redeemed_at     DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status          ENUM('PENDING','FULFILLED','CANCELLED') NOT NULL DEFAULT 'PENDING',
    fulfilled_by    BIGINT UNSIGNED DEFAULT NULL,
    fulfilled_at    DATETIME,
    remarks         TEXT,
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_rr_emp    FOREIGN KEY (employee_id)
        REFERENCES users(id)    ON DELETE CASCADE,
    CONSTRAINT fk_rr_reward FOREIGN KEY (reward_id)
        REFERENCES rewards(id),
    CONSTRAINT fk_rr_fb     FOREIGN KEY (fulfilled_by)
        REFERENCES users(id)    ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_rr_emp    ON reward_redemptions(employee_id);
CREATE INDEX idx_rr_status ON reward_redemptions(status);

-- ============================================================
-- TABLE 21: challenges
-- ============================================================
CREATE TABLE challenges (
    id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(255) NOT NULL,
    category_id       BIGINT UNSIGNED DEFAULT NULL,
    description       TEXT,
    xp_reward         INT UNSIGNED NOT NULL DEFAULT 0,
    difficulty        ENUM('EASY','MEDIUM','HARD','EXPERT') NOT NULL DEFAULT 'MEDIUM',
    evidence_required TINYINT(1)  NOT NULL DEFAULT 0,
    deadline          DATE,
    department_id     BIGINT UNSIGNED DEFAULT NULL,
    created_by_user   BIGINT UNSIGNED DEFAULT NULL,
    status            ENUM('DRAFT','ACTIVE','UNDER_REVIEW',
                           'COMPLETED','ARCHIVED') NOT NULL DEFAULT 'DRAFT',
    deleted           TINYINT(1)  NOT NULL DEFAULT 0,
    created_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by        VARCHAR(100),
    updated_by        VARCHAR(100),
    CONSTRAINT fk_ch_cat  FOREIGN KEY (category_id)
        REFERENCES categories(id)   ON DELETE SET NULL,
    CONSTRAINT fk_ch_dept FOREIGN KEY (department_id)
        REFERENCES departments(id)  ON DELETE SET NULL,
    CONSTRAINT fk_ch_cbu  FOREIGN KEY (created_by_user)
        REFERENCES users(id)        ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_ch_status   ON challenges(status);
CREATE INDEX idx_ch_dept     ON challenges(department_id);
CREATE INDEX idx_ch_deadline ON challenges(deadline);

-- ============================================================
-- TABLE 22: challenge_participations
-- ============================================================
CREATE TABLE challenge_participations (
    id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    challenge_id    BIGINT UNSIGNED NOT NULL,
    employee_id     BIGINT UNSIGNED NOT NULL,
    progress        TINYINT UNSIGNED NOT NULL DEFAULT 0,
    proof_url       VARCHAR(500),
    proof_file_name VARCHAR(255),
    approval_status ENUM('PENDING','APPROVED','REJECTED') NOT NULL DEFAULT 'PENDING',
    approved_by     BIGINT UNSIGNED DEFAULT NULL,
    approved_at     DATETIME,
    xp_awarded      INT UNSIGNED NOT NULL DEFAULT 0,
    submitted_at    DATETIME,
    remarks         TEXT,
    deleted         TINYINT(1)  NOT NULL DEFAULT 0,
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by      VARCHAR(100),
    updated_by      VARCHAR(100),
    CONSTRAINT uq_cp      UNIQUE (challenge_id, employee_id),
    CONSTRAINT fk_cp_ch   FOREIGN KEY (challenge_id)
        REFERENCES challenges(id) ON DELETE CASCADE,
    CONSTRAINT fk_cp_emp  FOREIGN KEY (employee_id)
        REFERENCES users(id)      ON DELETE CASCADE,
    CONSTRAINT fk_cp_appr FOREIGN KEY (approved_by)
        REFERENCES users(id)      ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_cp_status ON challenge_participations(approval_status);
CREATE INDEX idx_cp_emp    ON challenge_participations(employee_id);

-- ============================================================
-- TABLE 23: department_scores
-- ============================================================
CREATE TABLE department_scores (
    id                  BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    department_id       BIGINT UNSIGNED NOT NULL,
    period_year         SMALLINT NOT NULL,
    period_month        TINYINT,
    environmental_score DECIMAL(5,2) NOT NULL DEFAULT 0,
    social_score        DECIMAL(5,2) NOT NULL DEFAULT 0,
    governance_score    DECIMAL(5,2) NOT NULL DEFAULT 0,
    total_score         DECIMAL(5,2) NOT NULL DEFAULT 0,
    calculated_at       DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted             TINYINT(1)  NOT NULL DEFAULT 0,
    created_at          DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by          VARCHAR(100),
    updated_by          VARCHAR(100),
    CONSTRAINT fk_ds_dept FOREIGN KEY (department_id)
        REFERENCES departments(id) ON DELETE CASCADE
) ENGINE=InnoDB;
CREATE INDEX idx_ds_dept_year  ON department_scores(department_id, period_year);
CREATE INDEX idx_ds_year_month ON department_scores(period_year, period_month);

-- ============================================================
-- TABLE 24: notifications
-- ============================================================
CREATE TABLE notifications (
    id             BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    recipient_id   BIGINT UNSIGNED NOT NULL,
    title          VARCHAR(255) NOT NULL,
    message        TEXT         NOT NULL,
    type           ENUM('BADGE_UNLOCK','CSR_APPROVAL','CHALLENGE_APPROVAL',
                        'POLICY_REMINDER','COMPLIANCE_ISSUE',
                        'REWARD_REDEMPTION','GENERAL') NOT NULL,
    reference_type VARCHAR(100),
    reference_id   BIGINT UNSIGNED,
    is_read        TINYINT(1)  NOT NULL DEFAULT 0,
    read_at        DATETIME,
    channel        ENUM('IN_APP','EMAIL','BOTH') NOT NULL DEFAULT 'IN_APP',
    email_sent     TINYINT(1)  NOT NULL DEFAULT 0,
    email_sent_at  DATETIME,
    deleted        TINYINT(1)  NOT NULL DEFAULT 0,
    created_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by     VARCHAR(100),
    updated_by     VARCHAR(100),
    CONSTRAINT fk_notif_user FOREIGN KEY (recipient_id)
        REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;
CREATE INDEX idx_notif_recipient ON notifications(recipient_id);
CREATE INDEX idx_notif_read      ON notifications(is_read);
CREATE INDEX idx_notif_type      ON notifications(type);

-- ============================================================
-- TABLE 25: notification_settings
-- ============================================================
CREATE TABLE notification_settings (
    id                 BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    user_id            BIGINT UNSIGNED NOT NULL,
    badge_unlock       TINYINT(1) NOT NULL DEFAULT 1,
    csr_approval       TINYINT(1) NOT NULL DEFAULT 1,
    challenge_approval TINYINT(1) NOT NULL DEFAULT 1,
    policy_reminder    TINYINT(1) NOT NULL DEFAULT 1,
    compliance_issue   TINYINT(1) NOT NULL DEFAULT 1,
    reward_redemption  TINYINT(1) NOT NULL DEFAULT 1,
    email_enabled      TINYINT(1) NOT NULL DEFAULT 1,
    in_app_enabled     TINYINT(1) NOT NULL DEFAULT 1,
    updated_at         DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT uq_ns_user UNIQUE (user_id),
    CONSTRAINT fk_ns_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 26: esg_configurations
-- ============================================================
CREATE TABLE esg_configurations (
    id           BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    config_key   VARCHAR(100) NOT NULL,
    config_value VARCHAR(500) NOT NULL,
    description  TEXT,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by   VARCHAR(100),
    CONSTRAINT uq_cfg_key UNIQUE (config_key)
) ENGINE=InnoDB;

-- ============================================================
-- TABLE 27: audit_logs  (system action trail)
-- ============================================================
CREATE TABLE audit_logs (
    id          BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    actor_id    BIGINT UNSIGNED DEFAULT NULL,
    action      VARCHAR(100) NOT NULL,
    entity_type VARCHAR(100) NOT NULL,
    entity_id   BIGINT UNSIGNED,
    old_value   JSON,
    new_value   JSON,
    ip_address  VARCHAR(45),
    user_agent  VARCHAR(500),
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_al_actor FOREIGN KEY (actor_id)
        REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;
CREATE INDEX idx_al_actor   ON audit_logs(actor_id);
CREATE INDEX idx_al_entity  ON audit_logs(entity_type, entity_id);
CREATE INDEX idx_al_created ON audit_logs(created_at);

-- ============================================================
-- END OF SCHEMA
-- ============================================================
