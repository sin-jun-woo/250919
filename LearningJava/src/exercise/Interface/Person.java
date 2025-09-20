// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Person'이라는 이름의 public 클래스를 선언합니다.
// - 'Animal' 클래스를 상속(extends)받아, Animal의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
// - 'Walkable' 인터페이스를 구현(implements)하므로, Walkable의 추상 메서드인 walk()를 반드시 구현해야 합니다.
public class Person extends Animal implements Walkable {

    // '사람'의 속성을 정의하는 private 멤버 변수들입니다.
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    private String name;
    private String job;
    private int height;

    // 행위(메서드)들

    // Animal 클래스의 추상 메서드인 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void eat(String food) {
        // "사람이 [음식]을 젓가락으로 먹는다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("사람이 %s을 젓가락으로 먹는다.\n", food);
    }

    // Animal 클래스의 추상 메서드인 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "사람이 자고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("사람이 자고 있습니다.\n");
    }

    // Walkable 인터페이스의 추상 메서드인 'walk'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void walk() {
        // "사람이 걷고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("사람이 걷고 있습니다.\n");
    }

    // private 필드인 'name'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public String getName() {
        return name;
    }

    // private 필드인 'name'의 값을 외부에서 설정할 수 있도록 제공하는 public 메서드(setter)입니다.
    public void setName(String name) {
        // 파라미터로 받은 'name' 값을 이 객체의 'this.name' 필드에 할당합니다.
        this.name = name;
    }
}
