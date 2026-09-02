import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe {
    int boardWidth = 600;
    int boardHeight = 650; // 50px allocation for the top text panel

    JFrame frame = new JFrame("Tic-Tac-Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel(); // Panel specifically for the 3x3 grid


    JButton [][] board = new JButton[3][3];
    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX;

    Boolean gameOver = false;
    int turns = 0;

    TicTacToe() {
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // Keep frame on BorderLayout

        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic Tac Toe");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        // Apply GridLayout to boardPanel instead of frame
        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel, BorderLayout.CENTER);


        for (int row = 0; row < 3; row++)
        {
            for (int c =0; c < 3; c++)
            {
                JButton tile = new JButton();
                board[row][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 50));
                tile.setFocusable(false);

                tile.addActionListener(new ActionListener()
                {
                    public void actionPerformed(ActionEvent e)
                    {
                        if(gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if(tile.getText().equals(""))
                        {
                            tile.setText(currentPlayer);
                            turns++;
                            checkWinner();
                            if(!gameOver) {
                                currentPlayer = currentPlayer == playerX ? playerO : playerX;
                                textLabel.setText(currentPlayer + "'s Turn");
                            }
                        }

                    }
                });
            }
        }

        frame.setVisible(true); // Call setVisible at the end of constructor
    }
    void  checkWinner()
    {
        //left to right
        for (int r = 0; r<3; r++){
            if(board[r][0].getText().equals("")) continue;

            if(board[r][0].getText() == board[r][1].getText() && board[r][1].getText() == board[r][2].getText())
            {
                for (int i = 0; i<3; i++){
                    setWinner(board[r][i]);
                }
                gameOver = true;
                return;
            }

        }
        //up down
        for (int c = 0; c<3; c++){
            if(board[0][c].getText().equals("")) continue;

            if(board[0][c].getText() == board[1][c].getText() && board[1][c].getText() == board[2][c].getText()){
                for (int i = 0; i<3; i++){
                    setWinner(board[i][c]);
                }
                gameOver = true;
                return;
            }
        }
        //diagonally (top left to bottom right)
        if (board[0][0].getText() == board[1][1].getText() && board[1][1].getText() == board[2][2].getText() && board[0][0].getText() != "")
        {
            for (int i = 0; i<3; i++){
                setWinner(board[i][i]);
            }
            gameOver = true;
            return;
        }
        // anti-diagonally (top right to bottom left)
        if (board[0][2].getText() == board[1][1].getText() && board[1][1].getText() == board[2][0].getText() && board[0][2].getText() != "")
        {
            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            gameOver = true;
            return;
        }
        if (turns == 9){
            for (int r =0; r<3; r++){
                for (int c =0; c<3; c++){
                    setTie(board[r][c]);
                }
            }
            gameOver = true;
        }
    }
    void setWinner(JButton tile){
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textLabel.setText(currentPlayer + " is the winner!");
    }
    void setTie(JButton tile){
        tile.setForeground(Color.orange);
        tile.setBackground(Color.gray);
        textLabel.setText("TIE!");
    }
}