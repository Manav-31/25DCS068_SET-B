package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        Counter[] counters = new Counter[2];

        counters[0] = new DineInCounter(dineItems, sales);
        counters[1] = new OnlineCounter(onlineItems, sales);

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        try {
            for (int i = 0; i < threads.length; i++) {
                threads[i].join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted");
            return;
        }

        int totalRejected = 0;

        for (int i = 0; i < counters.length; i++) {
            totalRejected += counters[i].getRejected();
        }

        System.out.println("Day summary");
        for (int i = 0; i < counters.length; i++) {
            System.out.println(counters[i].getName() + ": " + counters[i].getBills() + " Bills: " + counters[i].getRejected() + " Rejected rs. : " + counters[i].getAmount());
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
