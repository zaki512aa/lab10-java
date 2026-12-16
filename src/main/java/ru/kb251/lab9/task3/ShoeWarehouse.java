package ru.kb251.lab9.task3;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {

    public static final List<String> PRODUCT_LIST = List.of(
            "Nike Air Max",
            "Adidas Ultraboost",
            "New Balance 574",
            "Puma RS-X",
            "Reebok Classic"
    );

    private static final int MAX_CAPACITY = 5;
    private final LinkedList<Order> orders = new LinkedList<>();
    private final ExecutorService fulfillmentExecutor;

    public ShoeWarehouse(int workerThreads) {
        this.fulfillmentExecutor = Executors.newFixedThreadPool(workerThreads);
    }

    public synchronized void receiveOrder(Order order) {
        while (orders.size() >= MAX_CAPACITY) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        orders.addLast(order);
        System.out.println("[" + Thread.currentThread().getName() + "] Принят заказ: " + order + " | В очереди: " + orders.size());
        notifyAll();

        // Сразу ставим задачу на обработку принятого заказа в пул склада
        fulfillmentExecutor.submit(this::fulfillOrder);
    }

    public synchronized Order fulfillOrder() {
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        Order order = orders.removeFirst();
        System.out.println("[" + Thread.currentThread().getName() + "] Выполнен заказ: " + order + " | Осталось: " + orders.size());
        notifyAll();
        return order;
    }

    public void shutdown() {
        fulfillmentExecutor.shutdown();
        try {
            if (!fulfillmentExecutor.awaitTermination(1, TimeUnit.MINUTES)) {
                fulfillmentExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            fulfillmentExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}