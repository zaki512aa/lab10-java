package ru.kb251.lab9.task3;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainTask3 {
    public static void main(String[] args) throws InterruptedException {
        int totalOrders = 15;
        ShoeWarehouse warehouse = new ShoeWarehouse(3);
        ExecutorService orderSenderExecutor = Executors.newFixedThreadPool(2);

        Random random = new Random();
        for (int i = 1; i <= totalOrders; i++) {
            String shoe = ShoeWarehouse.PRODUCT_LIST.get(random.nextInt(ShoeWarehouse.PRODUCT_LIST.size()));
            int qty = random.nextInt(1, 6);
            Order order = new Order(i, shoe, qty);

            orderSenderExecutor.submit(() -> warehouse.receiveOrder(order));
        }

        // Ждём завершения отправки всех заказов
        orderSenderExecutor.shutdown();
        if (!orderSenderExecutor.awaitTermination(1, TimeUnit.MINUTES)) {
            orderSenderExecutor.shutdownNow();
        }

        // Завершаем пул обработки заказов на складе
        warehouse.shutdown();
        System.out.println("Все заказы отправлены и обработаны, пулы потоков остановлены.");
    }
}