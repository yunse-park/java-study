package ch17.sec01;

import java.util.List;

public class StreamLambdaExample {
    public static void main(String[] args) {

        // 거래 금액 목록
        List<Integer> amounts =
            List.of(10000, 25000, 15000);

        // 스트림 생성 및 요소 처리
        amounts.stream().forEach(amount -> {
            System.out.println(
                "거래 금액: " + amount + "원"
            );
        });

        // 원본 컬렉션 확인
        System.out.println(
            "원본 데이터: " + amounts
        );
    }
}