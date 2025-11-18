-- Insert default users (password: admin123, manager123, staff123, customer123)
INSERT INTO users (username, email, password, role, first_name, last_name, status) VALUES
('admin', 'admin@ticketgo.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pJ5m', 'ADMIN', 'Admin', 'User', 'ACTIVE'),
('manager', 'manager@ticketgo.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pJ5m', 'EVENT_MANAGER', 'Manager', 'User', 'ACTIVE'),
('staff', 'staff@ticketgo.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pJ5m', 'STAFF', 'Staff', 'User', 'ACTIVE'),
('customer', 'customer@ticketgo.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pJ5m', 'CUSTOMER', 'Customer', 'User', 'ACTIVE');

-- Insert sample venues
INSERT INTO venues (name, address, city, state, country, zip_code, capacity, facilities) VALUES
('Grand Convention Center', '123 Main Street', 'New York', 'NY', 'USA', '10001', 5000, 'Parking, WiFi, Food Court, Restrooms'),
('City Stadium', '456 Sports Avenue', 'Los Angeles', 'CA', 'USA', '90001', 10000, 'Parking, Concessions, Restrooms'),
('Community Hall', '789 Community Road', 'Chicago', 'IL', 'USA', '60601', 500, 'Parking, Kitchen, Restrooms');

-- Insert sample events
INSERT INTO events (name, description, category, start_date, end_date, venue_id, status, created_by) VALUES
('Summer Music Festival 2024', 'Annual summer music festival featuring top artists', 'Music', '2024-07-15 18:00:00', '2024-07-15 23:00:00', 1, 'UPCOMING', 2),
('Tech Conference 2024', 'Technology conference with industry leaders', 'Technology', '2024-08-20 09:00:00', '2024-08-22 17:00:00', 1, 'UPCOMING', 2),
('Sports Championship', 'Championship game', 'Sports', '2024-09-10 19:00:00', '2024-09-10 22:00:00', 2, 'UPCOMING', 2);

-- Insert sample ticket types
INSERT INTO ticket_types (event_id, name, description, price, quantity, available_quantity, status) VALUES
(1, 'VIP', 'VIP access with front row seats', 299.99, 100, 100, 'ACTIVE'),
(1, 'Standard', 'Standard admission ticket', 99.99, 1000, 1000, 'ACTIVE'),
(1, 'Student', 'Student discount ticket', 49.99, 200, 200, 'ACTIVE'),
(2, 'Early Bird', 'Early bird pricing', 199.99, 500, 500, 'ACTIVE'),
(2, 'Regular', 'Regular admission', 249.99, 1000, 1000, 'ACTIVE'),
(3, 'Premium', 'Premium seating', 149.99, 500, 500, 'ACTIVE'),
(3, 'General', 'General admission', 79.99, 5000, 5000, 'ACTIVE');

