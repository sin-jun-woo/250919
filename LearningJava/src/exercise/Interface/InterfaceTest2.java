// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 프로그램의 실행을 담당하는 'InterfaceTest2' 클래스입니다.
public class InterfaceTest2 {
    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // --- Drone과 Airplane 객체 생성 및 사용 ---

        // Drone 객체를 생성하고, Flyable(날 수 있는) 인터페이스 타입의 변수 'drone'에 할당합니다.
        // 이는 Drone 객체를 '날 수 있는 존재'라는 관점에서 바라보겠다는 의미입니다. (다형성)
        // 따라서 'drone' 변수로는 Flyable 인터페이스에 정의된 메서드(예: fly())만 호출할 수 있습니다.
        Flyable drone = new Drone();
        // Airplane 객체를 생성하고, 마찬가지로 Flyable 인터페이스 타입의 변수 'airplane'에 할당합니다.
        Flyable airplane = new Airplane("AB1233");

        // drone 객체의 fly() 메서드를 호출합니다.
        // Drone 클래스는 fly()를 재정의하지 않았으므로, Flyable 인터페이스의 default 메서드가 호출됩니다.
        drone.fly();
        // airplane 객체의 fly() 메서드를 호출합니다.
        // Airplane 클래스는 fly()를 재정의했으므로, Airplane 클래스에 구현된 메서드가 호출됩니다.
        airplane.fly();

        // --- 다운캐스팅(Downcasting) ---
        // 'drone' 변수가 참조하는 실제 객체가 'Drone' 클래스의 인스턴스인지 확인합니다.
        // 이 검사는 ClassCastException(잘못된 형변환 예외)을 방지하기 위한 안전장치입니다.
        if( drone instanceof Drone){
            // 확인이 되었으므로, Flyable 타입의 'drone' 변수를 원래의 Drone 타입으로 강제 형변환합니다.
            // 이를 '다운캐스팅'이라고 합니다.
            Drone drone2 = (Drone) drone;
            // 이제 'drone2' 변수로는 Drone 클래스에만 정의된 고유 메서드(예: takePicture())를 호출할 수 있습니다.
            drone2.takePicture();
        }
    }
}
