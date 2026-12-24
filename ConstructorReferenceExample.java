package ch16.sec06;

public class ConstructorReferenceExample {

    @FunctionalInterface
    interface MemberFactory {
        Member create(String name);
    }

    static class Member {
        private String name;

        public Member(String name) {
            this.name = name;
        }

        public void introduce() {
            System.out.println("회원 이름: " + name);
        }
    }

    public static void main(String[] args) {

        // 기존 람다식
        MemberFactory lambda =
            name -> new Member(name);

        // 생성자 참조
        MemberFactory reference = Member::new;

        Member member1 = lambda.create("Kim");
        Member member2 = reference.create("Lee");

        member1.introduce();
        member2.introduce();
    }
}