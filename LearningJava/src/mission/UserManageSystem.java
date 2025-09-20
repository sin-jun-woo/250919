// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 사용자 관리 시스템의 동작을 테스트하기 위한 클래스입니다.
public class UserManageSystem {

    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args){

        // User 타입의 배열을 생성하고, 다양한 종류의 사용자 객체들로 초기화합니다.
        // GeneralUser, ReviewerUser, SuperUser는 모두 User 클래스를 상속받았기 때문에
        // User 배열에 함께 담을 수 있습니다. (다형성)
        User[] users = new User[]{
                new GeneralUser("김지민"), new GeneralUser("이승우"), new GeneralUser("박현주"),
                new ReviewerUser("정민재"), new ReviewerUser("강지현"),
                new SuperUser("임서연"),
        };

        // 향상된 for문을 사용하여 배열에 있는 모든 user 객체를 순서대로 순회합니다.
        for(User user: users){
            // 'instanceof' 연산자를 사용하여 현재 user 객체가 CustomerRole 인터페이스를 구현했는지 확인합니다.
            // User 추상 클래스가 CustomerRole을 구현하므로, 모든 자식 클래스는 이 조건을 만족합니다.
            if (user instanceof CustomerRole){
                // user를 CustomerRole 타입으로 강제 형변환(casting)한 후, order()와 payment() 메서드를 호출합니다.
                // User 클래스에 이미 구현된 메서드가 실행됩니다.
                ((CustomerRole) user).order();
                ((CustomerRole) user).payment();
            }

            // 현재 user 객체가 ReviewerRole 인터페이스를 구현했는지 확인합니다.
            // ReviewerUser와 SuperUser 클래스가 이 조건을 만족합니다.
            if (user instanceof ReviewerRole){
                // user를 ReviewerRole 타입으로 형변환한 후, writeReview()와 giveRating() 메서드를 호출합니다.
                // ReviewerRole 인터페이스에 기본(default)으로 구현된 메서드가 실행됩니다.
                ((ReviewerRole) user).writeReview();
                ((ReviewerRole) user).giveRating();
            }

            // 현재 user 객체가 AdminRole 인터페이스를 구현했는지 확인합니다.
            // SuperUser 클래스만 이 조건을 만족합니다.
            if (user instanceof AdminRole){
                // user를 AdminRole 타입으로 형변환한 후, manageUsers()와 changeSettings() 메서드를 호출합니다.
                // SuperUser 클래스에서 재정의(override)한 메서드가 실행됩니다.
                ((AdminRole) user).manageUsers();
                ((AdminRole) user).changeSettings();
            }
        }

    }

}
