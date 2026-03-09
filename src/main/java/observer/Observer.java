package observer;

import objects.ducks.quacking_ducks.QuackingDuck;

public interface Observer {
    public abstract void update(QuackingDuck quackingDuck);
}
