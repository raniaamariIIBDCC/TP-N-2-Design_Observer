package observer;

import observable.Observable;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(int etat) {
        System.out.println("**********************observerImpl1 *****************");
        double tendency = Math.sqrt(etat) * Math.cos(etat);
        System.out.println("New state: " + etat);
    }
}
