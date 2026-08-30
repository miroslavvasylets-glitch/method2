import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Задача 1 ===");
        checkLeapYear(2021);
        checkLeapYear(2024);

        System.out.println("\n=== Задача 2 ===");
        recommendAppVersion(0, 2014);
        recommendAppVersion(1, 2023);

        System.out.println("\n=== Задача 3 ===");
        int deliveryDistance = 95;
        int deliveryDays = calculateDeliveryDays(deliveryDistance);
        if (deliveryDays > 0) {
            System.out.println("Потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Доставка свыше 100 км не осуществляется.");
        }
    }

    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void recommendAppVersion(int clientOS, int clientDeviceYear) {
        int thresholdYear = 2015;

        if (clientOS == 0) {
            if (clientDeviceYear < thresholdYear) {
                System.out.println("Установите облегченную версию приложения для iOS по ссылке");
            } else {
                System.out.println("Установите обычную версию приложения для iOS по ссылке");
            }
        } else if (clientOS == 1) {
            if (clientDeviceYear < thresholdYear) {
                System.out.println("Установите облегченную версию приложения для Android по ссылке");
            } else {
                System.out.println("Установите обычную версию приложения для Android по ссылке");
            }
        } else {
            System.out.println("Неизвестная операционная система.");
        }
    }

    public static int calculateDeliveryDays(int deliveryDistance) {
        if (deliveryDistance <= 20) {
            return 1;
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            return 2;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            return 3;
        } else {
            return -1;
        }
    }
}