// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Bird'라는 이름의 public 클래스를 선언합니다.
// - 'Animal' 클래스를 상속(extends)받아, Animal의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
// - 'Flyable' 인터페이스를 구현(implements)하므로, Flyable의 메서드인 fly()를 구현해야 합니다.
public class Bird extends Animal implements Flyable {

    // '새'의 속성을 정의하는 private 멤버 변수들입니다.
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 현재 코드에서는 선언만 되어 있고, 값을 초기화하거나 사용하고 있지는 않습니다.
    private long weight;
    private String color;

    // 행위(메서드)들

    // Animal 클래스의 추상 메서드인 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void eat(String food) {
        // "새가 [음식]을 부리로 쪼아 먹고 있습니다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("새가 %s 을 부리로 쪼아 먹고 있습니다.\n", food);
    }

    // Animal 클래스의 추상 메서드인 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "새가 잠을 자고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("새가 잠을 자고 있습니다.\n");
    }

    // Flyable 인터페이스의 default 메서드인 'fly'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void fly() {
        // "새가 날고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("새가 날고 있습니다.\n");
    }
}
