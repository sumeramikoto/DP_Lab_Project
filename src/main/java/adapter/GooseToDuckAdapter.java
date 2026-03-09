package adapter;

import objects.ducks.Duck;
import objects.Goose;

public class GooseToDuckAdapter implements Duck {
    private Goose goose;

    public GooseToDuckAdapter(Goose goose) {
        this.goose = goose;
    }

    @Override
    public void makeSound() {
        goose.makeSound();
    }
}
