-- ===================================================================
-- NexusSwarm Initial Seed Data
-- ===================================================================

-- Users
INSERT INTO users (name, email, role, status, initials, color) VALUES
('Alex Devon', 'alex.devon@nexusswarm.io', 'ADMIN', 'ACTIVE', 'AD', 'var(--amber)'),
('Priya Nair', 'priya.nair@nexusswarm.io', 'MANAGER', 'ACTIVE', 'MG', 'var(--cyan)'),
('Jordan Cole', 'jordan.cole@nexusswarm.io', 'STAFF', 'ACTIVE', 'ST', 'var(--violet)'),
('Sam Ruiz', 'sam.ruiz@nexusswarm.io', 'STAFF', 'ACTIVE', 'SR', 'var(--violet)'),
('Dana Wolfe', 'dana.wolfe@nexusswarm.io', 'MANAGER', 'INVITED', 'DW', 'var(--cyan)');

-- SKUs / Inventory
INSERT INTO skus (sku_code, name, category, zone, rack, quantity, reorder_threshold, status, unit_price) VALUES
('NX-1042', 'M8 Hex Bolt (100pk)', 'Fasteners', 'A2', 'R14', 1280, 400, 'OK', 450.00),
('NX-2210', 'USB-C Cable 1m', 'Electronics', 'B5', 'R03', 96, 150, 'LOW', 299.00),
('NX-3387', 'Corrugated Box (M)', 'Packaging', 'C1', 'R22', 4200, 800, 'OK', 35.00),
('NX-4456', 'Cotton Tee — Navy L', 'Apparel', 'D4', 'R09', 18, 60, 'CRIT', 699.00),
('NX-5521', 'Bubble Wrap Roll', 'Packaging', 'C2', 'R11', 340, 150, 'OK', 520.00),
('NX-6034', 'Wireless Mouse', 'Electronics', 'B4', 'R07', 52, 100, 'LOW', 750.00),
('NX-7188', 'Steel Shelf Bracket', 'Hardware', 'A5', 'R18', 610, 200, 'OK', 180.00),
('NX-8290', 'Packing Tape 48mm', 'Packaging', 'C1', 'R25', 29, 120, 'CRIT', 85.00),
('NX-9013', 'LED Strip 5m', 'Electronics', 'B2', 'R01', 210, 80, 'OK', 450.00),
('NX-9944', 'Denim Jacket — M', 'Apparel', 'D2', 'R05', 74, 70, 'LOW', 1850.00);

-- Orders
INSERT INTO orders (order_number, customer_name, total_items, total_value, stage, eta) VALUES
('ORD-8841', 'Meridian Retail', 6, '₹18,400', 2, 'Today, 4:30pm'),
('ORD-8842', 'Nova Traders', 2, '₹4,120', 4, 'Dispatched'),
('ORD-8843', 'BluePeak Corp', 11, '₹52,900', 1, 'Today, 6:00pm'),
('ORD-8844', 'Coastal Supplies', 3, '₹7,650', 3, 'Today, 5:15pm'),
('ORD-8845', 'Fenwick & Co', 8, '₹31,200', 0, 'Awaiting pick'),
('ORD-8846', 'Amber Logistics', 1, '₹1,890', 4, 'Dispatched');

-- Floor Tasks
INSERT INTO tasks (title, zone, priority, status, assigned_to) VALUES
('Cycle count — Zone A racks 10-18', 'A2', 'HIGH', 'TODO', 'Jordan Cole'),
('Pick ORD-8843 (11 items)', 'D4', 'HIGH', 'TODO', 'Jordan Cole'),
('Restock bubble wrap — C zone', 'C2', 'MED', 'DOING', 'Sam Ruiz'),
('Pack ORD-8844', 'C1', 'MED', 'DOING', 'Jordan Cole'),
('Label new SKU intake — Electronics', 'B4', 'LOW', 'DONE', 'Sam Ruiz'),
('Dispatch confirm — ORD-8846', 'C1', 'LOW', 'DONE', 'Priya Nair');

-- Activity Log Feed
INSERT INTO activity_logs (action_text, color) VALUES
('<b>Jordan Cole</b> updated stock for NX-2210 (−12 units)', 'var(--cyan)'),
('Order <b>ORD-8843</b> moved to Picking', 'var(--amber)'),
('<b>Reorder alert</b> triggered for NX-8290 (Packing Tape)', 'var(--red)'),
('<b>Priya Nair</b> assigned 3 tasks to Zone C', 'var(--cyan)'),
('Order <b>ORD-8846</b> dispatched', 'var(--green)'),
('<b>Alex Devon</b> added user Sam Ruiz (Staff)', 'var(--amber)');
