import javax.swing.*;
import java.awt.*;

public class TicTacToeFrame extends JFrame {

    private TicTacToeButton[][] boardButtons;
    private char[][] board;
    private char currentPlayer = 'X';
    private int moveCount = 0;

    public TicTacToeFrame() {

        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Game board data
        board = new char[3][3];
        boardButtons = new TicTacToeButton[3][3];

        // Center panel with 3x3 grid
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));

        ButtonListener listener = new ButtonListener();

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                boardButtons[r][c] = new TicTacToeButton(r, c);
                boardButtons[r][c].setFont(new Font("SansSerif", Font.BOLD, 48));
                boardButtons[r][c].addActionListener(listener);
                boardPanel.add(boardButtons[r][c]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // Quit button
        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 24));
        quitButton.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Window size
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screen = kit.getScreenSize();
        int width = (int)(screen.width * 0.5);
        int height = (int)(screen.height * 0.5);
        setSize(width, height);
        setLocationRelativeTo(null);

        setVisible(true);
    }

    private class ButtonListener implements java.awt.event.ActionListener {
        public void actionPerformed(java.awt.event.ActionEvent e) {

            TicTacToeButton btn = (TicTacToeButton) e.getSource();
            int r = btn.getRow();
            int c = btn.getCol();

            // Illegal move
            if (board[r][c] != '\0') {
                JOptionPane.showMessageDialog(null, "That square is already taken!");
                return;
            }

            // Make move
            board[r][c] = currentPlayer;
            btn.setText(String.valueOf(currentPlayer));
            moveCount++;

            // Check win (starting at move 5)
            if (moveCount >= 5 && checkWin(currentPlayer)) {
                JOptionPane.showMessageDialog(null, "Player " + currentPlayer + " wins!");
                askPlayAgain();
                return;
            }

            // Check tie (move 7+)
            if (moveCount >= 7 && checkTie()) {
                JOptionPane.showMessageDialog(null, "It's a tie!");
                askPlayAgain();
                return;
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private boolean checkWin(char p) {
        for (int r = 0; r < 3; r++) {
            if (board[r][0] == p && board[r][1] == p && board[r][2] == p) return true;
        }
        for (int c = 0; c < 3; c++) {
            if (board[0][c] == p && board[1][c] == p && board[2][c] == p) return true;
        }
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p) return true;
        if (board[0][2] == p && board[1][1] == p && board[2][0] == p) return true;

        return false;
    }

    private boolean checkTie() {
        return moveCount == 9;
    }

    private void askPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(
                null,
                "Play again?",
                "Tic Tac Toe",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            System.exit(0);
        }
    }

    private void resetGame() {
        currentPlayer = 'X';
        moveCount = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = '\0';
                boardButtons[r][c].setText("");
            }
        }
    }
}