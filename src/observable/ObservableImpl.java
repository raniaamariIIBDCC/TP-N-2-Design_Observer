package observable;

import observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements Observable {


    private int etat;
    List<Observer> observers = new ArrayList<Observer>();

    public ObservableImpl() {
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(etat);
        }
    }

    public int getEtat() {
        return etat;
    }

    public void setEtat(int etat) {
        this.etat = etat;
        notifyObservers();
    }
}
