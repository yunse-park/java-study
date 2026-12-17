package ch15.sec08;

import java.util.List;
import java.util.Set;
import java.util.Map;

public class UnmodifiableCollectionExample {
    public static void main(String[] args) {

        // 수정할 수 없는 List
        List<String> currencies =
            List.of("KRW", "USD", "CAD");

        System.out.println(currencies);

        // 수정할 수 없는 Set
        Set<String> roles =
            Set.of("USER", "ADMIN");

        System.out.println(roles);

        // 수정할 수 없는 Map
        Map<String, Integer> fees =
            Map.of("BASIC", 500, "VIP", 0);

        System.out.println("BASIC 수수료: "
            + fees.get("BASIC"));

        // 수정 시도
        try {
            currencies.add("EUR");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "수정할 수 없는 컬렉션입니다."
            );
        }
    }
}