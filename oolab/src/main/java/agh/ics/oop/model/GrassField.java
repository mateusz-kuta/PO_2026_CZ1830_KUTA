package agh.ics.oop.model;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class GrassField extends AbstractWorldMap {
    private final Map<Vector2d, Grass> grasses = new HashMap<>();

    public GrassField(int grassCount) {
        int maxCoordinates = (int) Math.sqrt(grassCount * 10);
        Random random = new Random();

        while (grasses.size() < grassCount) {
            int x = random.nextInt(maxCoordinates + 1);
            int y = random.nextInt(maxCoordinates + 1);
            Vector2d pos = new Vector2d(x, y);

            if (!grasses.containsKey(pos)) {
                grasses.put(pos, new Grass(pos));
            }
        }
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        WorldElement animal = super.objectAt(position);
        if (animal != null) {
            return animal;
        }
        return grasses.get(position);
    }

    public String toString() {
        Vector2d lowerLeft = new Vector2d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        Vector2d upperRight = new Vector2d(Integer.MIN_VALUE, Integer.MIN_VALUE);

        for (Vector2d pos : animals.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(pos);
            upperRight = upperRight.upperRight(pos);
        }
        for (Vector2d pos : grasses.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(pos);
            upperRight = upperRight.upperRight(pos);
        }

        if (animals.isEmpty() && grasses.isEmpty()) {
            return visualizer.draw(new Vector2d(0, 0), new Vector2d(0, 0));
        }

        return visualizer.draw(lowerLeft, upperRight);
    }

    @Override
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = super.getElements();
        elements.addAll(grasses.values());
        return elements;
    }
}
