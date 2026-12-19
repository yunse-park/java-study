package ch16.sec04;

public class ReturnLambdaExample {

    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        // 덧셈
        Calculator add = (a, b) -> a + b;

        // 뺄셈
        Calculator subtract = (a, b) -> a - b;

        // 곱셈
        Calculator multiply = (a, b) -> {
            int result = a * b;
            return result;
        };

        System.out.println("덧셈: "
            + add.calculate(100, 30));

        System.out.println("뺄셈: "
            + subtract.calculate(100, 30));

        System.out.println("곱셈: "
            + multiply.calculate(100, 30));
    }
}