// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// Animal 클래스와 그 자식 클래스들의 동작을 테스트하기 위한 클래스입니다.
public class AnimalTest {
    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 아래 코드는 주석 처리되어 있습니다.
        // 'Animal'은 추상 클래스이므로, 'new Animal()'과 같이 직접 객체(인스턴스)를 생성할 수 없습니다.
        // new Animal();

        // --- 다형성(Polymorphism)의 예시 ---
        // 자식 클래스(Bird)의 객체를 생성하여 부모 클래스(Animal) 타입의 변수에 할당합니다.
        // "새(Bird)는 동물(Animal)이다" 라는 관계가 성립하므로 이런 코드가 가능합니다.
        // animal2 변수는 Animal 타입이지만, 실제로는 Bird 객체를 가리키고 있습니다.
        Animal animal2 = new Bird();
        Animal animal3 = new Fish();
        Animal animal4 = new Person();
        Animal animal5 = new Dog();

        // 위에서 생성한 각 동물 객체들에게 먹이를 주는 'feed' 메서드를 호출합니다.
        // animal 변수가 주석처리 되어있으므로 이 라인도 주석처리 되어있습니다.
        // feed(animal, "빼빼로");
        feed(animal2, "벌레"); // Bird 객체에게 "벌레"를 먹이로 줍니다.
        feed(animal3, "오이"); // Fish 객체에게 "오이"를 먹이로 줍니다.
        feed(animal4, "김밥"); // Person 객체에게 "김밥"을 먹이로 줍니다.
        feed(animal5, "고기"); // Dog 객체에게 "고기"를 먹이로 줍니다.
    }

    // 동물에게 먹이를 주는 행위를 정의한 static 메서드입니다.
    // 매개변수로 Animal 타입의 변수를 받기 때문에, Animal을 상속받은 어떤 자식 객체든 전달받을 수 있습니다.
    public static void feed(Animal animal, String food) {
        // animal.eat(food)를 호출하면,
        // animal 변수의 타입이 Animal임에도 불구하고, 실제 전달된 객체(Bird, Fish 등)에
        // 재정의(Override)된 eat() 메서드가 호출됩니다. 이것이 다형성의 핵심입니다.
        animal.eat(food);
    }
}
