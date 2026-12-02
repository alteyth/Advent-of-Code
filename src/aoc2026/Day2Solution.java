package aoc2026;

import common.LoopingIterator;
import common.Solution;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.Iterator;
import java.util.List;

public class Day2Solution implements Solution {

    public final List<Character> pattern = List.of('r', 'o', 'y', 'g', 'b', 'v');

    @Override
    public Object part1(List<String> dataset) {
        String programString = String.join("", dataset);
        Iterator<Character> patternIterator = new LoopingIterator<>(pattern);
        CharacterIterator programIterator = new StringCharacterIterator(programString);
        char waypoint;
        patternIterator.next();
        char currentInstruction;
        int steps = 0;

        while (programIterator.current() != CharacterIterator.DONE) {
            currentInstruction = programIterator.current();
            do{
                waypoint = patternIterator.next();
                steps++;
            }
            while(currentInstruction != waypoint );
            programIterator.next();
        }

        return steps;
    }

    @Override
    public Object part2(List<String> dataset) {

        return null;
    }
}
