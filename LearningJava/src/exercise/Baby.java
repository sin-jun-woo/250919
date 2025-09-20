// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'Baby'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 아기의 정보를 담는 역할을 합니다.
public class Baby {

    // 'name'과 'age'라는 private 멤버 변수(속성)를 선언합니다.
    // 'private'은 이 클래스 내부에서만 접근할 수 있음을 의미하여, 외부에서 직접 값을 바꾸는 것을 막습니다.
    private String name;
    // 'age' 속성은 선언만 되어 있고 현재 코드에서는 초기화되거나 사용되지 않고 있습니다.
    private int age;

    // 'name' 필드의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public String getName() {
        // 이 객체가 가지고 있는 'name' 값을 반환합니다.
        return name;
    }

    // 'Baby' 클래스의 생성자입니다.
    // 'new Baby("이름")'과 같이 객체를 생성할 때 호출되며, 아기의 이름을 초기화하는 역할을 합니다.
    public Baby(String name) {
        // 파라미터로 전달받은 'name' 값을 이 객체의 'this.name' 필드에 할당합니다.
        this.name = name;
    }
}
