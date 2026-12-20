INSERT INTO netology_hibernate.persons (name, surname, age, phone_number, city_of_living)
VALUES
    ('Ivan', 'Petrov', 30, 79001234567, 'Moscow'),
    ('Anna', 'Smirnova', 25, 79007654321, 'Saint-Petersburg'),
    ('Oleg', 'Sidorov', 41, NULL, 'Moscow')
ON CONFLICT (name, surname, age) DO NOTHING;
