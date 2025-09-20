// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'Wife'라는 이름의 public 인터페이스를 선언합니다.
// 인터페이스는 특정 역할을 수행하는 클래스가 반드시 구현해야 할 메서드들의 명세(규칙)입니다.
// 이 인터페이스를 구현하는 클래스는 '아내'의 역할을 수행할 수 있게 됩니다.
public interface Wife {

    // '남편을 돌본다'는 행위를 정의하는 추상 메서드입니다.
    // 이 인터페이스를 구현하는 클래스는 반드시 이 메서드를 구체적으로 구현해야 합니다.
    // 파라미터로 HusbandRole 타입을 받아서, 남편 역할(HusbandRole)을 하는 객체를 돌보는 기능을 수행합니다.
    void takeCareHusband(HusbandRole husbandRole);

    // '이름을 가져온다'는 행위를 정의하는 추상 메서드입니다.
    // 이 인터페이스를 구현하는 클래스는 반드시 이 메서드를 구현하여 이름을 문자열(String)로 반환해야 합니다.
    String getName();
}
