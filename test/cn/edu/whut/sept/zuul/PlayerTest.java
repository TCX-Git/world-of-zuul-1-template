package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerTest
{
    private Player player;
    private Room startRoom;
    private Room lab;

    @BeforeEach
    void setUp()
    {
        startRoom = new Room("start room");
        lab = new Room("computing lab");
        startRoom.setExit("south", lab);
        player = new Player("Tester", startRoom, 5);
    }

    @Test
    void testInitialState()
    {
        assertEquals("Tester", player.getName());
        assertSame(startRoom, player.getCurrentRoom());
        assertEquals(0, player.getTotalWeight());
        assertEquals(5, player.getMaxWeight());
        assertTrue(player.getInventory().isEmpty());
    }

    @Test
    void testMoveToAndGoBack()
    {
        player.moveTo(lab);
        assertSame(lab, player.getCurrentRoom());

        assertSame(startRoom, player.goBack());
        assertSame(startRoom, player.getCurrentRoom());
        assertNull(player.goBack());
    }

    @Test
    void testAddAndRemoveItem()
    {
        Item key = new Item("key", "a key", 1);
        player.addItem(key);

        assertTrue(player.hasItem("key"));
        assertSame(key, player.getItem("key"));
        assertEquals(1, player.getInventory().size());

        assertSame(key, player.removeItem("key"));
        assertFalse(player.hasItem("key"));
        assertNull(player.removeItem("key"));
    }

    @Test
    void testTotalWeightAndCanCarry()
    {
        Item script = new Item("script", "a worn script", 2);
        Item mug = new Item("mug", "a heavy mug", 3);
        Item key = new Item("key", "a rusty key", 1);

        assertTrue(player.canCarry(script));
        player.addItem(script);
        player.addItem(mug);
        assertEquals(5, player.getTotalWeight());
        assertFalse(player.canCarry(key));

        player.removeItem("mug");
        assertTrue(player.canCarry(key));
    }

    @Test
    void testIncreaseMaxWeight()
    {
        player.increaseMaxWeight(5);
        assertEquals(10, player.getMaxWeight());
        assertTrue(player.canCarry(new Item("crate", "a heavy crate", 8)));
    }
}
