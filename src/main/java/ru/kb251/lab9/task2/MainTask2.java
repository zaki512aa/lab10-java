package ru.kb251.lab9.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainTask2 {
    public static void main(String[] args) throws InterruptedException {
        ShoeWarehouse warehouse = new ShoeWarehouse();
        int totalOrders = 15; // кратно 5
        int ordersPerConsumer = 5;
        int consumersCount = totalOrders / ordersPerConsumer;

        // Поток-производитель генерирует n заказов
        Thread producer = new Thread(() -> {
            Random random = new Random();
            for (int i = 1; i <= totalOrders; i++) {
                String shoe = ShoeWarehouse.PRODUCT_LIST.get(random.nextInt(ShoeWarehouse.PRODUCT_LIST.size()));
                int qty = random.nextInt(1, 6);
                warehouse.receiveOrder(new Order(i, shoe, qty));
            }
        }, "Producer");

        // Потоки-потребители обрабатывают по 5 заказов каждый
        List<Thread> consumers = new ArrayList<>();
        for (int i = 1; i <= consumersCount; i++) {
            Thread consumer = new Thread(() -> {
                for (int j = 0; j < ordersPerConsumer; j++) {
                    warehouse.fulfillOrder();
                }
            }, "Consumer-" + i);
            consumers.add(consumer);
        }

        producer.start();
        for (Thread consumer : consumers) {
            consumer.start();
        }

        producer.join();
        for (Thread consumer : consumers) {
            consumer.join();
        }

        System.out.println("Все заказы обработаны.");
    }
}