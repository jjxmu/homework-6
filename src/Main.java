//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        System.out.println("Задача 1");

        int firstFriday = 5;
        for (int i = firstFriday; i <= 31; i += 7) {
            System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }

        //Задача 2.1
        System.out.println("Задача 2.1");
        int distance = 0;
        int distanceMax = 42_195;
        int distanceDelta;
        do {
            distance += 500;
            if (distance >= distanceMax) {
                break;
            }
            distanceDelta = distanceMax - distance;
            System.out.println("Держитесь! Осталось " + distanceDelta + " метров");
        } while (distance <= 42_195);
        System.out.println("Молодец! Вы прошли марафон!");

        //Задача 2.2
        System.out.println("Задача 2.2");
        int distanceDelta2;
        for (int i = 0; i <= distanceMax; i += 500) {
            distanceDelta2 = distanceMax - i;
            System.out.println("Держитесь! Осталось " + distanceDelta2 + " метров");
        }
        System.out.println("Молодец! Вы прошли марафон!");

        //Задача 3
        System.out.println("Задача 3.1");
        int budget = 10000;
        int days = 1;
        while (budget > 0) {
            if (days % 5 == 0 && days != 0) {
                days++;
                continue;
            }
            budget -= 100;
            days++;
        }
        System.out.println("Бюджета хватит на дней парковки: " + days);

        //Задача 3.2
        System.out.println("Задача 3.2");
        int budget2 = 10000;
        int days2 = 1;
        for (int i = 1; budget2 > 0; i++) {
            if (i % 5 == 0 && i != 0) {
                days2++;
                continue;
            }
            budget2 -= 100;
            days2++;
        }
        System.out.println("Бюджета хватит на дней парковки: " + days2);

        //Задача 4
        System.out.println("Задача 4");
        int month = 0;
        double total = 0;
        int money = 15_000;
        while (true) {
            total += money;
            month++;
            if (month % 6 == 0) {
                total = total * 1.07;
            }
            System.out.println("В " + month + "-м месяце накоплено: " + String.format("%.2f", total));
            if (total >= 12_000_000) {
                System.out.println("Отметка в 12 000 000 достигнута за " + month + " месяцев");
                break;
            }
        }

        //Задача 5
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (overheats <= 3 && charge <= 100) {
            if (minute % 10 == 0 && minute != 0) {
                overheats++;
                if (overheats == 3) {
                    System.out.println("Зарядка прекращена, текущий заряд: " + charge);
                    break;
                }
                System.out.println("Перегрев устройства! Заряд прекратился на 2 минуты");
                minute += 2;
                continue;
            }
            minute++;
            charge += 2;
            if (charge == 100) {
                break;
            }
        }
        System.out.println("Устройство заряжалось в течение " + minute + " минут");

    }
}