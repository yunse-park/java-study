package ch16.sec06;

public class OverloadedConstructorReferenceExample {

    @FunctionalInterface
    interface EmptyAccountFactory {
        Account create();
    }

    @FunctionalInterface
    interface AccountFactory {
        Account create(String owner, int balance);
    }

    static class Account {
        private String owner;
        private int balance;

        // 매개변수가 없는 생성자
        public Account() {
            this("미지정", 0);
        }

        // 매개변수가 두 개인 생성자
        public Account(String owner, int balance) {
            this.owner = owner;
            this.balance = balance;
        }

        public void printInfo() {
            System.out.println(
                owner + "의 잔액: " + balance
            );
        }
    }

    public static void main(String[] args) {

        EmptyAccountFactory factory1 =
            Account::new;

        AccountFactory factory2 =
            Account::new;

        Account account1 = factory1.create();
        Account account2 = factory2.create("Kim", 50000);

        account1.printInfo();
        account2.printInfo();
    }
}