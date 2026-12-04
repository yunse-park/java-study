package ch15.sec07;

import java.util.*;

public class SynchronizedMapExample {
    public static void main(String[] args) {

        Map<String, Integer> accounts =
            Collections.synchronizedMap(
                new HashMap<>()
            );

        accounts.put("Kim", 100000);
        accounts.put("Lee", 200000);
        accounts.put("Park", 150000);

        System.out.println(
            "Kim 잔액: " + accounts.get("Kim")
        );

        synchronized (accounts) {
            for (Map.Entry<String, Integer> entry
                    : accounts.entrySet()) {

                System.out.println(
                    entry.getKey() + ": "
                    + entry.getValue()
                );
            }
        }
    }
}