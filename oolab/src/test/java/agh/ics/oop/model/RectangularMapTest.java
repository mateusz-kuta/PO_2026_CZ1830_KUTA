package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

class RectangularMapTest {

    @Test
    void shouldCorrectlyDetectBoundsInCanMoveTo() {
        // given
        WorldMap map = new RectangularMap(5, 5);

        // when & then
        assertTrue(map.canMoveTo(new Vector2d(0, 0)));
        assertTrue(map.canMoveTo(new Vector2d(4, 4)));
        assertTrue(map.canMoveTo(new Vector2d(2, 2)));

        assertFalse(map.canMoveTo(new Vector2d(-1, 0)));
        assertFalse(map.canMoveTo(new Vector2d(0, -1)));
        assertFalse(map.canMoveTo(new Vector2d(5, 4)));
        assertFalse(map.canMoveTo(new Vector2d(4, 5)));
    }

    @Test
    void shouldPlaceAnimalOnEmptyPositionWithinBounds() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        // when
        boolean placed = map.place(animal);
        // then
        assertTrue(placed);
        assertTrue(map.isOccupied(new Vector2d(2, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    void shouldNotPlaceAnimalOutsideBounds() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(5, 5));
        // when
        boolean placed = map.place(animal);
        // then
        assertFalse(placed);
        assertFalse(map.isOccupied(new Vector2d(5, 5)));
        assertNull(map.objectAt(new Vector2d(5, 5)));
    }

    @Test
    void shouldNotPlaceSecondAnimalOnOccupiedPosition() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal firstAnimal = new Animal(new Vector2d(2, 2));
        Animal secondAnimal = new Animal(new Vector2d(2, 2));
        // when
        boolean firstPlaced = map.place(firstAnimal);
        boolean secondPlaced = map.place(secondAnimal);
        // then
        assertTrue(firstPlaced);
        assertFalse(secondPlaced);
        assertEquals(firstAnimal, map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    void shouldMoveAnimalAndUpdatePositionInMap() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);
        // when
        map.move(animal, MoveDirection.FORWARD);
        // then
        assertTrue(animal.isAt(new Vector2d(2, 3)));
        assertTrue(map.isOccupied(new Vector2d(2, 3)));
        assertFalse(map.isOccupied(new Vector2d(2, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 3)));
        assertNull(map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    void shouldNotMoveAnimalIntoOccupiedPosition() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal blockingAnimal = new Animal(new Vector2d(2, 3));
        Animal movingAnimal = new Animal(new Vector2d(2, 2));
        map.place(blockingAnimal);
        map.place(movingAnimal);
        // when
        map.move(movingAnimal, MoveDirection.FORWARD);
        // then
        assertTrue(movingAnimal.isAt(new Vector2d(2, 2)));
        assertEquals(movingAnimal, map.objectAt(new Vector2d(2, 2)));
        assertEquals(blockingAnimal, map.objectAt(new Vector2d(2, 3)));
    }

    @Test
    void shouldNotMoveAnimalOutsideBounds() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 4));
        map.place(animal);
        // when
        map.move(animal, MoveDirection.FORWARD);
        // then
        assertTrue(animal.isAt(new Vector2d(2, 4)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 4)));
    }

    @Test
    void shouldCorrectlyRotateAnimalOnMapWithoutChangingPosition() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);
        // when
        map.move(animal, MoveDirection.RIGHT);
        // then
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals(MapDirection.EAST, animal.getOrientation());
        assertEquals(animal, map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    void shouldReturnCorrectOccupancyState() {
        // given
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 1));
        // when
        map.place(animal);
        // then
        assertTrue(map.isOccupied(new Vector2d(1, 1)));
        assertFalse(map.isOccupied(new Vector2d(3, 3)));
        assertNull(map.objectAt(new Vector2d(3, 3)));
    }
}