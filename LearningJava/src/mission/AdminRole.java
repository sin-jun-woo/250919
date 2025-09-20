// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'AdminRole'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '관리자'가 수행할 수 있는 기능(역할)을 정의합니다.
public interface AdminRole {
    // '사용자를 관리한다'는 행위를 정의하는 추상 메서드입니다.
    // 메서드의 본문({})이 없으며, 이 인터페이스를 구현(implements)하는 클래스가
    // 구체적인 사용자 관리 동작을 반드시 코드로 작성해야 합니다.
    void manageUsers();

    // '설정을 변경한다'는 행위를 정의하는 추상 메서드입니다.
    // 'manageUsers'와 마찬가지로, 이 인터페이스를 구현하는 클래스에서 반드시 구현해야 합니다.
    void changeSettings();
}
