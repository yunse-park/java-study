
package ch16.sec01;

public class LambdaIntroductionExample {
    public static void main(String[] args) {

        // 기존 익명 객체 방식
        Runnable oldTask = new Runnable() {
            @Override
            public void run() {
                System.out.println("익명 객체 실행");
            }
        };

        // 람다식 방식
        Runnable lambdaTask =
            () -> System.out.println("람다식 실행");

        oldTask.run();
        lambdaTask.run();
    }
}