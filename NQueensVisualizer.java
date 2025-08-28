import java.awt.*;
import java.util.*;
import javax.swing.*;

public class NQueensVisualizer extends JFrame {
    private int N;
    private java.util.List<int[]> solutions = new ArrayList<>();
    private int currentIndex = 0;
    private JPanel boardPanel;
    private JLabel statusLabel;

    public NQueensVisualizer() {
        setTitle("N-Queens Visualizer");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter N (1-8):"));
        JTextField inputField = new JTextField(2);
        JButton solveBtn = new JButton("Solve");

        solveBtn.addActionListener(e -> {
            try {
                N = Integer.parseInt(inputField.getText());
                if (N < 1 || N > 8) {
                    JOptionPane.showMessageDialog(this, "Please enter a value between 1 and 8.");
                    return;
                }
                solutions.clear();
                currentIndex = 0;
                solveNQueens(new int[N], 0);
                if (solutions.isEmpty()) {
                    statusLabel.setText("No solution available for " + N + " queen" + (N > 1 ? "s." : "."));
                    boardPanel.repaint();
                } else {
                    updateBoard();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        inputPanel.add(inputField);
        inputPanel.add(solveBtn);
        add(inputPanel, BorderLayout.NORTH);

        boardPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
            }
        };
        boardPanel.setPreferredSize(new Dimension(600, 600));
        add(boardPanel, BorderLayout.CENTER);

        JPanel navPanel = new JPanel();
        JButton prevBtn = new JButton("Previous");
        JButton nextBtn = new JButton("Next");
        statusLabel = new JLabel("No solution yet");

        prevBtn.addActionListener(e -> {
            if (solutions.size() > 0) {
                currentIndex = (currentIndex - 1 + solutions.size()) % solutions.size();
                updateBoard();
            }
        });

        nextBtn.addActionListener(e -> {
            if (solutions.size() > 0) {
                currentIndex = (currentIndex + 1) % solutions.size();
                updateBoard();
            }
        });

        navPanel.add(prevBtn);
        navPanel.add(nextBtn);
        navPanel.add(statusLabel);
        add(navPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void updateBoard() {
        boardPanel.repaint();
        statusLabel.setText("Solution " + (currentIndex + 1) + " of " + solutions.size());
    }

    private void drawBoard(Graphics g) {
        if (solutions.size() == 0 || N == 0) return;
        int panelWidth = boardPanel.getWidth();
        int panelHeight = boardPanel.getHeight();
        int tileSize = Math.min(panelWidth, panelHeight) / N;
        int boardWidth = tileSize * N;
        int boardHeight = tileSize * N;
        int xOffset = (panelWidth - boardWidth) / 2;
        int yOffset = (panelHeight - boardHeight) / 2;
        int[] board = solutions.get(currentIndex);

        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                boolean isLight = (row + col) % 2 == 0;
                g.setColor(isLight ? Color.WHITE : new Color(0, 128, 0));
                g.fillRect(xOffset + col * tileSize, yOffset + row * tileSize, tileSize, tileSize);

                if (board[row] == col) {
                    String queen = "♛";
                    Font font = new Font("Serif", Font.BOLD, tileSize - 10);
                    g.setFont(font);
                    FontMetrics fm = g.getFontMetrics(font);
                    int stringWidth = fm.stringWidth(queen);
                    int stringHeight = fm.getAscent();
                    int x = xOffset + col * tileSize + (tileSize - stringWidth) / 2;
                    int y = yOffset + row * tileSize + (tileSize + stringHeight) / 2 - 4;
                    g.setColor(Color.BLACK);
                    g.drawString(queen, x, y);
                }
            }
        }
    }

    private void solveNQueens(int[] board, int row) {
        if (row == N) {
            solutions.add(board.clone());
            return;
        }
        for (int col = 0; col < N; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col;
                solveNQueens(board, row + 1);
            }
        }
    }

    private boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col || Math.abs(i - row) == Math.abs(board[i] - col))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NQueensVisualizer::new);
    }
}