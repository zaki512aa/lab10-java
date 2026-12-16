package ru.kb251.lab9.task1;

public class MainTask1 {
    public static void main(String[] args) {
        Thread evenThread = new EvenThread();
        Thread oddThread = new Thread(new OddRunnable());

        // Запускаем оба потока асинхронно
        evenThread.start();
        oddThread.start();
    }
}