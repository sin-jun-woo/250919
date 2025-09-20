// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'GeneralUser'라는 이름의 public 클래스를 선언합니다.
// 'User' 추상 클래스를 상속(extends)받습니다.
// 따라서 부모 클래스가 가진 속성(username)과 기능(order, payment)을 그대로 물려받습니다.
public class GeneralUser extends User {

    // 생성자
    // 'new GeneralUser("이름")'과 같이 객체를 생성할 때 호출됩니다.
    public GeneralUser(String username) {
        // 'super(username)'을 통해 부모 클래스인 User의 생성자를 호출하여,
        // 사용자 이름(username)을 초기화합니다.
        super(username);
    }
}
