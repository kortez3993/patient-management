CREATE TABLE doctors (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    middle_name VARCHAR(255)
);

CREATE TABLE patients (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    middle_name VARCHAR(255),
    birthday DATE NOT NULL,
    gender VARCHAR(10) NOT NULL,
    height INTEGER,
    weight DOUBLE PRECISION,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

ALTER TABLE patients ADD CONSTRAINT unique_patient
UNIQUE (first_name, last_name, middle_name, birthday);

CREATE TABLE patient_doctor (
    patient_id BIGINT REFERENCES patients(id),
    doctor_id BIGINT REFERENCES doctors(id),
    PRIMARY KEY (patient_id, doctor_id)
);

CREATE TABLE bmr_history (
    id BIGSERIAL PRIMARY KEY,
    patient_id BIGINT REFERENCES patients(id),
    formula VARCHAR(50) NOT NULL,
    bmr_value DOUBLE PRECISION NOT NULL,
    calculated_at TIMESTAMP
);