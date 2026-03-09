package observer;

import objects.ducks.quacking_ducks.QuackingDuck;

public class QuackObserver implements Observer {
    @Override
    public void update(QuackingDuck quackingDuck) {
        System.out.println("QuackObserver: " + quackingDuck.getClass().getSimpleName() + " just quacked.");
    }
}
