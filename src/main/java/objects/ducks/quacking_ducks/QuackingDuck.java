package objects.ducks.quacking_ducks;

import objects.ducks.quacking_ducks.Quackable;
import objects.ducks.Duck;
import observer.Observer;

import java.util.ArrayList;
import java.util.List;

public abstract class QuackingDuck implements Duck, Quackable {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void makeSound() {
        quack();
    }

    @Override
    public void quack() {
        System.out.println("Quack");
        notifyObservers();
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
