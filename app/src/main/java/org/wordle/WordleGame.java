package org.wordle;

public class WordleGame 
{
    private final String answer;
    
    public WordleGame(String answer)
    {
        this.answer = answer.toUpperCase();
    }

    /**
     * Returns an array of 5 strings:
     * "G" = Correct letter and spot (Green)
     * "Y" = Correct letter, wrong spot (Yellow)
     * "B" = Incorrect letter (Gray)
     */

    public String[] checkGuess(String guess)
    {
        guess = guess.toUpperCase();
        String[] result = new String[5];

        for(int i = 0; i < 5; i++)
        {
            char g = guess.charAt(i);
            char a = answer.charAt(i);

            if(g == a)
            {
                result[i] = "G"; // Marks correct position
            }
            else if(answer.indexOf(g) != -1)
            {
                result[i] = "Y"; // Marks wrong position, but correct letter
            }
            else
            {
                result[i] = "B"; //Not a letter in this word
            }
        }

        return result;
    }

    // True if the guess exactly matches the answer
    public boolean isCorrect(String guess)
    {
        return guess.equalsIgnoreCase(answer);
    }
}
