package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;

import java.util.List;
import java.util.ArrayList;

public class Simulation implements Runnable {
    private final List<Animal> animals;
    private final List<MoveDirection> directions;
    private final WorldMap map;

    public Simulation(List<Vector2d> positions, List<MoveDirection> directions, WorldMap map) {
        this.animals = new ArrayList<>();
        this.directions = directions;
        this.map = map;

        if (positions != null) {
            for (Vector2d position : positions) {
                Animal animal = new Animal(position);
                try {
                    this.map.place(animal);
                    this.animals.add(animal);
                } catch(IllegalArgumentException exception) {
                    System.out.println("Pominięto zwierzę: " + exception.getMessage());
                }
            }
        }
    }

    @Override
    public void run() {

        if (animals.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.directions.size(); i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
            int index = i % this.animals.size();
            Animal currentAnimal = this.animals.get(index);
            MoveDirection direction = this.directions.get(i);
            map.move(currentAnimal, direction);
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }
}
