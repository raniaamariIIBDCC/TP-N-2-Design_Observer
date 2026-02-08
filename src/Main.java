import observable.ObservableImpl;
import observer.ObserverImpl1;
import observer.ObserverImpl2;

public class Main {
    public static void main(String[] args) {

        ObservableImpl observable = new ObservableImpl();
        ObserverImpl1 observer1 = new ObserverImpl1();
        ObserverImpl2 observer2 = new ObserverImpl2();


        System.out.println(observable.getEtat());
        observable.addObserver(observer1);
        observable.addObserver(observer2);

        observable.setEtat(12);
        System.out.println(observable.getEtat());
        System.out.println("----------------------------------");

        observable.setEtat(21);
        System.out.println(observable.getEtat());
        System.out.println("----------------------------------");

        observable.setEtat(50);
        System.out.println(observable.getEtat());

    }
}
