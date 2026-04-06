// Based on a tutorial by Bro Code
// Original video: https://youtu.be/rA7tfvpkw0I
// I do not claim ownership of the original code.
// You may notice some slight modifications, but the core logic remains largely the same as in the original tutorial.

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

// GameFrame handles the GUI and the core game logic for Tic-Tac-Toe.
// Implements ActionListener to detect when the grid buttons are clicked.

public class GameFrame implements ActionListener {

    // --- Core Variables & GUI Components ---
    Random random = new Random();       // Used to randomly decide who goes first
    JFrame frame = new JFrame();        // The main window
    JPanel titlePanel = new JPanel();   // Holds the text at the top
    JPanel buttonPanel = new JPanel();  // Holds the 3x3 grid of game buttons
    JLabel textfield = new JLabel();    // Displays whose turn it is or who won
    JButton[] buttons = new JButton[9]; // Array of 9 buttons for the Tic-Tac-Toe grid

    boolean player1_turn; // True if it's X's turn, False if it's O's turn

    // Constructor sets up the visual elements of the game
    GameFrame() {
        // 1. Setup the main window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 800);
        frame.getContentPane().setBackground(new Color(50, 50, 50));
        frame.setLayout(new BorderLayout()); // Allows us to pin the title to the top and fill the rest with the grid
        frame.setLocationRelativeTo(null); // Centers window on screen

        // 2. Setup the title text field
        textfield.setBackground(new Color(25, 25, 25));
        textfield.setForeground(new Color(10, 225, 100));
        textfield.setFont(new Font(null, Font.BOLD, 35));
        textfield.setHorizontalAlignment(JLabel.CENTER);
        textfield.setText("TicTacToe");
        textfield.setOpaque(true);

        // 3. Setup the top panel to hold the text field
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBounds(0, 0, 800, 100);
        titlePanel.add(textfield);

        // 4. Setup the grid panel for the buttons
        buttonPanel.setLayout(new GridLayout(3, 3)); // Creates a perfect 3x3 grid
        buttonPanel.setBackground(new Color(25, 25, 25));

        // 5. Initialize the 9 buttons, format them, and add them to the grid
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton();
            buttonPanel.add(buttons[i]);
            buttons[i].setFont(new Font(null, Font.BOLD, 120)); // Huge font for the X and O
            buttons[i].setFocusable(false); // Removes the annoying selection box around the text
            buttons[i].addActionListener(this); // Makes the button listen for clicks
            buttons[i].setEnabled(false); // Disable buttons temporarily until the game officially starts
        }

        // 6. Add panels to the frame and display it
        frame.add(titlePanel, BorderLayout.NORTH); // Pins title to the top
        frame.add(buttonPanel); // Fills the remaining space with the button grid
        frame.setVisible(true);

