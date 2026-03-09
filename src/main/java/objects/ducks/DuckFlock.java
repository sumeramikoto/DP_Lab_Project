package objects.ducks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DuckFlock implements Duck {
    private List<Duck> ducks = new ArrayList<>();

    public void add(Duck duck) {
        ducks.add(duck);
    }

    public void remove(Duck duck) {
        ducks.remove(duck);
    }

    @Override
    public void makeSound() {
        Iterator<Duck> iterator = ducks.iterator();
        while (iterator.hasNext()) {
            Duck duck = iterator.next();
            duck.makeSound();
        }
    }
}
