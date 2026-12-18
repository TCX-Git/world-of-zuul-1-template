package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParserTest
{
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreStreams()
    {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    private Command parse(String input)
    {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(new ByteArrayOutputStream()));
        Parser parser = new Parser();
        return parser.getCommand();
    }

    @Test
    void testParseGoCommandWithDirection()
    {
        Command command = parse("go east\n");
        assertTrue(command instanceof GoCommand);
        assertTrue(command.hasSecondWord());
        assertEquals("east", command.getSecondWord());
    }

    @Test
    void testParseCommandWithoutSecondWord()
    {
        Command command = parse("help\n");
        assertTrue(command instanceof HelpCommand);
        assertFalse(command.hasSecondWord());
    }

    @Test
    void testParseUnknownCommand()
    {
        Command command = parse("dance\n");
        assertTrue(command instanceof UnknownCommand);
    }

    @Test
    void testParseEmptyLine()
    {
        Command command = parse("\n");
        assertTrue(command instanceof UnknownCommand);
    }

    @Test
    void testParseIgnoresExtraWords()
    {
        Command command = parse("go east now\n");
        assertTrue(command instanceof GoCommand);
        assertEquals("east", command.getSecondWord());
    }
}
