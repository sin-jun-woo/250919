// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'ReviewerRole'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '리뷰어'가 수행할 수 있는 기능(역할)을 정의합니다.
public interface ReviewerRole {

    // '리뷰를 작성한다'는 행위를 정의하는 default 메서드입니다.
    // 'default' 키워드를 사용하면 인터페이스 내에 실제 동작하는 코드를 작성할 수 있습니다.
    // 이 인터페이스를 구현(implements)하는 클래스는 이 메서드를 재정의(Override)하지 않고 바로 사용할 수 있습니다.
    default void writeReview() {
        System.out.println("ReviewRole을 맡아서 리뷰 작성할 수 있습니다.");
    }

    // '평점을 부여한다'는 행위를 정의하는 default 메서드입니다.
    // 'writeReview'와 마찬가지로, 이 인터페이스를 구현하는 클래스에 기본 기능을 제공합니다.
    default void giveRating(){
        System.out.println("ReviewRole을 맡아서 점수 평가할 수 있습니다.");
    }
}
