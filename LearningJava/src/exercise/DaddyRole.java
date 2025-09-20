// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'DaddyRole'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '아빠'의 역할을 정의합니다.
public interface DaddyRole {

    // '아기를 교육한다'는 행위를 정의하는 추상 메서드입니다.
    // 이 인터페이스를 구현하는 클래스는 반드시 이 메서드를 구체적으로 구현해야 합니다.
    // 파라미터로 Baby 객체를 받아서, 아기를 교육하는 기능을 수행합니다.
    void educateBaby(Baby baby);

    // '매일 사랑한다고 말한다'는 행위를 정의하는 'default' 메서드입니다.
    // default 메서드는 인터페이스에 미리 구현된 코드를 포함할 수 있습니다.
    // 이 인터페이스를 구현하는 클래스는 이 메서드를 그대로 사용하거나, 필요에 따라 재정의(Override)할 수 있습니다.
    default void sayLoveEveryDay() {
        System.out.println("우리 아기 사랑합니다~");
    }
}
