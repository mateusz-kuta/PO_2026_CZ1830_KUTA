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

    @Override
    protected Boundary getCurrentBounds() {
        Collection<WorldElement> elements = getElements();
        if (elements.isEmpty()) {
            return new Boundary(new Vector2d(0, 0), new Vector2d(0, 0));
        }
        Vector2d lowerLeft = new Vector2d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        Vector2d upperRight = new Vector2d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        for (WorldElement element : elements) {
            lowerLeft = lowerLeft.lowerLeft(element.getPosition());
            upperRight = upperRight.upperRight(element.getPosition());
        }
        return new Boundary(lowerLeft, upperRight);
    }

    @Override
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = super.getElements();
        elements.addAll(grasses.values());
        return elements;
    }
}
