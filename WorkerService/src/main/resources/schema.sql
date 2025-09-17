CREATE TABLE workers (
    worker_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    worker_name VARCHAR(255) NOT NULL,
    birth_date DATE NOT NULL,
    worker_email VARCHAR(255),
    worker_phone VARCHAR(20) NOT NULL,
    worker_password_hash VARCHAR(60) NOT NULL,
    nfc_card_id VARCHAR(100) UNIQUE,
    nfc_card_status ENUM('PENDING', 'GENERATED', 'ACTIVE', 'BLOCKED') DEFAULT 'PENDING',
    aadhaar_number VARCHAR(12) NOT NULL UNIQUE,
    pan_number VARCHAR(10),
    is_verified BOOLEAN DEFAULT FALSE,
    preferred_language VARCHAR(50) DEFAULT 'English',
    location VARCHAR(255) NOT NULL,
    preferred_travel_distance INT,
    work_category VARCHAR(100) NOT NULL,
    gig_level DOUBLE DEFAULT 1.0,
    min_wage_range DOUBLE NOT NULL,
    max_wage_range DOUBLE NOT NULL,
    job_acceptance_rate DOUBLE DEFAULT 0.0,
    job_completion_rate DOUBLE DEFAULT 0.0,
    registration_source ENUM('SELF', 'KIOSK') NOT NULL,
    kiosk_centre_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    CONSTRAINT chk_wage_range CHECK (min_wage_range < max_wage_range)
);
CREATE TABLE worker_skills (
    worker_id BIGINT NOT NULL,
    skill VARCHAR(255) NOT NULL,
    FOREIGN KEY (worker_id) REFERENCES workers(worker_id) ON DELETE CASCADE,
    PRIMARY KEY (worker_id, skill)
);
CREATE TABLE worker_applied_jobs_history (
    applied_history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    worker_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    application_status ENUM('PENDING', 'SHORTLISTED', 'APPROVED', 'REJECTED', 'CANCELLED') NOT NULL,
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    rejection_reason TEXT,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    FOREIGN KEY (worker_id) REFERENCES workers(worker_id)
);
CREATE TABLE worker_assigned_jobs_history (
    assigned_history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    worker_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    start_date TIMESTAMP,
    end_date TIMESTAMP,
    completion_status ENUM('ASSIGNED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED') NOT NULL,
    employer_rating DOUBLE,
    feedback TEXT,
    wage_paid DOUBLE,
    attendance_status ENUM('PRESENT', 'ABSENT', 'LATE') DEFAULT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    FOREIGN KEY (worker_id) REFERENCES workers(worker_id),
    CONSTRAINT chk_assigned_dates CHECK (start_date <= end_date)
);
CREATE TABLE worker_documents (
    document_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    worker_id BIGINT NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_number VARCHAR(100),
    verification_status ENUM('PENDING', 'VERIFIED', 'REJECTED') DEFAULT 'PENDING',
    verified_by BIGINT,
    verified_at TIMESTAMP,
    rejection_reason TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (worker_id) REFERENCES workers(worker_id) ON DELETE CASCADE
);

-- Worker location history
CREATE TABLE worker_location_history (
    location_history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    worker_id BIGINT NOT NULL,
    location VARCHAR(255) NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (worker_id) REFERENCES workers(worker_id) ON DELETE CASCADE
);



-- Jobs table
CREATE TABLE jobs (
    job_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employer_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    work_category VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    min_budget DOUBLE NOT NULL,
    max_budget DOUBLE NOT NULL,
    required_no_of_workers INT NOT NULL,
    min_gig_level DOUBLE DEFAULT 1.0,
    status ENUM('OPEN', 'ASSIGNED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED') DEFAULT 'OPEN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    estimated_duration INT,
    start_date DATE,
    end_date DATE,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    CONSTRAINT chk_budget_range CHECK (min_budget < max_budget),
    CONSTRAINT chk_job_dates CHECK (start_date <= end_date)
);

-- Job required skills
CREATE TABLE job_required_skills (
    job_id BIGINT NOT NULL,
    skill VARCHAR(255) NOT NULL,
    FOREIGN KEY (job_id) REFERENCES jobs(job_id) ON DELETE CASCADE,
    PRIMARY KEY (job_id, skill)
);

-- Job applications
CREATE TABLE job_applications (
    application_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    worker_id BIGINT NOT NULL,
    status ENUM('PENDING', 'SHORTLISTED', 'APPROVED', 'REJECTED', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (job_id) REFERENCES jobs(job_id),
    UNIQUE KEY unique_job_worker (job_id, worker_id)
);

-- Job assignments
CREATE TABLE job_assignments (
    assignment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    worker_id BIGINT NOT NULL,
    application_id BIGINT NOT NULL,
    status ENUM('ASSIGNED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED') DEFAULT 'ASSIGNED',
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    FOREIGN KEY (job_id) REFERENCES jobs(job_id),
    FOREIGN KEY (application_id) REFERENCES job_applications(application_id),
    UNIQUE KEY unique_job_worker_assignment (job_id, worker_id)
);
-- Employers table
CREATE TABLE employers (
    employer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    password_hash VARCHAR(60) NOT NULL,
    type ENUM('INDIVIDUAL', 'BUSINESS') NOT NULL,
    aadhaar_number VARCHAR(12),
    pan_number VARCHAR(10),
    gstin VARCHAR(15),
    cin VARCHAR(21),
    business_name VARCHAR(255),
    location VARCHAR(255) NOT NULL,
    is_verified BOOLEAN DEFAULT FALSE,
    rating DOUBLE DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    registration_source ENUM('SELF', 'KIOSK') NOT NULL,
    created_by VARCHAR(50),
    updated_by VARCHAR(50)
);

-- Employer documents
CREATE TABLE employer_documents (
    document_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employer_id BIGINT NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_number VARCHAR(100),
    verification_status ENUM('PENDING', 'VERIFIED', 'REJECTED') DEFAULT 'PENDING',
    verified_by BIGINT,
    verified_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employer_id) REFERENCES employers(employer_id) ON DELETE CASCADE
);


CREATE TABLE kiosk_admins (
    admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    password_hash VARCHAR(60) NOT NULL,
    centre_name VARCHAR(255) NOT NULL,
    centre_region VARCHAR(255) NOT NULL,
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);