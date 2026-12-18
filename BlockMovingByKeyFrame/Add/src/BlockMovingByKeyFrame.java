
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame {

    public BlockMovingByKeyFrame() {
        super("23011659 김준서");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container c = getContentPane();
        c.add(new JLabel("상하좌우 키로 블록을 이동시킬 수 있습니다. 김준서"),
                BorderLayout.NORTH);

        MyPanel gridPanel = new MyPanel();
        c.add(gridPanel, BorderLayout.CENTER);

        setVisible(true);

        gridPanel.setFocusable(true);
        gridPanel.requestFocusInWindow();
    }

    static class MyPanel extends JPanel {

        private final static int ROWS = 5, COLS = 5;
        private JLabel labels[][] = new JLabel[ROWS][COLS];

        private int curCol = 2, curRow = 2;

        private final static Color LINECOLOR = Color.PINK;
        private final static Color BASECOLOR = Color.WHITE;

        private final static Color[] colors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                Color.GREEN,
                Color.BLUE,
                new Color(75, 0, 130),
                new Color(148, 0, 211)
        };

        private int colorIndex = 0;

        public MyPanel() {
            setLayout(new GridLayout(ROWS, COLS, 1, 1));
            setBackground(LINECOLOR);

            MouseAdapter mouse = new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    colorIndex = (colorIndex + 1) % colors.length;
                    labels[curRow][curCol].setBackground(colors[colorIndex]);
                    requestFocusInWindow();
                }
            };

            for (int i = 0; i < labels.length; i++) {
                for (int j = 0; j < labels[i].length; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true);
                    labels[i][j].setBackground(BASECOLOR);
                    labels[i][j].addMouseListener(mouse);
                    add(labels[i][j]);
                }
            }

            this.addMouseListener(mouse);

            labels[curRow][curCol].setBackground(colors[colorIndex]);

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();

                    switch (key) {
                        case KeyEvent.VK_LEFT:
                            if (curCol == 0)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol--;
                            break;

                        case KeyEvent.VK_RIGHT:
                            if (curCol == COLS - 1)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol++;
                            break;

                        case KeyEvent.VK_UP:
                            if (curRow == 0)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow--;
                            break;

                        case KeyEvent.VK_DOWN:
                            if (curRow == ROWS - 1)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow++;
                            break;

                        default:
                            return;
                    }

                    labels[curRow][curCol].setBackground(colors[colorIndex]);
                    ((Component)e.getSource()).repaint();
                }
            });
        }

        private int getArrayIndex(int x, int y) {
            return COLS * y + x;
        }
    }

    public static void main(String[] args) {
        new BlockMovingByKeyFrame();
    }
}
