package org.wordle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WordList 
{
    private final List<String> words = new ArrayList<>();
    
    public WordList()
    {
        loadWords();
    }

    private void loadWords()
    {
        try(BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/wordlist.txt"))
        )) {
            String line;
            while ((line = reader.readLine()) != null) 
            {
                line = line.trim();
                if(line.length() == 5)
                {
                    words.add(line.toUpperCase());
                }
            }
        } catch(IOException | NullPointerException e) {
            throw new RuntimeException("Could not load word list", e);
        }
    }

    public String getRandomWord()
    {
        Random rand = new Random();
        return words.get(rand.nextInt(words.size()));
    }

    public boolean contains(String word)
    {
        return words.contains(word.toUpperCase());
    }
}
