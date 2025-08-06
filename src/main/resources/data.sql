INSERT INTO transactions (timestamp, type, actor, data) VALUES
(NOW(), 'LOGIN', 'user1', JSON_OBJECT('ip', '192.168.1.1', 'device', 'Chrome')),
(NOW(), 'LOGOUT', 'user2', JSON_OBJECT('ip', '192.168.1.2', 'device', 'Firefox')),
(NOW(), 'PASSWORD_CHANGE', 'admin1', JSON_OBJECT('method', 'manual', 'success', true)),
(NOW(), 'LOGIN', 'user3', JSON_OBJECT('ip', '10.0.0.1', 'device', 'Edge')),
(NOW(), 'FAILED_LOGIN', 'user4', JSON_OBJECT('attempts', 3, 'ip', '10.0.0.2')),
(NOW(), 'LOGIN', 'user5', JSON_OBJECT('ip', '172.16.0.5', 'device', 'Safari')),
(NOW(), 'ACCESS_GRANTED', 'admin2', JSON_OBJECT('resource', 'vault', 'level', 'high')),
(NOW(), 'SESSION_EXPIRED', 'user6', JSON_OBJECT('duration', '30m')),
(NOW(), 'LOGOUT', 'user7', JSON_OBJECT('ip', '192.168.2.3')),
(NOW(), 'LOGIN', 'user8', JSON_OBJECT('device', 'Mobile', 'os', 'Android'));
