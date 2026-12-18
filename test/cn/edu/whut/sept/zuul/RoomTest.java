package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RoomTest
{
    private Room room;
    private Room northRoom;

    @BeforeEach
    void setUp()
    {
        room = new Room("a test room");
        northRoom = new Room("a north room");
    }

    @Test
    void testSetAndGetExit()
    {
        room.setExit("north", northRoom);
        assertSame(northRoom, room.getExit("north"));
        assertNull(room.getExit("south"));
    }

    @Test
    void testShortDescription()
    {
        assertEquals("a test room", room.getShortDescription());
    }

    @Test
    void testLongDescriptionWithoutItems()
    {
        room.setExit("north", northRoom);
        String description = room.getLongDescription();
        assertTrue(description.contains("You are a test room."));
        assertTrue(description.contains("Exits:"));
        assertTrue(description.contains("north"));
        assertTrue(description.contains("Items: none"));
    }

    @Test
    void testAddAndGetItem()
    {
        Item key = new Item("key", "a rusty key", 1);
        room.addItem(key);
        assertTrue(room.hasItem("key"));
        assertSame(key, room.getItem("key"));
        assertNull(room.getItem("coin"));
    }

    @Test
    void testRemoveItem()
    {
        Item key = new Item("key", "a rusty key", 1);
        room.addItem(key);
        assertSame(key, room.removeItem("key"));
        assertFalse(room.hasItem("key"));
        assertNull(room.removeItem("key"));
    }

    @Test
    void testGetItemsAndTotalWeight()
    {
        Item key = new Item("key", "a rusty key", 1);
        Item mug = new Item("mug", "a heavy beer mug", 3);
        room.addItem(key);
        room.addItem(mug);

        Collection<Item> items = room.getItems();
        assertEquals(2, items.size());
        assertEquals(4, room.getTotalWeight());
        assertTrue(room.getLongDescription().contains("key - a rusty key (weight 1)"));
        assertTrue(room.getLongDescription().contains("mug - a heavy beer mug (weight 3)"));
    }

    @Test
    void testAddItemWithSameNameReplacesOldOne()
    {
        Item oldKey = new Item("key", "an old key", 1);
        Item newKey = new Item("key", "a new key", 2);
        room.addItem(oldKey);
        room.addItem(newKey);

        assertSame(newKey, room.getItem("key"));
        assertEquals(1, room.getItems().size());
        assertEquals(2, room.getTotalWeight());
    }
}
