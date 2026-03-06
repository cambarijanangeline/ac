import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGUI extends JFrame implements ActionListener {

    JButton[][] buttons = new JButton[3][3];
    char player = 'X';

    public TicTacToeGUI() {

        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));

        Font font = new Font("Arial", Font.BOLD, 60);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(font);
                buttons[i][j].addActionListener(this);

                add(buttons[i][j]);
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JButton button = (JButton) e.getSource();

        if (button.getText().equals("")) {

            button.setText(String.valueOf(player));

            if (checkWin(player)) {
                JOptionPane.showMessageDialog(this, "Player " + player + " wins!");
                resetBoard();
                return;
            }

            if (boardFull()) {
                JOptionPane.showMessageDialog(this, "It's a draw!");
                resetBoard();
                return;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
    }

    boolean checkWin(char p) {

        for (int i = 0; i < 3; i++) {

            if (buttons[i][0].getText().equals(""+p) &&
                buttons[i][1].getText().equals(""+p) &&
                buttons[i][2].getText().equals(""+p))
                return true;

            if (buttons[0][i].getText().equals(""+p) &&
                buttons[1][i].getText().equals(""+p) &&
                buttons[2][i].getText().equals(""+p))
                return true;
        }

        if (buttons[0][0].getText().equals(""+p) &&
            buttons[1][1].getText().equals(""+p) &&
            buttons[2][2].getText().equals(""+p))
            return true;

        if (buttons[0][2].getText().equals(""+p) &&
            buttons[1][1].getText().equals(""+p) &&
            buttons[2][0].getText().equals(""+p))
            return true;

        return false;
    }

    boolean boardFull() {

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (buttons[i][j].getText().equals(""))
                    return false;

        return true;
    }

    void resetBoard() {

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                buttons[i][j].setText("");

        player = 'X';
    }

    public static void main(String[] args) {
        new TicTacToeGUI();
    }
}
