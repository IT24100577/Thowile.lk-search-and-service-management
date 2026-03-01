SET FOREIGN_KEY_CHECKS=0;
TRUNCATE TABLE receiving_records;
TRUNCATE TABLE purchase_order_items;
TRUNCATE TABLE purchase_orders;
TRUNCATE TABLE low_stock_alerts;
TRUNCATE TABLE supplier_items;
TRUNCATE TABLE items;
TRUNCATE TABLE suppliers;
SET FOREIGN_KEY_CHECKS=1;

-- Insert Items
INSERT INTO items (id, name, current_quantity, reorder_level) VALUES (1, 'Graphics Card RTX 4070', 5, 10);
INSERT INTO items (id, name, current_quantity, reorder_level) VALUES (2, 'Motherboard Z790', 12, 15);
INSERT INTO items (id, name, current_quantity, reorder_level) VALUES (3, 'SSD 2TB Gen4', 8, 20);

-- Insert Suppliers
INSERT INTO suppliers (id, name, rating, availability_status) VALUES (1, 'TechGlobal Direct', 4.8, 'AVAILABLE');
INSERT INTO suppliers (id, name, rating, availability_status) VALUES (2, 'ElectroWholesale', 3.5, 'AVAILABLE');
INSERT INTO suppliers (id, name, rating, availability_status) VALUES (3, 'PC Parts Inc.', 4.2, 'UNAVAILABLE');
INSERT INTO suppliers (id, name, rating, availability_status) VALUES (4, 'Premium Hardware', 4.9, 'AVAILABLE');

-- Map Suppliers to Items (SupplierItems)
-- Graphics Card RTX 4070 is supplied by TechGlobal Direct (4.8), ElectroWholesale (3.5), and Premium Hardware (4.9)
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (1, 1, 1);
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (2, 2, 1);
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (3, 4, 1);

-- Motherboard Z790 is supplied by PC Parts Inc. (UNAVAILABLE) and TechGlobal Direct
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (4, 3, 2);
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (5, 1, 2);

-- SSD 2TB is supplied by ElectroWholesale and Premium Hardware
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (6, 2, 3);
INSERT INTO supplier_items (id, supplier_id, item_id) VALUES (7, 4, 3);
