-- Seeding data for Driver, Passenger, and Review entities
-- This script runs on every application startup (spring.sql.init.mode=always)
-- 
-- Using INSERT IGNORE to skip duplicates based on unique constraints:
-- - Driver: unique constraint on (driver_name, driver_mobile_num)
-- - This prevents errors when the application restarts

-- Insert Drivers (INSERT IGNORE skips if duplicate on unique constraint)
INSERT IGNORE INTO driver (driver_name, driver_mobile_num, driver_review_content, driver_review_rating, created_at, updated_at)
VALUES 
    ('John Smith', '9876543210', 'Excellent driver, very professional and safe', 5, NOW(), NOW()),
    ('Sarah Johnson', '9876543211', 'Great communication and punctual', 4, NOW(), NOW()),
    ('Michael Brown', '9876543212', 'Comfortable ride, friendly driver', 5, NOW(), NOW()),
    ('Emily Davis', '9876543213', 'Safe driver, clean vehicle', 5, NOW(), NOW()),
    ('David Wilson', '9876543214', 'Good driver, knows the routes well', 4, NOW(), NOW()),
    ('Lisa Anderson', '9876543215', 'Professional and courteous', 5, NOW(), NOW()),
    ('Robert Taylor', '9876543216', 'Punctual and reliable', 4, NOW(), NOW()),
    ('Jennifer Martinez', '9876543217', 'Excellent service, highly recommended', 5, NOW(), NOW());

-- Insert Passengers (INSERT IGNORE to prevent duplicates)
INSERT IGNORE INTO passenger (passenger_name, passenger_review_content, passenger_review_rating, created_at, updated_at)
VALUES 
    ('Alice Cooper', 'Great passenger, very polite and respectful', 5, NOW(), NOW()),
    ('Bob Miller', 'Punctual and friendly passenger', 4, NOW(), NOW()),
    ('Carol White', 'Excellent passenger, clean and organized', 5, NOW(), NOW()),
    ('Daniel Lee', 'Good passenger, easy to communicate with', 4, NOW(), NOW()),
    ('Emma Thompson', 'Very respectful and courteous', 5, NOW(), NOW()),
    ('Frank Harris', 'Punctual and professional', 4, NOW(), NOW()),
    ('Grace Kim', 'Great passenger, highly recommended', 5, NOW(), NOW()),
    ('Henry Clark', 'Friendly and easy-going passenger', 4, NOW(), NOW()),
    ('Isabella Garcia', 'Excellent passenger, very polite', 5, NOW(), NOW()),
    ('Jack Robinson', 'Good passenger, respectful driver', 4, NOW(), NOW());

-- Insert Reviews
-- Reviews from Drivers about Passengers (reviewerId = driverId)
-- Using INSERT IGNORE to prevent duplicate errors
INSERT IGNORE INTO review (review_content, review_rating, reviewer_id, created_at, updated_at)
VALUES 
    ('Passenger was very polite and punctual. Great experience!', 5, 1, NOW(), NOW()),
    ('Excellent passenger, very respectful and clean', 5, 2, NOW(), NOW()),
    ('Good passenger, easy to communicate with', 4, 3, NOW(), NOW()),
    ('Very professional passenger, highly recommended', 5, 4, NOW(), NOW()),
    ('Punctual and friendly, great ride experience', 4, 5, NOW(), NOW()),
    ('Excellent passenger, very courteous', 5, 6, NOW(), NOW()),
    ('Good passenger, respectful and organized', 4, 7, NOW(), NOW()),
    ('Great passenger, easy-going and friendly', 5, 8, NOW(), NOW());

-- Reviews from Passengers about Drivers (reviewerId = passengerId)
INSERT IGNORE INTO review (review_content, review_rating, reviewer_id, created_at, updated_at)
VALUES 
    ('Amazing driver! Very safe and professional. Would definitely ride again.', 5, 1, NOW(), NOW()),
    ('Great driver, very punctual and friendly. Clean car too!', 5, 2, NOW(), NOW()),
    ('Good driver, knows the city well. Comfortable ride.', 4, 3, NOW(), NOW()),
    ('Excellent driver, very professional and courteous', 5, 4, NOW(), NOW()),
    ('Safe driver, good communication. Recommended!', 4, 5, NOW(), NOW()),
    ('Outstanding driver! Very clean vehicle and smooth ride.', 5, 6, NOW(), NOW()),
    ('Good driver, punctual and reliable', 4, 7, NOW(), NOW()),
    ('Excellent service! Very friendly and professional driver.', 5, 8, NOW(), NOW()),
    ('Great driver, very knowledgeable about routes', 4, 9, NOW(), NOW()),
    ('Amazing experience! Professional and safe driver.', 5, 10, NOW(), NOW());

