INSERT INTO user_event (event_type, event_time) VALUES
('LOGIN', NOW() - INTERVAL '10 minutes'),
('LOGOUT', NOW() - INTERVAL '9 minutes'),
('PURCHASE', NOW() - INTERVAL '8 minutes'),
('VIEW_PRODUCT', NOW() - INTERVAL '7 minutes'),
('ADD_TO_CART', NOW() - INTERVAL '6 minutes'),
('LOGIN', NOW() - INTERVAL '5 minutes'),
('PURCHASE', NOW() - INTERVAL '4 minutes'),
('LOGOUT', NOW() - INTERVAL '3 minutes'),
('VIEW_PRODUCT', NOW() - INTERVAL '2 minutes'),
('LOGIN', NOW() - INTERVAL '1 minute')
ON CONFLICT DO NOTHING;