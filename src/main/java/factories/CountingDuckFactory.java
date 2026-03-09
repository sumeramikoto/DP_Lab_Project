package factories;

import decorator.QuackCounterDecorator;
import objects.ducks.quacking_ducks.FemaleMallardDuck;
import objects.ducks.quacking_ducks.QuackingDuck;

public class CountingDuckFactory {
    public static QuackingDuck getFemaleMallardDuck() {
        return new QuackCounterDecorator(new FemaleMallardDuck());
    }
}
