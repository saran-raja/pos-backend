DROP TABLE IF EXISTS public.company CASCADE;
DROP TABLE IF EXISTS public.supplier CASCADE;
DROP TABLE IF EXISTS public.customer CASCADE;
DROP TABLE IF EXISTS public.discount CASCADE;
DROP TABLE IF EXISTS public.employee CASCADE;
DROP TABLE IF EXISTS public.inventory CASCADE;
DROP TABLE IF EXISTS public.inventory_transactions CASCADE;
DROP TABLE IF EXISTS public.payment CASCADE;
DROP TABLE IF EXISTS public.sale CASCADE;
DROP TABLE IF EXISTS public.sale_item CASCADE;
DROP TABLE IF EXISTS public.communication CASCADE;
DROP TABLE IF EXISTS public.product_category CASCADE;
DROP TABLE IF EXISTS public.product CASCADE;
DROP TABLE IF EXISTS public.role CASCADE;
DROP TABLE IF EXISTS public.users CASCADE;
DROP TABLE IF EXISTS employee_profile CASCADE;
CREATE TABLE public.company (
    id SERIAL PRIMARY KEY,
    company_code VARCHAR(20) UNIQUE,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    company_Name VARCHAR(100) UNIQUE NOT NULL,
    is_root_company BOOLEAN NOT NULL,
    is_active BOOLEAN NOT NULL,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP NOT NULL DEFAULT now()
 );
CREATE TABLE public.communication (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    company_fk BIGINT NOT NULL,
    email VARCHAR(255),
    phone_number VARCHAR(255),
    website VARCHAR(255),
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP NOT NULL DEFAULT now(),
    CONSTRAINT fk_customer_company FOREIGN KEY (company_fk) REFERENCES public.company(id)

);

CREATE TABLE public.customer (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    company_fk BIGINT NOT NULL,
    email VARCHAR(255) UNIQUE,
    phone VARCHAR(50) NOT NULL,
    loyalty_points INTEGER NOT NULL DEFAULT 0,
    created_date TIMESTAMP DEFAULT now() NOT NULL,
    modified_date TIMESTAMP,
    CONSTRAINT fk_customer_company FOREIGN KEY (company_fk) REFERENCES public.company(id)
);

CREATE TABLE public.supplier (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    company_fk BIGINT NOT NULL,
    contact_name VARCHAR(255),
    phone VARCHAR(50) NOT NULL,
    email VARCHAR(255),
    address TEXT,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP,
    CONSTRAINT fk_supplier_company FOREIGN KEY (company_fk) REFERENCES public.company(id)
);

