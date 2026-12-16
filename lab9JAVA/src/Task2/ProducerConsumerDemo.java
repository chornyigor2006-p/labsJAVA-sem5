package Task2;

import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        RingBuffer<String> firstBuffer = new RingBuffer<>(15);
        RingBuffer<String> secondBuffer = new RingBuffer<>(15);
        AtomicInteger messageCounter = new AtomicInteger(1);

        for (int i = 1; i <= 5; i++) {
            final int threadNum = i;
            Thread producer = new Thread(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        int msgId = messageCounter.getAndIncrement();
                        String msg = "Потік No " + threadNum + " згенерував повідомлення " + msgId;
                        firstBuffer.put(msg);
                        Thread.sleep(10); 
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Producer-" + i);

            producer.setDaemon(true);
            producer.start();
        }

        for (int i = 1; i <= 2; i++) {
            final int threadNum = i;
            Thread translator = new Thread(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        String received = firstBuffer.take();
                        String translated = "Потік No " + threadNum + " переклав повідомлення [" + received + "]";
                        secondBuffer.put(translated);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Translator-" + i);

            translator.setDaemon(true);
            translator.start();
        }

        for (int i = 1; i <= 100; i++) {
            String message = secondBuffer.take();
            System.out.println(i + ". " + message);
        }

        System.out.println("Основний потік завершив роботу. Потоки-демони автоматично зупиняться.");
    }
}