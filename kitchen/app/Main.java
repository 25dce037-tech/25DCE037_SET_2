package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        Counter[] counters = {
            new DineInCounter(new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, sales),
            new OnlineCounter(new String[] {"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };
        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        boolean interrupted = false;
        for (Thread thread : threads) {
            while (thread.isAlive()) {
                try {
                    thread.join();
                } catch (InterruptedException e) {
                    interrupted = true;
                }
            }
        }
        if (interrupted) {
            Thread.currentThread().interrupt();
        }

        int rejected = 0;
        System.out.println("---- Day summary ----");
        for (Counter counter : counters) {
            rejected += counter.getRejected();
            System.out.printf("%s: %d bill(s), %d rejected, Rs. %d%n",
                counter.getName(), counter.getBills(),
                counter.getRejected(), counter.getAmount());
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
