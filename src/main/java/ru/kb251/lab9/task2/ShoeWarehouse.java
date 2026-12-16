package ru.kb251.lab9.task2;

import java.util.LinkedList;
import java.util.List;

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

    public synchronized void receiveOrder(Order order) {
        // Ждём, пока на складе не освободится место
        while (orders.size() >= MAX_CAPACITY) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        orders.addLast(order);
        System.out.println("[Producer] Добавлен заказ: " + order + " | В очереди: " + orders.size());
        notifyAll();
    }

    public synchronized Order fulfillOrder() {
        // Ждём появления хотя бы одного заказа
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        // Забираем первый заказ по принципу FIFO
        Order order = orders.removeFirst();
        System.out.println("[" + Thread.currentThread().getName() + "] Обработан: " + order + " | Осталось: " + orders.size());
        notifyAll();
        return order;
    }
}