CREATE TABLE public.role (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    role_name VARCHAR(255) NOT NULL,
    description TEXT,
    company_fk BIGINT NOT NULL,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP,
    CONSTRAINT fk_role_company FOREIGN KEY (company_fk) REFERENCES public.company(id)
);
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    guuid UUID NOT NULL UNIQUE DEFAULT gen_random_uuid(),
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    is_root_user BOOLEAN NOT NULL DEFAULT FALSE,
    company_fk BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    reset_token VARCHAR(255),
    reset_token_expiry TIMESTAMP,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_company FOREIGN KEY (company_fk) REFERENCES company(id),
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(id)
);
CREATE TABLE employee_profile (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    contact_info VARCHAR(255),
    designation VARCHAR(100),
    salary NUMERIC(10, 2),
    department VARCHAR(100),
    joined_date DATE,

    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

--CREATE TABLE users (
--    id SERIAL PRIMARY KEY,
--    guuid UUID NOT NULL UNIQUE,
--    username VARCHAR(50) NOT NULL UNIQUE,
--    company_fk BIGINT NOT NULL,
--    email VARCHAR(100) NOT NULL UNIQUE,
--    password TEXT NOT NULL,
--    is_root_user BOOLEAN NOT NULL DEFAULT FALSE,
--    role_id BIGINT NOT NULL,
--    enabled BOOLEAN NOT NULL,
--    created_date TIMESTAMP(6) NOT NULL,
--    modified_date TIMESTAMP(6),
--    CONSTRAINT fk_users_roles FOREIGN KEY (role_id) REFERENCES public.role(id),
--    CONSTRAINT fk_company FOREIGN KEY (company_fk) REFERENCES public.company(id)
--
--);
CREATE TABLE public.employee (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    company_fk BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    salary NUMERIC(10,2) NOT NULL,
    contact_info TEXT,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP,
    CONSTRAINT fk_employee_company FOREIGN KEY (company_fk) REFERENCES public.company(id),
    CONSTRAINT fk_employee_role FOREIGN KEY (role_id) REFERENCES public.role(id)
);
CREATE TABLE public.product_category (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    category_name VARCHAR(255) NOT NULL,
    company_id INTEGER NOT NULL,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP NOT NULL DEFAULT now(),
    CONSTRAINT fk_company FOREIGN KEY (company_id) REFERENCES company(id) ON DELETE CASCADE,
    CONSTRAINT unique_product_name_per_company UNIQUE (category_name, company_id)

);


CREATE TABLE public.product (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    company_fk BIGINT NOT NULL,
    description VARCHAR(255),
    price FLOAT NOT NULL,
    mrp FLOAT,
    discount FLOAT,
    hsn_code VARCHAR(50),
    min_stock INTEGER,
    weight FLOAT,
    weight_unit VARCHAR(20),
    dimensions VARCHAR(100),
    brand VARCHAR(255),
    unit VARCHAR(50),
    category_id INTEGER,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP NOT NULL DEFAULT now(),

    CONSTRAINT fk_product_company FOREIGN KEY (company_fk) REFERENCES public.company(id),
    CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES public.product_category(id),
    CONSTRAINT unique_product_name_company UNIQUE (name, company_fk)

);
CREATE TABLE public.inventory (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),
    product_id BIGINT NOT NULL UNIQUE,
    company_fk BIGINT NOT NULL,
    quantity_in_stock INTEGER NOT NULL,
    last_restocked TIMESTAMP,
    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP,

    CONSTRAINT fk_inventory_product FOREIGN KEY (product_id) REFERENCES public.product(id),
    CONSTRAINT fk_inventory_company FOREIGN KEY (company_fk) REFERENCES public.company(id)
);
CREATE TABLE public.inventory_transactions (
    id SERIAL PRIMARY KEY,
    guuid UUID NOT NULL DEFAULT gen_random_uuid(),

    product_id BIGINT NOT NULL,
    company_fk BIGINT NOT NULL,
    transaction_type VARCHAR(50) NOT NULL CHECK (transaction_type IN ('RESTOCK', 'SALE', 'ADJUSTMENT')),
    quantity INTEGER NOT NULL,
    transaction_date TIMESTAMP NOT NULL,
    user_id BIGINT NOT NULL,
    supplier_id BIGINT,
    customer_id BIGINT,

    created_date TIMESTAMP NOT NULL DEFAULT now(),
    modified_date TIMESTAMP NOT NULL DEFAULT now(),

    CONSTRAINT fk_inventory_transactions_product FOREIGN KEY (product_id) REFERENCES public.product(id),
    CONSTRAINT fk_inventory_transactions_user FOREIGN KEY (user_id) REFERENCES public.users(id),
    CONSTRAINT fk_inventory_transactions_company FOREIGN KEY (company_fk) REFERENCES public.company(id),
    CONSTRAINT fk_inventory_transactions_supplier FOREIGN KEY (supplier_id) REFERENCES public.supplier(id),
    CONSTRAINT fk_inventory_transactions_customer FOREIGN KEY (customer_id) REFERENCES public.customer(id)
);

 INSERT INTO company (company_Name,company_code, is_root_company, is_active, guuid, created_date)
VALUES ('Root Company','CUS' || SUBSTRING(REPLACE(gen_random_uuid()::text, '-', ''), 1, 6), true, true, gen_random_uuid(), NOW());

INSERT INTO role (guuid, created_date, role_name,company_fk)
VALUES (gen_random_uuid(), NOW(), 'ROLE_ROOT_ADMIN',1);

INSERT INTO role (guuid, created_date, role_name,company_fk)
VALUES (gen_random_uuid(), NOW(), 'ROLE_ADMIN',1);


 INSERT INTO company (company_Name,company_code, is_root_company, is_active, guuid, created_date)
VALUES ('SR Company', 'CUS' || SUBSTRING(REPLACE(gen_random_uuid()::text, '-', ''), 1, 6),false, true, gen_random_uuid(), NOW());
INSERT INTO role(guuid, created_date, role_name,company_fk)
VALUES (gen_random_uuid(), NOW(), 'ROLE_EMPLOYEE',1);

--INSERT INTO role (guuid, created_date, role_name,company_fk)
--VALUES (gen_random_uuid(), NOW(), 'ROLE_USER',1);
-- Root User
INSERT INTO users (guuid, username, company_fk, email, password, role_id, enabled, created_date, modified_date,is_root_user)
VALUES (gen_random_uuid(),'Root Admin',1,'admin@rootcompany.com','$2a$12$N0f3n5fYNpHlQJCl8WbeSOtvqFiHm8UgAz.e8YKMfZaWoAtrJjO8K', -- password: admin123
    1,true,NOW(),NOW(),true);

INSERT INTO users (guuid, username, company_fk, email, password, role_id, enabled, created_date, modified_date)
VALUES (gen_random_uuid(),'Saran',1,'saran@gmail.com','$2a$12$DdgWfsM4q2NwR87cuVJoRe8m18Yr3g3oinCjaaUaWsx9920vXXSzW', -- password: saran123
2,true,NOW(),NOW());
INSERT INTO employee_profile (user_id, contact_info, designation, salary, department, joined_date)
VALUES (1, '23000','ROLE_ROOT_ADMIN',0.00,'Admin','2024-06-01');

INSERT INTO employee_profile (user_id, contact_info, designation, salary, department, joined_date)
VALUES (2, '23000','ROLE_EMPLOYEE',18000.00,'Sales','2024-06-01');
