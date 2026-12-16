package ru.kb251.lab9.task1;

public class OddRunnable implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 9; i += 2) {
            System.out.println("Нечётный поток: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}