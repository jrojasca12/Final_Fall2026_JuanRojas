DROP TABLE IF EXISTS appointment;
DROP TABLE IF EXISTS vehicle;
DROP TABLE IF EXISTS customer;

CREATE TABLE customer (
    customer_id   VARCHAR(20)  NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    phone_number  VARCHAR(20)  NOT NULL,
    PRIMARY KEY (customer_id)
) ENGINE=InnoDB;

CREATE TABLE vehicle (
    vehicle_registration VARCHAR(20)  NOT NULL,
    customer_id          VARCHAR(20)  NOT NULL,
    vehicle_model        VARCHAR(100) NOT NULL,
    PRIMARY KEY (vehicle_registration),
    CONSTRAINT fk_vehicle_customer
        FOREIGN KEY (customer_id) REFERENCES customer (customer_id)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE appointment (
    booking_id           INT         NOT NULL AUTO_INCREMENT,
    vehicle_registration VARCHAR(20) NOT NULL,
    service_type         VARCHAR(50) NOT NULL,
    appointment_date     DATE        NOT NULL,
    appointment_time     VARCHAR(10) NOT NULL,
    PRIMARY KEY (booking_id),
    CONSTRAINT fk_appointment_vehicle
        FOREIGN KEY (vehicle_registration) REFERENCES vehicle (vehicle_registration)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;