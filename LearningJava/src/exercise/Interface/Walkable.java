// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Walkable'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '걸을 수 있는' 능력을 정의합니다.
// 이 인터페이스를 구현(implements)하는 클래스는 '걸을 수 있다'는 규칙을 따라야 합니다.
public interface Walkable {

    // '걷는다'는 행위를 정의하는 추상 메서드입니다.
    // 메서드의 본문({})이 없으며, 이 인터페이스를 구현하는 클래스가
    // 구체적인 걷는 동작을 반드시 코드로 작성해야 합니다.
    void walk();
}
