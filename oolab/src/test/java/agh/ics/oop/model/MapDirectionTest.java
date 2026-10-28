package agh.ics.oop.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MapDirectionTest {

    @Test
    void shouldNextNorthBeEast() {
        // given
        MapDirection direction = MapDirection.NORTH;
        // when
        MapDirection result = direction.next();
        // then
        assertEquals(MapDirection.EAST, result);
    }

    @Test
    void shouldNextEastBeSouth() {
        // given
        MapDirection direction = MapDirection.EAST;
        // when
        MapDirection result = direction.next();
        // then
        assertEquals(MapDirection.SOUTH, result);
    }

    @Test
    void shouldNextSouthBeWest() {
        // given
        MapDirection direction = MapDirection.SOUTH;
        // when
        MapDirection result = direction.next();
        // then
        assertEquals(MapDirection.WEST, result);
    }

    @Test
    void shouldNextWestBeNorth() {
        // given
        MapDirection direction = MapDirection.WEST;
        // when
        MapDirection result = direction.next();
        // then
        assertEquals(MapDirection.NORTH, result);
    }

    @Test
    void shouldPreviousNorthBeWest() {
        // given
        MapDirection direction = MapDirection.NORTH;
        // when
        MapDirection result = direction.previous();
        // then
        assertEquals(MapDirection.WEST, result);
    }

    @Test
    void shouldPreviousWestBeSouth() {
        // given
        MapDirection direction = MapDirection.WEST;
        // when
        MapDirection result = direction.previous();
        // then
        assertEquals(MapDirection.SOUTH, result);
    }

    @Test
    void shouldPreviousSouthBeEast() {
        // given
        MapDirection direction = MapDirection.SOUTH;
        // when
        MapDirection result = direction.previous();
        // then
        assertEquals(MapDirection.EAST, result);
    }

    @Test
    void shouldPreviousEastBeNorth() {
        // given
        MapDirection direction = MapDirection.EAST;
        // when
        MapDirection result = direction.previous();
        // then
        assertEquals(MapDirection.NORTH, result);
    }
}
