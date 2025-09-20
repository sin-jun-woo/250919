// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// 'Dog'라는 이름의 public 클래스를 선언합니다.
// 'Animal' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Animal' 클래스의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
public class Dog extends Animal {

    // 부모 클래스인 Animal의 추상 메서드 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    // @Override 어노테이션은 컴파일러에게 이 메서드가 부모 클래스의 메서드를 재정의한 것임을 알려줍니다.
    @Override
    public void eat(String food) {
        // "개는 [음식]을 단단한 이빨로 물어 먹습니다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("개는 %s 을 단단한 이빨로 물어 먹습니다.\n", food);
    }

    // 부모 클래스인 Animal의 추상 메서드 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "개는 잠을 잡니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("개는 잠을 잡니다.");
    }
}
