package org.wordle;

import javax.swing.*;
import java.awt.*;

public class WordleGUI extends JFrame
{
    static final String GREEN  = "#6aaa64"; // Bright green text
    static final String YELLOW = "#c9b458"; // Yellow text
    static final String GRAY   = "#787c7e"; // Dim gray text 

    private final WordleGame game;
    private final WordList wordList;
    private final JTextField inputField;
    private final JLabel[][] grid;
    private int currentRow = 0;

    public WordleGUI()
    {
        wordList = new WordList();
        game = new WordleGame(wordList.getRandomWord());

        setTitle("Wordle");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //Grid Panel
        JPanel  gridPanel= new JPanel(new GridLayout(6, 5, 5, 5));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        grid = new JLabel[6][5];

        Font tileFont = new Font("Arial", Font.BOLD, 24);

        for(int row = 0; row < 6; row++)
        {
            for(int col = 0; col < 5; col++)
            {
                JLabel tile = new JLabel("", SwingConstants.CENTER);
                tile.setOpaque(true);
                tile.setBackground(Color.LIGHT_GRAY);
                tile.setFont(tileFont);
                tile.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                grid[row][col] = tile;
                gridPanel.add(tile);
            }
        }

        //Input Panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        JButton guessButton = new JButton("Guess");

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(guessButton, BorderLayout.EAST);

        //Event Handeler
        guessButton.addActionListener(e -> handleGuess());

        inputField.addActionListener(e -> handleGuess());

        //Add To Frame
        add(gridPanel, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    //Game Logic
    private void handleGuess()
    {
        if(currentRow >= 6)
        {
            inputField.setEnabled(false);
            return;
        }

        String guess = inputField.getText().trim().toUpperCase();
        inputField.setText("");

        if(guess.length() != 5)
        {
            JOptionPane.showMessageDialog(this, "Guess must be 5 letters please.");
            return;
        }

        String[] result = game.checkGuess(guess);

        for(int i = 0; i < 5; i++)
        {
            JLabel tile = grid[currentRow][i];
            tile.setText(String.valueOf(guess.charAt(i)));

            switch(result[i])
            {
                case "G":
                    tile.setBackground(Color.decode(GREEN));
                    break;
                case "Y":
                    tile.setBackground(Color.decode(YELLOW));
                    break;
                default:
                    tile.setBackground(Color.decode(GRAY));
                    break;
            }
        }

        if(game.isCorrect(guess))
        {
            JOptionPane.showMessageDialog(this, 
                    "CORRECT, great job professor! Thank you for playing Gavin's Wordle game.");
            JOptionPane.showMessageDialog(this,
                    "You won in " + (currentRow + 1) + " guesses! Bye now!");
            inputField.setEnabled(false);
            return;
        }

        currentRow++;

        if(currentRow == 6)
        {
            JOptionPane.showMessageDialog(this, "Sorry professor, out of guesses. Please try again.");
            inputField.setEnabled(false);
        }
    }
}