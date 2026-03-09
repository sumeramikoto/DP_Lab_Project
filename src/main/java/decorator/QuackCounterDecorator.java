package decorator;

import objects.ducks.quacking_ducks.QuackingDuck;
import observer.Observer;

public class QuackCounterDecorator extends QuackingDuck {
    private QuackingDuck quackingDuck;
    private static int quackCount = 0;

    public QuackCounterDecorator(QuackingDuck quackingDuck) {
        this.quackingDuck = quackingDuck;
    }

    @Override
    public void quack() {
        quackingDuck.quack();
        quackCount++;
    }

    public static int getQuackCount() {
        return quackCount;
    }

    @Override
    public void registerObserver(Observer observer) {
        quackingDuck.registerObserver(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        quackingDuck.removeObserver(observer);
    }

    @Override
    public void notifyObservers() {
        quackingDuck.notifyObservers();
    }
}
