// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'ReviewerUser'라는 이름의 public 클래스를 선언합니다.
// - 'User' 추상 클래스를 상속(extends)받아 기본적인 사용자 속성(username)과 기능(order, payment)을 물려받습니다.
// - 'ReviewerRole' 인터페이스를 구현(implements)하여 '리뷰 작성'과 '평점 부여' 같은 추가적인 역할을 수행할 수 있게 됩니다.
public class ReviewerUser extends User implements ReviewerRole {

    // 생성자
    // 'new ReviewerUser("이름")'과 같이 객체를 생성할 때 호출됩니다.
    public ReviewerUser(String username) {
        // 'super(username)'을 통해 부모 클래스인 User의 생성자를 호출하여,
        // 사용자 이름(username)을 초기화합니다.
        super(username);
    }
}
