// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'FamilyRole'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 'DaddyRole'과 'HusbandRole' 인터페이스를 상속(extends)받습니다.
// 따라서 'FamilyRole'은 'DaddyRole'과 'HusbandRole'이 가진 모든 추상 메서드와 default 메서드를 물려받습니다.
// 즉, '가족 구성원'은 '아빠'와 '남편'의 역할을 모두 수행할 수 있어야 합니다.
public interface FamilyRole extends DaddyRole, HusbandRole{

    // 부모 인터페이스들(DaddyRole, HusbandRole)에 있는 default 메서드 'sayLoveEveryDay()'를 재정의(Override)합니다.
    // 두 부모 인터페이스에 이름이 같은 default 메서드가 존재하므로,
    // 이들을 상속받는 자식 인터페이스는 해당 메서드를 재정의하여 어떤 동작을 할지 명확히 지정해주어야 합니다.
    @Override
    default void sayLoveEveryDay() {
        // 'DaddyRole' 인터페이스의 'sayLoveEveryDay()' 메서드를 명시적으로 호출합니다.
        DaddyRole.super.sayLoveEveryDay();
        // 'HusbandRole' 인터페이스의 'sayLoveEveryDay()' 메서드를 명시적으로 호출합니다.
        HusbandRole.super.sayLoveEveryDay();
        // 결과적으로 이 메서드를 호출하면 "우리 아기 사랑합니다~"와 "우리 아내 사랑합니다~"가 모두 출력됩니다.
    }
}
