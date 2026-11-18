package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GrassFieldTest {

    @Test
    void shouldAllowMovingToUnboundedPositionsAndBlockOccupiedByAnimal() {
        // given
        WorldMap map = new GrassField(10);
        Animal blockingAnimal = new Animal(new Vector2d(2, 2));
        map.place(blockingAnimal);
        // when & then
        assertTrue(map.canMoveTo(new Vector2d(-100, -100)));
        assertTrue(map.canMoveTo(new Vector2d(1000, 1000)));
        assertFalse(map.canMoveTo(new Vector2d(2, 2)));
    }

    @Test
    void shouldPlaceAnimalOnAnyFreePosition() {
        // given
        WorldMap map = new GrassField(5);
        Animal animal = new Animal(new Vector2d(-5, -10));
        // when
        boolean placed = map.place(animal);
        // then
        assertTrue(placed);
        assertTrue(map.isOccupied(new Vector2d(-5, -10)));
        assertEquals(animal, map.objectAt(new Vector2d(-5, -10)));
    }

    @Test
    void shouldNotPlaceSecondAnimalOnOccupiedPosition() {
        // given
        WorldMap map = new GrassField(5);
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
        WorldMap map = new GrassField(0);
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
        WorldMap map = new GrassField(5);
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
}