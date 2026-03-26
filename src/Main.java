//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int firstFriday = 6;
        for (int day = 1; day <= 31; day++){
            if ((day - firstFriday)%7 == 0){
                System.out.println("Сегодня пятница " + day + "-е число");
            }
        }
        System.out.println("________");

        System.out.println("Задача 2.1");
        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (42_195 - distance) + " метров");
            distance = distance + 500;
        }
        while (distance < 42_195);
        System.out.println("________");

        System.out.println("Задача 2.2");
        for (int distance1 = 0; distance1 < 42_195; distance1 = distance1 + 500){
            System.out.println("Держитесь! Осталось " + (42_195 - distance1) + " метров");
        }
        System.out.println("________");

        System.out.println("Задача 3.1");
        int money = 1_080;
        int day = 0;
        while (money >= 100) {
           day ++;
           if (day % 5 == 0) {
               continue;
           } else {
               money = money -100;
           }
        }
        System.out.println("Вы можете оставить автомобиль на " + day + " дней");
        System.out.println("________");

        System.out.println("Задача 3.2");
        int money1 = 1_080;
        int day1 =0;
        for (; money1 >= 100;){
            day1++;
            if (day1 % 5 == 0){
                continue;
            } else {
                money1 = money1 - 100;
            }
        }
        System.out.println("Вы можете оставить автомобиль на " + day1 + " дней");
        System.out.println("________");

        System.out.println("Задача 4");
        int month = 0;
        int total = 0;
        while (total >= 0){
            month++;
            total = total + 15_000;
            if (month % 6 ==0){
                total = total + total/100*7;
            }
            if (total >= 12_000_000){
                break;
            }
            System.out.println("месяц " + month + " - сумма = "+ total);
        }
        System.out.println("для накопления 12 млн вам понадобиться "+ month + " месяца" + ", итоговая сумма = " + total);
        System.out.println("________");

        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                minute = minute + 2;
                if (overheats == 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                continue;
            }
            charge = charge +2;
        }
        System.out.println("Время зарядки составило " + minute + " минут");

    }
}