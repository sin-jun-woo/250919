// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'User'라는 이름의 public 추상 클래스를 선언합니다.
// 'abstract' 키워드가 붙어있어 직접 객체(인스턴스)를 생성할 수 없습니다.
// 다른 사용자 클래스(GeneralUser, ReviewerUser 등)에게 공통 기능을 물려주기 위한 '부모' 역할을 합니다.
// 'CustomerRole' 인터페이스를 구현(implements)하므로, 해당 인터페이스가 요구하는 메서드(order, payment)를 반드시 구현해야 합니다.
public abstract class User implements CustomerRole {

    // 속성 (멤버 변수)
    // 'protected' 접근 제어자는 이 'username' 변수가
    // 1. 같은 패키지('mission') 내의 다른 클래스에서 접근 가능하고,
    // 2. 다른 패키지에 있더라도 'User'를 상속받은 자식 클래스에서 접근 가능함을 의미합니다.
    protected String username;

    // 생성자
    // 'new User("이름")'과 같이 자식 클래스에서 'super("이름")' 형태로 호출됩니다.
    // 사용자 객체가 생성될 때 사용자 이름(username)을 초기화하는 역할을 합니다.
    public User(String username) {
        // 파라미터로 받은 'username' 값을 이 객체의 'this.username' 필드에 할당합니다.
        this.username = username;
    }

    // CustomerRole 인터페이스의 'order' 메서드를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void order() {
        // "유저( [이름] )은 주문을 할 수 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("유저(" + username + ")은 주문을 할 수 있습니다.");
    }

    // CustomerRole 인터페이스의 'payment' 메서드를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void payment() {
        // "유저( [이름] )은 결제를 할 수 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("유저(" + username + ")은 결제를 할 수 있습니다.");
    }

}
