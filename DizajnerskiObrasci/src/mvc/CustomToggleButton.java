package mvc;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JToggleButton;

public class CustomToggleButton extends JToggleButton {

    // Boje iz tvoje palete
    private Color baseColor = Color.decode("#FFF5B8");  // svetložuta
    private Color hoverColor = Color.decode("#FFB16E"); // narandžasta nijansa
    private Color selectedColor = Color.decode("#CBBd93"); // bež
    private Color borderColor = Color.decode("#CCA25A"); // zlatna ivica
    private Color textColor = new Color(50, 40, 30); // tamno smeđa

    public CustomToggleButton(String text) {
        super(text);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
        setBackground(baseColor);
        setForeground(textColor);
        setFocusPainted(false);
        setBorderPainted(false);
        setPreferredSize(new Dimension(150, 35));
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setHorizontalAlignment(CENTER);

        // Hover efekat
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(baseColor);
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Pozadina (različita za hover, selected i default)
        if (isSelected()) {
            g2.setColor(selectedColor);
        } else {
            g2.setColor(getBackground());
        }
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10); // manja zakrivljenost

        // Ivica
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);

        // Tekst
        FontMetrics fm = g2.getFontMetrics();
        int textX = (getWidth() - fm.stringWidth(getText())) / 2;
        int textY = (getHeight() + fm.getAscent()) / 2 - 3;
        g2.setColor(getForeground());
        g2.drawString(getText(), textX, textY);

        g2.dispose();
    }
}
