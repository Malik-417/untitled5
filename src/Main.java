public class Main {
    public static void main(String[] args) {
        // Задаем возраст напрямую в коде
        int age = 20; // Можно изменить это значение для тестирования
        // Проверяем условие с помощью if-else
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }
        // Задаем температуру напрямую в коде
        int temperature = 6;  // Можно изменить это значение для тестирования
        // Проверяем условие с помощью if-else
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }
        // Задаем скорость напрямую в коде
        int speed = 75; // Можно изменить это значение для тестирования
        // Проверяем условие с помощью if-else
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + " км/ч, то можно ездить спокойно");
        }
        // Задаем возраст напрямую в коде
        int agePerson = 22; // Можно изменить это значение для тестирования
        // Проверяем условия с помощью if-else if-else
        if (agePerson >= 2 && agePerson <= 6) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить в детский сад");
        } else if (agePerson >= 7 && agePerson <= 17) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить в школу");
        } else if (agePerson >= 18 && agePerson <= 24) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить в университет");
        } else if (agePerson> 24) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить на работу");
        } else {
            System.out.println("Некорректный возраст");
        }
        // Задаем возраст напрямую в коде
        int ageChild = 14; // Можно изменить это значение для тестирования
        int adult = 1; // 1 - взрослый присутствует, 0 - нет
        // Проверяем условия с помощью if-else if-else
        if (ageChild <=5) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то ему нельзя кататься на аттракционе");
        } else if (ageChild >= 5 && ageChild < 14) {
            if (adult == 1) {
                System.out.println("Если возраст ребенка равен " + ageChild + ", то ему можно кататься на аттракционе в сопровождении взрослого");
            } else {
                System.out.println("Если возраст ребенка равен " + ageChild + ", то ему нельзя кататься на аттракционе");
            }
        } if (ageChild >=14) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        // Задаем количество пассажиров в вагоне
        int passengers =30;// Можно изменить это значение для тестирования
        // Объявляем обычные переменные для вместимости вагона
        int maxPassengers = 102;
        int sittingSeats = 60;
        // Проверяем условия с помощью if-else
        if (passengers < sittingSeats) {
            System.out.println("В вагоне есть свободные сидячие места");
        } else if (passengers < maxPassengers) {
            System.out.println("В вагоне есть свободные стоячие места");
        } else {
            System.out.println("Вагон полностью заполнен");
        }       // Задаем три числа
        int one = 1;    // Можно изменить это значение
        int two = 2;    // Можно изменить это значение
        int three = 3;  // Можно изменить это значение
        // Проверяем условия с помощью if-else
        if (one > two && one > three) {
            System.out.println("Наибольшее число: " + one);
        } else if (two > one && two > three) {
            System.out.println("Наибольшее число: " + two);
        } else {
            System.out.println("Наибольшее число: " + three);
        }
    }
}