package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandTest
{
    private Game game;
    private Player player;
    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp()
    {
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
        game = new Game();
        player = game.getPlayer();
    }

    @AfterEach
    void tearDown()
    {
        System.setOut(originalOut);
    }

    private String run(Command command)
    {
        output.reset();
        command.execute(game);
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testInitialPlayerState()
    {
        assertNotNull(player);
        assertEquals("outside the main entrance of the university",
                player.getCurrentRoom().getShortDescription());
        assertEquals(5, player.getMaxWeight());
        assertEquals(0, player.getTotalWeight());
    }

    @Test
    void testGoCommandMovesPlayer()
    {
        String printed = run(new GoCommand("east"));
        assertEquals("in a lecture theater", player.getCurrentRoom().getShortDescription());
        assertTrue(printed.contains("You are in a lecture theater."));
    }

    @Test
    void testGoCommandWithoutDirection()
    {
        String printed = run(new GoCommand(null));
        assertEquals("Go where?", printed.trim());
        assertEquals("outside the main entrance of the university",
                player.getCurrentRoom().getShortDescription());
    }

    @Test
    void testGoCommandWithInvalidExit()
    {
        String printed = run(new GoCommand("north"));
        assertEquals("There is no door!", printed.trim());
        assertEquals("outside the main entrance of the university",
                player.getCurrentRoom().getShortDescription());
    }

    @Test
    void testBackCommand()
    {
        run(new GoCommand("east"));
        String printed = run(new BackCommand(null));
        assertEquals("outside the main entrance of the university",
                player.getCurrentRoom().getShortDescription());
        assertTrue(printed.contains("You are outside the main entrance of the university."));

        printed = run(new BackCommand(null));
        assertEquals("You are at the start. You can't go back.", printed.trim());
    }

    @Test
    void testLookCommand()
    {
        String printed = run(new LookCommand(null));
        assertTrue(printed.contains("You are outside the main entrance of the university."));
        assertTrue(printed.contains("Exits:"));
        assertTrue(printed.contains("Items:"));
    }

    @Test
    void testTakeAndDropScript()
    {
        run(new GoCommand("east"));
        String printed = run(new TakeCommand("script"));
        assertEquals("You took script.", printed.trim());
        assertTrue(player.hasItem("script"));
        assertEquals(2, player.getTotalWeight());

        run(new GoCommand("west"));
        printed = run(new DropCommand("script"));
        assertEquals("You dropped script.", printed.trim());
        assertFalse(player.hasItem("script"));
        assertTrue(player.getCurrentRoom().hasItem("script"));
    }

    @Test
    void testTakeCommandErrors()
    {
        String printed = run(new TakeCommand(null));
        assertEquals("Take what?", printed.trim());

        printed = run(new TakeCommand("script"));
        assertEquals("There is no script here.", printed.trim());

        run(new GoCommand("east"));
        run(new TakeCommand("script"));
        run(new GoCommand("west"));
        run(new GoCommand("west"));
        run(new TakeCommand("mug"));
        assertEquals(5, player.getTotalWeight());

        run(new GoCommand("east"));
        run(new GoCommand("south"));
        printed = run(new TakeCommand("key"));
        assertEquals("You cannot carry key: it is too heavy.", printed.trim());
        assertFalse(player.hasItem("key"));
    }

    @Test
    void testDropCommandErrorsAndDropAll()
    {
        String printed = run(new DropCommand(null));
        assertEquals("Drop what?", printed.trim());

        printed = run(new DropCommand("script"));
        assertEquals("You are not carrying script.", printed.trim());

        printed = run(new DropCommand("all"));
        assertEquals("You are not carrying anything.", printed.trim());

        run(new GoCommand("east"));
        run(new TakeCommand("script"));
        printed = run(new DropCommand("all"));
        assertEquals("You dropped all your items.", printed.trim());
        assertEquals(0, player.getTotalWeight());
        assertFalse(player.hasItem("script"));
        assertTrue(player.getCurrentRoom().hasItem("script"));
    }

    @Test
    void testItemsCommand()
    {
        run(new GoCommand("east"));
        run(new TakeCommand("script"));
        String printed = run(new ItemsCommand(null));
        assertTrue(printed.contains("Items in this room:"));
        assertTrue(printed.contains("Items you are carrying:"));
        assertTrue(printed.contains("script - a worn theater script (weight 2)"));
        assertTrue(printed.contains("Total weight carried: 2 / 5"));
    }

    @Test
    void testEatCommandErrors()
    {
        String printed = run(new EatCommand(null));
        assertEquals("Eat what?", printed.trim());

        printed = run(new EatCommand("script"));
        assertEquals("You can't eat script.", printed.trim());

        printed = run(new EatCommand("cookie"));
        assertEquals("You don't have cookie.", printed.trim());
    }

    @Test
    void testEatCookieIncreasesMaxWeight()
    {
        player.addItem(new Item("cookie", "a magic cookie", 1));
        String printed = run(new EatCommand("cookie"));
        assertTrue(printed.contains("Your carrying capacity is now 10."));
        assertEquals(10, player.getMaxWeight());
        assertFalse(player.hasItem("cookie"));
    }

    @Test
    void testQuitCommand()
    {
        assertFalse(new QuitCommand(null).execute(game));
        output.reset();
        assertTrue(new QuitCommand("now").execute(game));
        assertEquals("Quit what?", output.toString(StandardCharsets.UTF_8).trim());
    }

    @Test
    void testHelpCommand()
    {
        String printed = run(new HelpCommand(null));
        assertTrue(printed.contains("Your command words are:"));
        assertTrue(printed.contains("go"));
        assertTrue(printed.contains("back"));
        assertTrue(printed.contains("look"));
        assertTrue(printed.contains("take"));
        assertTrue(printed.contains("drop"));
        assertTrue(printed.contains("items"));
        assertTrue(printed.contains("eat"));
    }

    @Test
    void testUnknownCommand()
    {
        String printed = run(new UnknownCommand(null));
        assertEquals("I don't know what you mean...", printed.trim());
    }
}
