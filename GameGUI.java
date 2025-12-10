import javax.swing.*;
import java.awt.*;
// import java.awt.event.*;

public class GameGUI extends JFrame {

    private JButton[][] cells = new JButton[practice.SIZE][practice.SIZE];
    private JLabel statusLabel = new JLabel("Player 1's turn");
    private int currentPlayer = 1;

    public GameGUI() {
        setTitle("Board Game GUI");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Grid Panel
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(practice.SIZE, practice.SIZE));

        for (int i = 0; i < practice.SIZE; i++) {
            for (int j = 0; j < practice.SIZE; j++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 18));
                cells[i][j] = btn;
                gridPanel.add(btn);
            }
        }

        // Control Panel
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(2, 1));

        // Movement Buttons
        JPanel movePanel = new JPanel();
        movePanel.add(new JLabel("Move: "));

        JButton up = new JButton("Up");
        JButton down = new JButton("Down");
        JButton left = new JButton("Left");
        JButton right = new JButton("Right");

        movePanel.add(up);
        movePanel.add(down);
        movePanel.add(left);
        movePanel.add(right);

        up.addActionListener(e -> doMove('U'));
        down.addActionListener(e -> doMove('D'));
        left.addActionListener(e -> doMove('L'));
        right.addActionListener(e -> doMove('R'));

        // Wall Button
        JPanel wallPanel = new JPanel();
        JButton placeWallBtn = new JButton("Place Wall");
        wallPanel.add(placeWallBtn);

        placeWallBtn.addActionListener(e -> placeWallGUI());

        controlPanel.add(movePanel);
        controlPanel.add(wallPanel);

        add(gridPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.SOUTH);

        updateBoard();
        setVisible(true);
    }

    private void doMove(char direction) {
        practice.Player current = (currentPlayer == 1) ? practice.p1 : practice.p2;

        boolean moved = practice.movePlayerGUI(current, direction);
        if (!moved) {
            JOptionPane.showMessageDialog(this, "Invalid move!");
            return;
        }

        checkWin();
        switchPlayer();
        updateBoard();
    }

    private void placeWallGUI() {
        String rowStr = JOptionPane.showInputDialog(this, "Wall row:");
        String colStr = JOptionPane.showInputDialog(this, "Wall col:");
        String dirStr = JOptionPane.showInputDialog(this, "Direction (H/V):");

        if (rowStr == null || colStr == null || dirStr == null) return;

        int row = Integer.parseInt(rowStr);
        int col = Integer.parseInt(colStr);
        char dir = dirStr.toUpperCase().charAt(0);

        boolean placed = practice.placeWallGUI(row, col, dir);

        if (!placed) {
            JOptionPane.showMessageDialog(this, "Invalid wall placement!");
            return;
        }

        switchPlayer();
        updateBoard();
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
        statusLabel.setText("Player " + currentPlayer + "'s turn");
    }

    private void updateBoard() {
        for (int i = 0; i < practice.SIZE; i++) {
            for (int j = 0; j < practice.SIZE; j++) {
                JButton btn = cells[i][j];

                if (i == practice.p1.x && j == practice.p1.y)
                    btn.setText("P1");
                else if (i == practice.p2.x && j == practice.p2.y)
                    btn.setText("P2");
                else if (practice.grid[i][j] == 1)
                    btn.setText("W");
                else
                    btn.setText("");
            }
        }
    }

    private void checkWin() {
        if (practice.p1.x == practice.p1.boneRow) {
            JOptionPane.showMessageDialog(this, "Player 1 Wins!");
            System.exit(0);
        } else if (practice.p2.x == practice.p2.boneRow) {
            JOptionPane.showMessageDialog(this, "Player 2 Wins!");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new GameGUI();
    }
}
