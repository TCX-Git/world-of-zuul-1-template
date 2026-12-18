package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandWordsTest
{
    private CommandWords words;
    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp()
    {
        words = new CommandWords();
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void tearDown()
    {
        System.setOut(originalOut);
    }

    @Test
    void testIsCommand()
    {
        assertTrue(words.isCommand("go"));
        assertTrue(words.isCommand("back"));
        assertTrue(words.isCommand("look"));
        assertTrue(words.isCommand("take"));
        assertTrue(words.isCommand("drop"));
        assertTrue(words.isCommand("items"));
        assertTrue(words.isCommand("eat"));
        assertTrue(words.isCommand("quit"));
        assertTrue(words.isCommand("help"));
        assertFalse(words.isCommand("dance"));
        assertFalse(words.isCommand(null));
    }

    @Test
    void testCreateKnownCommands()
    {
        assertTrue(words.createCommand("go", "east") instanceof GoCommand);
        assertTrue(words.createCommand("back", null) instanceof BackCommand);
        assertTrue(words.createCommand("look", null) instanceof LookCommand);
        assertTrue(words.createCommand("take", "key") instanceof TakeCommand);
        assertTrue(words.createCommand("drop", "key") instanceof DropCommand);
        assertTrue(words.createCommand("items", null) instanceof ItemsCommand);
        assertTrue(words.createCommand("eat", "cookie") instanceof EatCommand);
        assertTrue(words.createCommand("quit", null) instanceof QuitCommand);
        assertTrue(words.createCommand("help", null) instanceof HelpCommand);
    }

    @Test
    void testCreateUnknownCommand()
    {
        assertTrue(words.createCommand("dance", null) instanceof UnknownCommand);
        assertTrue(words.createCommand(null, null) instanceof UnknownCommand);
    }

    @Test
    void testShowAll()
    {
        words.showAll();
        String printed = output.toString(StandardCharsets.UTF_8);
        assertTrue(printed.contains("go"));
        assertTrue(printed.contains("back"));
        assertTrue(printed.contains("look"));
        assertTrue(printed.contains("take"));
        assertTrue(printed.contains("drop"));
        assertTrue(printed.contains("items"));
        assertTrue(printed.contains("eat"));
        assertTrue(printed.contains("quit"));
        assertTrue(printed.contains("help"));
    }
}
