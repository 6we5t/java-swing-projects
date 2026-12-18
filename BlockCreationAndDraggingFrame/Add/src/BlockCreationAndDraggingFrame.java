
import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class BlockCreationAndDraggingFrame extends JFrame {

    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치");

        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);

        setVisible(true);
        contentPane.setFocusable(true);
        contentPane.requestFocusInWindow();
    }

    class MyPanel extends JPanel {

        private MyMouse ml = new MyMouse();
        private JLabel selected = null;

        public MyPanel() {
            setLayout(null);

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {

                    if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                        if (selected != null) {
                            MyPanel.this.remove(selected);
                            selected = null;
                            MyPanel.this.revalidate();
                            MyPanel.this.repaint();
                        }
                        return;
                    }

                    if (e.getKeyChar() != 'm')
                        return;

                    JLabel la = new JLabel();

                    la.setSize(80, 80);
                    la.setLocation(100, 100);
                    la.setOpaque(true);

                    int r = (int)(Math.random() * 256);
                    int g = (int)(Math.random() * 256);
                    int b = (int)(Math.random() * 256);

                    la.setBackground(new Color(r, g, b));

                    la.addMouseListener(ml);
                    la.addMouseMotionListener(ml);

                    MyPanel.this.add(la);
                    MyPanel.this.setComponentZOrder(la, 0);
                    MyPanel.this.repaint();
                }
            });

            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    clearSelection();
                    MyPanel.this.requestFocusInWindow();
                }
            });
        }

        private void clearSelection() {
            if (selected != null) {
                selected.setBorder(null);
                selected = null;
                repaint();
            }
        }

        private void selectBlock(JLabel la) {
            if (selected != la) {
                clearSelection();
                selected = la;
                selected.setBorder(
                        BorderFactory.createLineBorder(Color.BLACK, 3)
                );
            }

            MyPanel.this.requestFocusInWindow();
        }

        class MyMouse extends MouseAdapter {

            private Point pressedP = null;
            private boolean dragging = false;

            @Override
            public void mousePressed(MouseEvent e) {
                JLabel la = (JLabel)e.getSource();

                selectBlock(la);
                pressedP = e.getPoint();
                dragging = false;
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && !dragging) {
                    JLabel la = (JLabel)e.getSource();

                    MyPanel.this.setComponentZOrder(la, 0);
                    MyPanel.this.repaint();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (pressedP == null)
                    return;

                dragging = true;

                Point draggedP = e.getPoint();

                int distX = draggedP.x - pressedP.x;
                int distY = draggedP.y - pressedP.y;

                JLabel la = (JLabel)e.getSource();

                la.setLocation(
                        la.getX() + distX,
                        la.getY() + distY
                );

                MyPanel.this.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressedP = null;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BlockCreationAndDraggingFrame();
        });
    }
}
