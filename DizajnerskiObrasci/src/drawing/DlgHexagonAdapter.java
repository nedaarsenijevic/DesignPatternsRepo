package drawing;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import geometry.HexagonAdapter;
import geometry.Point;
import hexagon.Hexagon;

public class DlgHexagonAdapter extends JDialog {
	
	private final JPanel contentPanel = new JPanel();
    private JTextField textFieldXCenter;
    private JTextField textFieldYCenter;
    private JTextField textFieldRadius;
    private Color edgeColor;
    private Color fillColor;
    private HexagonAdapter hexagonAdapter = null;
            
    public static void main(String[] args) {
        try {
            DlgHexagonAdapter dlgHexagonAdapter = new DlgHexagonAdapter();
            dlgHexagonAdapter.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dlgHexagonAdapter.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DlgHexagonAdapter() {
        setTitle("Hexagon");
        setResizable(false);
        setModal(true);
        setBounds(100, 100, 450, 300);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(245, 255, 250));
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{1.0, 1.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        contentPanel.setLayout(gbl_contentPanel);
        {
            JLabel lblDialogName = new JLabel("HEXAGON");
            lblDialogName.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\hexa64.png"));
            lblDialogName.setForeground(Color.DARK_GRAY);
            lblDialogName.setFont(new Font("Calibri", Font.BOLD, 24));
            GridBagConstraints gbc_lblDialogName = new GridBagConstraints();
            gbc_lblDialogName.gridwidth = 2;
            gbc_lblDialogName.insets = new Insets(0, 0, 5, 0);
            gbc_lblDialogName.gridx = 0;
            gbc_lblDialogName.gridy = 0;
            contentPanel.add(lblDialogName, gbc_lblDialogName);
        }
        {
            JLabel lblXCenter = new JLabel("X center coordinate:");
            lblXCenter.setForeground(Color.DARK_GRAY);
            lblXCenter.setFont(new Font("Calibri", Font.BOLD, 18));
            GridBagConstraints gbc_lblXCenter = new GridBagConstraints();
            gbc_lblXCenter.insets = new Insets(0, 0, 5, 5);
            gbc_lblXCenter.gridx = 0;
            gbc_lblXCenter.gridy = 2;
            contentPanel.add(lblXCenter, gbc_lblXCenter);
        }
        {
            textFieldXCenter = new JTextField();
            textFieldXCenter.setBackground(new Color(255, 240, 245));
            GridBagConstraints gbc_textFieldXCenter = new GridBagConstraints();
            gbc_textFieldXCenter.insets = new Insets(0, 0, 5, 0);
            gbc_textFieldXCenter.fill = GridBagConstraints.HORIZONTAL;
            gbc_textFieldXCenter.gridx = 1;
            gbc_textFieldXCenter.gridy = 2;
            contentPanel.add(textFieldXCenter, gbc_textFieldXCenter);
            textFieldXCenter.setColumns(10);
        }
        {
        }
        {
            {
                JLabel lblYCenter = new JLabel("Y center coordinate:");
                lblYCenter.setForeground(Color.DARK_GRAY);
                lblYCenter.setFont(new Font("Calibri", Font.BOLD, 18));
                GridBagConstraints gbc_lblYCenter = new GridBagConstraints();
                gbc_lblYCenter.insets = new Insets(0, 0, 5, 5);
                gbc_lblYCenter.gridx = 0;
                gbc_lblYCenter.gridy = 4;
                contentPanel.add(lblYCenter, gbc_lblYCenter);
            }
            {
                textFieldYCenter = new JTextField();
                textFieldYCenter.setBackground(new Color(255, 240, 245));
                GridBagConstraints gbc_textFieldYCenter = new GridBagConstraints();
                gbc_textFieldYCenter.insets = new Insets(0, 0, 5, 0);
                gbc_textFieldYCenter.fill = GridBagConstraints.HORIZONTAL;
                gbc_textFieldYCenter.gridx = 1;
                gbc_textFieldYCenter.gridy = 4;
                contentPanel.add(textFieldYCenter, gbc_textFieldYCenter);
                textFieldYCenter.setColumns(10);
            }
            {
                JLabel lblRadius = new JLabel("Radius:");
                lblRadius.setForeground(Color.DARK_GRAY);
                lblRadius.setFont(new Font("Calibri", Font.BOLD, 18));
                GridBagConstraints gbc_lblRadius = new GridBagConstraints();
                gbc_lblRadius.insets = new Insets(0, 0, 5, 5);
                gbc_lblRadius.gridx = 0;
                gbc_lblRadius.gridy = 6;
                contentPanel.add(lblRadius, gbc_lblRadius);
            }
            {
                textFieldRadius = new JTextField();
                textFieldRadius.setBackground(new Color(255, 240, 245));
                GridBagConstraints gbc_textFieldRadius = new GridBagConstraints();
                gbc_textFieldRadius.insets = new Insets(0, 0, 5, 0);
                gbc_textFieldRadius.fill = GridBagConstraints.HORIZONTAL;
                gbc_textFieldRadius.gridx = 1;
                gbc_textFieldRadius.gridy = 6;
                contentPanel.add(textFieldRadius, gbc_textFieldRadius);
                textFieldRadius.setColumns(10);
            }
        }
        JButton btnFillColor = new JButton("Fill Color");
        GridBagConstraints gbc_btnFillColor = new GridBagConstraints();
        gbc_btnFillColor.anchor = GridBagConstraints.EAST;
        gbc_btnFillColor.insets = new Insets(0, 0, 0, 5);
        gbc_btnFillColor.gridx = 0;
        gbc_btnFillColor.gridy = 8;
        contentPanel.add(btnFillColor, gbc_btnFillColor);
        btnFillColor.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\colour 16.png"));
        btnFillColor.setFont(new Font("Tahoma", Font.BOLD, 13));
        JButton btnEdgeColor = new JButton("Edge Color");
        GridBagConstraints gbc_btnEdgeColor = new GridBagConstraints();
        gbc_btnEdgeColor.anchor = GridBagConstraints.WEST;
        gbc_btnEdgeColor.gridx = 1;
        gbc_btnEdgeColor.gridy = 8;
        contentPanel.add(btnEdgeColor, gbc_btnEdgeColor);
        btnEdgeColor.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\colour 16.png"));
        btnEdgeColor.setFont(new Font("Tahoma", Font.BOLD, 13));
        btnEdgeColor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                edgeColor = JColorChooser.showDialog(null, "Choose Edge Color", edgeColor);
                if (edgeColor == null) {
                    edgeColor = Color.BLACK;
                }
                btnEdgeColor.setBackground(edgeColor);
            }
        });
        btnFillColor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fillColor = JColorChooser.showDialog(null, "Choose Fill Color", fillColor);
                if (fillColor == null) {
                    fillColor = Color.WHITE;
                }
                btnFillColor.setBackground(fillColor);
            }
        });
        {
            JPanel buttonPane = new JPanel();
            buttonPane.setBackground(new Color(245, 255, 250));
            buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
            getContentPane().add(buttonPane, BorderLayout.SOUTH);
            {
                JButton okButton = new JButton("OK");
                okButton.setFont(new Font("Tahoma", Font.PLAIN, 13));
                okButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        try {
                            int xCenter = Integer.parseInt(textFieldXCenter.getText());
                            int yCenter = Integer.parseInt(textFieldYCenter.getText());
                            int radius = Integer.parseInt(textFieldRadius.getText());

                            if (radius <= 0) {
                                JOptionPane.showMessageDialog(null, "Radius must be a positive number", "Error",
                                        JOptionPane.ERROR_MESSAGE);
                                return;
                            }

                            hexagonAdapter = new HexagonAdapter(new Point(xCenter, yCenter), radius, edgeColor, fillColor);
                            dispose();

                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(null, "Invalid data type", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
                okButton.setActionCommand("OK");
                buttonPane.add(okButton);
                getRootPane().setDefaultButton(okButton);
            }
            {
                JButton cancelButton = new JButton("Cancel");
                cancelButton.setFont(new Font("Tahoma", Font.PLAIN, 13));
                cancelButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        dispose();
                    }
                });
                cancelButton.setActionCommand("Cancel");
                buttonPane.add(cancelButton);
            }
        }
    }

    public HexagonAdapter getHexagon() {
        return hexagonAdapter;
    }

//    public void setHexaCenter(int x, int y) {
//        textFieldXCenter.setText(String.valueOf(x));
//        textFieldYCenter.setText(String.valueOf(y));
//    }
    
    public void setHexaCenter(Point hexa_center) {
    	textFieldXCenter.setText("" + hexa_center.getX());
		textFieldYCenter.setText("" + hexa_center.getY());
    }
    
    
    public void setColors(Color edgeColor, Color fillColor) {
		this.edgeColor = edgeColor;
		this.fillColor = fillColor;
	}
    
	public void setHexagon(HexagonAdapter h)
	{
		textFieldXCenter.setText("" + h.getHexa_center().getX());
	    textFieldYCenter.setText("" + h.getHexa_center().getY());
	    textFieldRadius.setText("" + h.getHexa_radius());

	    this.edgeColor = h.getEdgeColor();
	    this.fillColor = h.getFillColor();	
	}

    
   
}
