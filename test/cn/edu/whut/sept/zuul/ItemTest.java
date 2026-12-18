package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemTest
{
    @Test
    void testGetName()
    {
        Item item = new Item("key", "a rusty key", 1);
        assertEquals("key", item.getName());
    }

    @Test
    void testGetDescription()
    {
        Item item = new Item("key", "a rusty key", 1);
        assertEquals("a rusty key", item.getDescription());
    }

    @Test
    void testGetWeight()
    {
        Item item = new Item("key", "a rusty key", 2);
        assertEquals(2, item.getWeight());
    }

    @Test
    void testToString()
    {
        Item item = new Item("key", "a rusty key", 1);
        assertEquals("key - a rusty key (weight 1)", item.toString());
    }
}
