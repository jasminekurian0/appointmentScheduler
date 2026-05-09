DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS class_slots;
DROP TABLE IF EXISTS dance_classes;
DROP TABLE IF EXISTS instructors;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    role TEXT NOT NULL
);

CREATE TABLE customers (
    customer_id INTEGER PRIMARY KEY,
    FOREIGN KEY (customer_id) REFERENCES users(user_id)
);

CREATE TABLE instructors (
    instructor_id INTEGER PRIMARY KEY,
    specialty TEXT,
    FOREIGN KEY (instructor_id) REFERENCES users(user_id)
);

CREATE TABLE dance_classes (
    class_id INTEGER PRIMARY KEY AUTOINCREMENT,
    class_name TEXT NOT NULL,
    description TEXT,
    duration_minutes INTEGER,
    difficulty_level TEXT
);

CREATE TABLE class_slots (
    slot_id INTEGER PRIMARY KEY AUTOINCREMENT,
    class_id INTEGER NOT NULL,
    instructor_id INTEGER NOT NULL,
    class_date TEXT NOT NULL,
    start_time TEXT NOT NULL,
    end_time TEXT NOT NULL,
    capacity INTEGER NOT NULL,
    status TEXT DEFAULT 'ACTIVE',

    FOREIGN KEY (class_id) REFERENCES dance_classes(class_id),
    FOREIGN KEY (instructor_id) REFERENCES instructors(instructor_id)
);

CREATE TABLE appointments (
    appointment_id INTEGER PRIMARY KEY AUTOINCREMENT,
    customer_id INTEGER NOT NULL,
    slot_id INTEGER NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status TEXT DEFAULT 'BOOKED',

    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (slot_id) REFERENCES class_slots(slot_id),

    UNIQUE(customer_id, slot_id)
);