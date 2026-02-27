package javaHandsOn.multithreading;

import java.util.concurrent.*;

class NumberProducer implements Runnable {
    private BlockingQueue<Integer> queue;

    public NumberProducer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        int[] numbers = {1, 2, -3, 4, 5, -6, 7, 8, -9};

        try {
            for (int num : numbers) {
                queue.put(num);
                System.out.println("Produced: " + num);
                Thread.sleep(300);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class OddConsumer implements Runnable {
    private BlockingQueue<Integer> queue;

    public OddConsumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int num = queue.take();
                if (num > 0 && num % 2 != 0) {
                    System.out.println("Odd Thread consumed: " + num);
                } else {
                    queue.put(num); // put back if not applicable
                }
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class EvenConsumer implements Runnable {
    private BlockingQueue<Integer> queue;

    public EvenConsumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int num = queue.take();
                if (num > 0 && num % 2 == 0) {
                    System.out.println("Even Thread consumed: " + num);
                } else {
                    queue.put(num);
                }
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class NegativeConsumer implements Runnable {
    private BlockingQueue<Integer> queue;

    public NegativeConsumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int num = queue.take();
                if (num < 0) {
                    System.out.println("Negative Thread consumed: " + num);
                } else {
                    queue.put(num);
                }
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class ThreeThreadProblem {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

        ExecutorService executor = Executors.newFixedThreadPool(4);

        executor.submit(new NumberProducer(queue));
        executor.submit(new OddConsumer(queue));
        executor.submit(new EvenConsumer(queue));
        executor.submit(new NegativeConsumer(queue));
    }
}