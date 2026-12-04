package ch15.sec07;

import java.util.*;
import java.util.concurrent.*;

public class SynchronizedListExample {
    public static void main(String[] args)
            throws Exception {

        List<Integer> numbers =
            Collections.synchronizedList(
                new ArrayList<>()
            );

        ExecutorService executor =
            Executors.newFixedThreadPool(4);

        List<Future<?>> tasks = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            final int threadNo = i;

            tasks.add(executor.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    numbers.add(threadNo * 1000 + j);
                }
            }));
        }

        executor.shutdown();

        for (Future<?> task : tasks) {
            task.get();
        }

        System.out.println(
            "저장된 데이터 수: " + numbers.size()
        );
    }
}