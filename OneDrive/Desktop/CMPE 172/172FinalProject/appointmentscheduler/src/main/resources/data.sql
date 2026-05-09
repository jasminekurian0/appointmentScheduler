INSERT INTO users (user_id, name, email, password, role) VALUES
(1, 'Jasmine Kurian', 'jasmine@dancefit.com', 'password123', 'INSTRUCTOR'),
(2, 'Maya Patel', 'maya@dancefit.com', 'password123', 'INSTRUCTOR'),
(3, 'Test Customer', 'customer@test.com', 'password123', 'CUSTOMER');

INSERT INTO instructors (instructor_id, specialty) VALUES
(1, 'Hip Hop Cardio'),
(2, 'Zumba and Barre');

INSERT INTO customers (customer_id) VALUES
(3);

INSERT INTO dance_classes (class_id, class_name, description, duration_minutes, difficulty_level) VALUES
(1, 'Zumba', 'High-energy, Latin-inspired dance workout that burns calories while having fun.', 45, 'All Levels'),
(2, 'Hip Hop Cardio', 'Dance moves that boost cardio while learning choreography.', 45, 'Intermediate'),
(3, 'Strength + Stretch', 'Blend of strenggit branchth training and flexibility with rhythmic movements.', 50, 'All Levels'),
(4, 'Barre', 'Graceful movements combined with ballet strength training.', 60, 'Beginner+');

INSERT INTO class_slots (slot_id, class_id, instructor_id, class_date, start_time, end_time, capacity) VALUES
(1, 2, 1, '2026-04-22', '19:00', '19:45', 2),
(2, 1, 2, '2026-04-23', '18:00', '18:45', 3),
(3, 3, 1, '2026-04-24', '17:00', '17:50', 2),
(4, 4, 2, '2026-04-25', '10:00', '11:00', 4);