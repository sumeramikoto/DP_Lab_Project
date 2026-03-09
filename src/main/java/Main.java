import decorator.QuackCounterDecorator;
import factories.CountingDuckFactory;
import factories.DuckFactory;
import factories.FlockFactory;
import factories.ObserverFactory;
import objects.ducks.Duck;
import objects.ducks.DuckFlock;
import objects.ducks.quacking_ducks.QuackingDuck;
import objects.ducks.quacking_ducks.QuackingDuckFlock;
import observer.QuackObserver;

public class Main {
    public static void main(String[] args) {
        Duck maleMallard = DuckFactory.getMaleMallardDuck();
        Duck femaleMallard = DuckFactory.getFemaleMallardDuck();

        System.out.println("Male Duck Sound");
        maleMallard.makeSound();

        System.out.println("Female Duck Sound");
        femaleMallard.makeSound();

        System.out.println();

        Duck male1 = DuckFactory.getMaleMallardDuck();
        Duck male2 = DuckFactory.getMaleMallardDuck();
        Duck male3 = DuckFactory.getMaleMallardDuck();

        QuackingDuck female1 = CountingDuckFactory.getFemaleMallardDuck();
        QuackingDuck female2 = CountingDuckFactory.getFemaleMallardDuck();
        QuackingDuck female3 = CountingDuckFactory.getFemaleMallardDuck();

        DuckFlock wholeFlock = FlockFactory.getRegularFlock();
        wholeFlock.add(male1);
        wholeFlock.add(male2);
        wholeFlock.add(male3);
        wholeFlock.add(female1);
        wholeFlock.add(female2);
        wholeFlock.add(female3);

        System.out.println("Sound of the whole flock");
        wholeFlock.makeSound();
        System.out.println();

        QuackingDuckFlock quackingDuckFlock = FlockFactory.getQuackingFlock();
        quackingDuckFlock.add(female1);
        quackingDuckFlock.add(female2);
        quackingDuckFlock.add(female3);
        System.out.println("Quacks of the quacking flock");
        quackingDuckFlock.quack();
        System.out.println();

        System.out.println("Observer");
        QuackObserver observer = ObserverFactory.getQuackObserver();
        quackingDuckFlock.registerObserver(observer);
        quackingDuckFlock.quack();
        System.out.println();

        System.out.println("Total quacks: " + QuackCounterDecorator.getQuackCount());
    }
}