        // 7. Call the method to start the game
        firstTurn();
    }

    // --- Action Listener ---
    // This triggers every time one of the 9 grid buttons is clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        // Loop through all 9 buttons to find out which specific one was clicked
        for (int i = 0; i < 9; i++) {
            if (e.getSource() == buttons[i]) {
                
                // If it is Player 1's turn (X)
                if (player1_turn) {
                    // Check if the button is empty before allowing them to claim it
                    if (buttons[i].getText().equals("")) {
                        buttons[i].setForeground(Color.BLUE); // X is Blue
                        buttons[i].setText("X");
                        player1_turn = false; // Pass turn to Player 2
                        textfield.setText("O Turn");
                        check(); // Check if this move won the game
                    }
                } 
                // If it is Player 2's turn (O)
                else {
                    // Check if the button is empty
                    if (buttons[i].getText().equals("")) {
                        buttons[i].setForeground(Color.RED); // O is Red
                        buttons[i].setText("O");
                        player1_turn = true; // Pass turn to Player 1
                        textfield.setText("X Turn");
                        check(); // Check if this move won the game
                    }
                }
            }
        }
    }

    // Handles the brief intro delay and randomly picks who goes first
    public void firstTurn() {
        // Pause the program for 2 seconds so players can read the "TicTacToe" title
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Unlock all the buttons so players can click them
        for (int i = 0; i < 9; i++) {
            buttons[i].setEnabled(true);
        }

        // 50/50 chance to decide who starts
        if (random.nextInt(2) == 0) {
            player1_turn = true;
            textfield.setText("X Turn");
        } else {
            player1_turn = false;
            textfield.setText("O Turn");
        }
    }

    // Checks every possible winning combination (8 ways to win)
    public void check() {
        // --- Check X win conditions ---
        // Horizontal Wins
        if (buttons[0].getText().equals("X") && buttons[1].getText().equals("X") && buttons[2].getText().equals("X")) { xWins(0, 1, 2); }
        if (buttons[3].getText().equals("X") && buttons[4].getText().equals("X") && buttons[5].getText().equals("X")) { xWins(3, 4, 5); }
        if (buttons[6].getText().equals("X") && buttons[7].getText().equals("X") && buttons[8].getText().equals("X")) { xWins(6, 7, 8); }
        // Vertical Wins
        if (buttons[0].getText().equals("X") && buttons[3].getText().equals("X") && buttons[6].getText().equals("X")) { xWins(0, 3, 6); }
        if (buttons[1].getText().equals("X") && buttons[4].getText().equals("X") && buttons[7].getText().equals("X")) { xWins(1, 4, 7); }
        if (buttons[2].getText().equals("X") && buttons[5].getText().equals("X") && buttons[8].getText().equals("X")) { xWins(2, 5, 8); }
        // Diagonal Wins
        if (buttons[0].getText().equals("X") && buttons[4].getText().equals("X") && buttons[8].getText().equals("X")) { xWins(0, 4, 8); }
        if (buttons[2].getText().equals("X") && buttons[4].getText().equals("X") && buttons[6].getText().equals("X")) { xWins(2, 4, 6); }

        // --- Check O win conditions ---
        // Horizontal Wins
        if (buttons[0].getText().equals("O") && buttons[1].getText().equals("O") && buttons[2].getText().equals("O")) { oWins(0, 1, 2); }
        if (buttons[3].getText().equals("O") && buttons[4].getText().equals("O") && buttons[5].getText().equals("O")) { oWins(3, 4, 5); }
        if (buttons[6].getText().equals("O") && buttons[7].getText().equals("O") && buttons[8].getText().equals("O")) { oWins(6, 7, 8); }
        // Vertical Wins
        if (buttons[0].getText().equals("O") && buttons[3].getText().equals("O") && buttons[6].getText().equals("O")) { oWins(0, 3, 6); }
        if (buttons[1].getText().equals("O") && buttons[4].getText().equals("O") && buttons[7].getText().equals("O")) { oWins(1, 4, 7); }
        if (buttons[2].getText().equals("O") && buttons[5].getText().equals("O") && buttons[8].getText().equals("O")) { oWins(2, 5, 8); }
        // Diagonal Wins
        if (buttons[0].getText().equals("O") && buttons[4].getText().equals("O") && buttons[8].getText().equals("O")) { oWins(0, 4, 8); }
        if (buttons[2].getText().equals("O") && buttons[4].getText().equals("O") && buttons[6].getText().equals("O")) { oWins(2, 4, 6); }
    }

    // Handles the visual updates and locks the board when X wins
    public void xWins(int a, int b, int c) {
        // Highlight the winning combination in green
        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        // Lock all buttons so the game can't continue
        for (int i = 0; i < 9; i++) {
            buttons[i].setEnabled(false);
        }

        // Announce the winner
        textfield.setText("--- ( X Wins ) ---");
    }

    // Handles the visual updates and locks the board when O wins
    public void oWins(int a, int b, int c) {
        // Highlight the winning combination in green
        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        // Lock all buttons so the game can't continue
        for (int i = 0; i < 9; i++) {
            buttons[i].setEnabled(false);
        }

        // Announce the winner
        textfield.setText("--- ( O Wins ) ---");
    }
}