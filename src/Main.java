import java.time.LocalDate;

public class Main {
    //task1
    public static String isLeapYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            return year + " год — високосный год";
        } else {
            return year + " год — невисокосный год";
        }
    }

    //task 2
    public static String chooseVersion(int clientOS, int year) {
        int currentYear = LocalDate.now().getYear();
        if (clientOS == 0 && year >= currentYear) {
            return "Установите версию приложения для iOS по ссылке";
        }
        if (clientOS == 0 && year < currentYear) {
            return "Установите облегченную версию приложения для iOS по ссылке";
        }
        if (clientOS == 1 && year >= currentYear) {
            return "Установите версию приложения для Android по ссылке";
        }
        if (clientOS == 1 && year < currentYear) {
            return "Установите облегченную версию приложения для Android по ссылке";
        }
        return "Неизвестная операционная система"; /*по заданию не просили, но иначе метод не будет работать,
        если введут некорректную операционную систему*/
    }

    //task 3
    public static String calculateDelivery(int distance) {
        if (distance <= 20) {
            return "Потребуется дней: 1";
        } else if (distance <= 60) {
            return "Потребуется дней: 2";
        } else if (distance <= 100) {
            return "Потребуется дней: 3";
        } else {
            return "Доставки нет";
        }
    }

    public static void main(String[] args) {
        //task 1
        int yearForCheck = 2021;
        System.out.println(isLeapYear(yearForCheck));
        //task 2
        int clientOS = 1;
        int clientDeviceYear = 2023;
        System.out.println(chooseVersion(clientOS, clientDeviceYear));
        //task 3
        int deliveryDistance = 95;
        System.out.println(calculateDelivery(deliveryDistance));
    }
}