package objects.ducks.quacking_ducks;

import observer.Observer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class QuackingDuckFlock implements Quackable {
    private List<QuackingDuck> quackingDucks = new ArrayList<>();

    public void add(QuackingDuck quackingDuck) {
        quackingDucks.add(quackingDuck);
    }

    public void remove(QuackingDuck quackingDuck) {
        quackingDucks.remove(quackingDuck);
    }

    @Override
    public void quack() {
        Iterator<QuackingDuck> iterator = quackingDucks.iterator();
        while (iterator.hasNext()) {
            QuackingDuck quackingDuck = iterator.next();
            quackingDuck.quack();
        }
    }

    public void registerObserver(Observer observer) {
        Iterator<QuackingDuck> iterator = quackingDucks.iterator();
        while (iterator.hasNext()) {
            QuackingDuck quackingDuck = iterator.next();
            quackingDuck.registerObserver(observer);
        }
    }

    public void removeObserver(Observer observer) {
        Iterator<QuackingDuck> iterator = quackingDucks.iterator();
        while (iterator.hasNext()) {
            QuackingDuck quackingDuck = iterator.next();
            quackingDuck.removeObserver(observer);
        }
    }

    public void notifyObservers() {
        Iterator<QuackingDuck> iterator = quackingDucks.iterator();
        while (iterator.hasNext()) {
            QuackingDuck quackingDuck = iterator.next();
            quackingDuck.notifyObservers();
        }
    }


}
