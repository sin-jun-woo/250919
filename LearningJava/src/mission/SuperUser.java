// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'SuperUser'라는 이름의 public 클래스를 선언합니다.
// - 'User' 추상 클래스를 상속(extends)받아 기본적인 사용자 속성(username)과 기능(order, payment)을 물려받습니다.
// - 'ReviewerRole'과 'AdminRole' 두 개의 인터페이스를 구현(implements)합니다.
//   이를 통해 '리뷰 작성'과 '사용자 관리' 등 여러 역할을 동시에 수행할 수 있게 됩니다.
public class SuperUser extends User implements ReviewerRole, AdminRole {

    // 생성자
    // 'new SuperUser("이름")'과 같이 객체를 생성할 때 호출됩니다.
    public SuperUser(String username) {
        // 'super(username)'을 통해 부모 클래스인 User의 생성자를 호출하여,
        // 사용자 이름(username)을 초기화합니다.
        super(username);
    }

    // AdminRole 인터페이스의 추상 메서드 'manageUsers'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void manageUsers() {
        // "슈퍼유저( [이름] )은 유저를 매니징 할 수 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("슈퍼유저(" + username + ")은 유저를 매니징 할 수 있습니다.");
    }

    // AdminRole 인터페이스의 추상 메서드 'changeSettings'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void changeSettings() {
        // "슈퍼유저( [이름] )은 세팅을 변경할 수 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("슈퍼유저(" + username + ")은 세팅을 변경할 수 있습니다.");
    }

}
