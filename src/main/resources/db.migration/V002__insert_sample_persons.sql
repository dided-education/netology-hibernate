INSERT INTO netology.persons (name, surname, age, phone_number, city_of_living)
VALUES
    ('Ivan', 'Petrov', 30, 79001234567, 'MOSCOW'),
    ('Anna', 'Smirnova', 25, 79007654321, 'SAINT-PETERSBURG'),
    ('Oleg', 'Sidorov', 41, NULL, 'MOSCOW')
ON CONFLICT (name, surname, age) DO NOTHING;