package ch16.sec05;

public class StaticMethodReferenceExample {

    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        // 기존 람다식
        Calculator lambda =
            (a, b) -> Math.max(a, b);

        // 정적 메소드 참조
        Calculator reference = Math::max;

        System.out.println(
            "람다식: " + lambda.calculate(10, 20)
        );

        System.out.println(
            "메소드 참조: " + reference.calculate(10, 20)
        );
    }
}