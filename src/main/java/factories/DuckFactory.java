package factories;

import objects.ducks.Duck;
import objects.ducks.MaleMallardDuck;
import objects.ducks.quacking_ducks.FemaleMallardDuck;
import objects.ducks.quacking_ducks.QuackingDuck;

public class DuckFactory {
    public static Duck getMaleMallardDuck() {
        return new MaleMallardDuck();
    }

    public static QuackingDuck getFemaleMallardDuck() {
        return new FemaleMallardDuck();
    }
}
