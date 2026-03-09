package factories;

import observer.QuackObserver;

public class ObserverFactory {
    public static QuackObserver getQuackObserver() {
        return new QuackObserver();
    }
}
