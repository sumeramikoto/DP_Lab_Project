package factories;

import objects.ducks.DuckFlock;
import objects.ducks.quacking_ducks.QuackingDuckFlock;

public class FlockFactory {
    public static DuckFlock getRegularFlock() {
        return new DuckFlock();
    }

    public static QuackingDuckFlock getQuackingFlock() {
        return new QuackingDuckFlock();
    }
}
