import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ColorManager {

    private JLabel[] label;
    private JPanel panel;
    private JLabel message;

    private boolean changeMode = false;
    private int first = -1;

    public ColorManager(JLabel[] label, JPanel panel, JLabel message) {
        this.label = label;
        this.panel = panel;
        this.message = message;
    }

    public void startChange() {
        if (first != -1) {
            label[first].setBorder(null);
        }

        changeMode = true;
        first = -1;
        message.setText("첫 번째 색상을 선택하세요.");
    }

    public void selectColor(JLabel clicked) {
        if (!changeMode) return;

        int index = -1;

        for (int i = 0; i < label.length; i++) {
            if (label[i] == clicked) {
                index = i;
                break;
            }
        }

        if (index == -1) return;

        if (first == -1) {
            first = index;

            label[first].setBorder(
                    BorderFactory.createLineBorder(Color.BLACK, 4)
            );

            message.setText("두 번째 색상을 선택하세요.");
        } else {
            label[first].setBorder(null);

            swapColor(first, index);

            first = -1;
            changeMode = false;
            message.setText("원하는 기능을 선택하세요.");
        }
    }

    private void swapColor(int a, int b) {
        JLabel temp = label[a];
        label[a] = label[b];
        label[b] = temp;

        refreshPanel();
    }

    public void resetColor() {
        if (first != -1) {
            label[first].setBorder(null);
        }

        JLabel[] original = new JLabel[16];

        for (int i = 0; i < label.length; i++) {
            int number = Integer.parseInt(label[i].getText());
            original[number] = label[i];
        }

        for (int i = 0; i < label.length; i++) {
            label[i] = original[i];
        }

        refreshPanel();

        changeMode = false;
        first = -1;
        message.setText("원하는 기능을 선택하세요.");
    }

    private void refreshPanel() {
        panel.removeAll();

        for (int i = 0; i < label.length; i++) {
            panel.add(label[i]);
        }

        panel.revalidate();
        panel.repaint();
    }
}

public class Plate4x4Frame extends JFrame {

    private Color[] color = {
            Color.RED,
            new Color(255, 200, 0),
            Color.YELLOW,
            Color.GREEN,
            Color.CYAN,
            Color.BLUE,
            Color.MAGENTA,
            Color.GRAY,
            Color.PINK,
            Color.LIGHT_GRAY,
            Color.WHITE,
            Color.DARK_GRAY,
            Color.BLACK,
            new Color(255, 180, 0),
            new Color(0, 0, 200),
            new Color(220, 0, 220)
    };

    private JLabel[] label = new JLabel[16];
    private JPanel panel = new JPanel();

    private JLabel message = new JLabel("원하는 기능을 선택하세요.", JLabel.CENTER);

    public Plate4x4Frame() {
        super("4x4 Color 프레임 김준서 23011659");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container c = getContentPane();
        c.setLayout(new BorderLayout());

        message.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        message.setPreferredSize(new Dimension(600, 45));
        c.add(message, BorderLayout.NORTH);

        panel.setLayout(new GridLayout(4, 4));

        ColorManager manager = new ColorManager(label, panel, message);

        for (int i = 0; i < label.length; i++) {
            label[i] = new JLabel("" + i);
            label[i].setOpaque(true);
            label[i].setBackground(color[i]);

            label[i].addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    manager.selectColor((JLabel) e.getSource());
                }
            });

            panel.add(label[i]);
        }

        JPanel buttonPanel = new JPanel();

        JButton change = new JButton("Change");
        JButton reset = new JButton("Reset");

        change.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manager.startChange();
            }
        });

        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manager.resetColor();
            }
        });

        buttonPanel.add(change);
        buttonPanel.add(reset);

        c.add(panel, BorderLayout.CENTER);
        c.add(buttonPanel, BorderLayout.SOUTH);

        setSize(600, 350);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Plate4x4Frame();
    }
}
