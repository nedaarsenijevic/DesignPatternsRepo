package mvc;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import drawing.DlgCircle;
import drawing.DlgDonut;
import drawing.DlgLine;
import drawing.DlgPoint;
import drawing.DlgRectangle;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.SystemColor;
import java.awt.Component;

public class DrawingFrameOld extends JFrame {
	
	private DrawingController controller;
	private DrawingView view = new DrawingView();
	JPanel contentPane;
	ButtonGroup btngroupShape = new ButtonGroup();
	Color edgeColor = Color.black;
	Color fillColor = Color.black;
	private JToggleButton tglbtnSelect;
	private Point startPoint = null;
	private JToggleButton tglbtnPoint;
	private JToggleButton tglbtnLine;
	private JToggleButton tglbtnRectangle;
	private JToggleButton tglbtnCircle;
	private JToggleButton tglbtnDonut;
	private JToggleButton tglbtnHexagon;
	private JToggleButton tglbtnFillColor;
	private JToggleButton tglbtnEdgeColor;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblShapesSection_1;
	private JLabel lblNewLabel_2;

	public DrawingFrameOld() {
		setBackground(Color.LIGHT_GRAY);
		setTitle("IT33-2021-NEDA-ARSENIJEVIC");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 550);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setForeground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		contentPane.add(view, BorderLayout.SOUTH);

		// LEFT BUTTONS PANNEL
		JPanel tlgbButtonPanel = new JPanel();
		tlgbButtonPanel.setBackground(new Color(255, 240, 245));
		tlgbButtonPanel.setLayout(new BoxLayout(tlgbButtonPanel, BoxLayout.Y_AXIS));
		contentPane.add(tlgbButtonPanel, BorderLayout.WEST);
		tlgbButtonPanel.setPreferredSize(new java.awt.Dimension(180, getHeight()));
		
		JLabel lblShapesSection = new JLabel("SHAPES");
		
		lblShapesSection.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\shapes64.png"));
		lblShapesSection.setFont(new Font("Calibri", Font.BOLD, 18));
		lblShapesSection.setForeground(new Color(0, 0, 0));
		lblShapesSection.setHorizontalAlignment(SwingConstants.CENTER);
		tlgbButtonPanel.add(lblShapesSection);
		
		//POINT BUTTON
		tglbtnPoint = new JToggleButton("Point");
		tglbtnPoint.setSelectedIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\icons8-point-30.png"));
		tglbtnPoint.setBackground(Color.WHITE);
		tglbtnPoint.setForeground(new Color(0, 0, 0));
		tglbtnPoint.setFont(new Font("Corbel", Font.BOLD, 14));
		tglbtnPoint.setSelected(true);
		tlgbButtonPanel.add(tglbtnPoint);
		btngroupShape.add(tglbtnPoint);
		
		//LINE BUTTON
		tglbtnLine = new JToggleButton("Line");
		tglbtnLine.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\line-chart.png"));
		tglbtnLine.setFont(new Font("Corbel", Font.BOLD, 14));
		tglbtnLine.setForeground(new Color(0, 0, 0));
		tglbtnLine.setBackground(Color.WHITE);
		tlgbButtonPanel.add(tglbtnLine);
		btngroupShape.add(tglbtnLine);
	
		//RECTANGLE BUTTON
		//tglbtnRectangle = new JToggleButton("Rectangle");
		//tglbtnRectangle.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\frame.png"));
		//tglbtnRectangle.setFont(new Font("Corbel", Font.BOLD, 14));
		//tglbtnRectangle.setForeground(new Color(0, 0, 0));
		//tglbtnRectangle.setBackground(Color.WHITE);	
		//tlgbButtonPanel.add(tglbtnRectangle);
		//btngroupShape.add(tglbtnRectangle);
		tglbtnRectangle = new CustomToggleButton("Rectangle");
		tlgbButtonPanel.add(tglbtnRectangle);
		btngroupShape.add(tglbtnRectangle);
	
		//CIRCLE BUTTON
		tglbtnCircle = new JToggleButton("Circle");
		tglbtnCircle.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\rec (1).png"));
		tglbtnCircle.setFont(new Font("Corbel", Font.BOLD, 14));
		tglbtnCircle.setForeground(new Color(0, 0, 0));
		tglbtnCircle.setBackground(Color.WHITE);
		tlgbButtonPanel.add(tglbtnCircle);
		btngroupShape.add(tglbtnCircle);
	
		//DONUT BUTTON
		tglbtnDonut = new JToggleButton("Donut");
		tglbtnDonut.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\donut (1).png"));
		tglbtnDonut.setForeground(new Color(0, 0, 0));
		tglbtnDonut.setFont(new Font("Corbel", Font.BOLD, 14));
		tglbtnDonut.setBackground(Color.WHITE);
		tlgbButtonPanel.add(tglbtnDonut);
		btngroupShape.add(tglbtnDonut);
		
		//HEXAGON BUTTON
		tglbtnHexagon = new JToggleButton("Hexagon");
		tglbtnHexagon.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\hexagons.png"));
		tglbtnHexagon.setForeground(new Color(0,0,0));
		tglbtnHexagon.setFont(new Font("Corbel", Font.BOLD, 14));
		tglbtnHexagon.setBackground(Color.WHITE);
		tlgbButtonPanel.add(tglbtnHexagon);
		btngroupShape.add(tglbtnHexagon);
		
		lblNewLabel_1 = new JLabel("");
		tlgbButtonPanel.add(lblNewLabel_1);
		
		// COLOR PANNEL
		JLabel lblColorsSection = new JLabel("COLORS");
		lblColorsSection.setIcon(null);
		lblColorsSection.setFont(new Font("Calibri", Font.BOLD, 20));
		lblColorsSection.setForeground(new Color(0, 0, 0));
		lblColorsSection.setHorizontalAlignment(SwingConstants.CENTER);
		tlgbButtonPanel.add(lblColorsSection);

		// EDGE COLOR BUTTON
		JButton btnEdgeColor = new JButton("Edge Color");
		btnEdgeColor.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\ICONS\\colour 16.png"));
		btnEdgeColor.setFont(new Font("Corbel", Font.BOLD, 14));
		btnEdgeColor.setBackground(Color.WHITE);
		btnEdgeColor.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        Color chosenEdgeColor = JColorChooser.showDialog(null, "Choose Edge Color", edgeColor);
		        if (chosenEdgeColor != null) {
		        	controller.setEdgeColor(chosenEdgeColor);
		            //edgeColor = chosenEdgeColor;
		            btnEdgeColor.setBackground(chosenEdgeColor); 
		        }
		    }
		});
		tlgbButtonPanel.add(btnEdgeColor);

		// FILL COLOR BUTTON
		JButton btnFillColor = new JButton("Fill Color");
		btnFillColor.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\ICONS\\colour 16.png"));
		btnFillColor.setFont(new Font("Corbel", Font.BOLD, 14));
		btnFillColor.setBackground(Color.WHITE);
		btnFillColor.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        Color chosenFillColor = JColorChooser.showDialog(null, "Choose Fill Color", fillColor);
		        if (chosenFillColor != null) {
		            //fillColor = chosenFillColor;
		        	controller.setFillColor(chosenFillColor);
		            btnFillColor.setBackground(chosenFillColor);  
		        }
		    }
		});
		tlgbButtonPanel.add(btnFillColor);
		
	
////////////////////////////////////////////////////////////////////////////
		
		// RIGHT BUTTONS PANNEL
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(255, 240, 245));
		contentPane.add(buttonPanel, BorderLayout.EAST);
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		
		lblShapesSection_1 = new JLabel("COMMANDS");
		lblShapesSection_1.setIcon(new ImageIcon("C:\\Users\\Win10\\Desktop\\func.png"));
		lblShapesSection_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblShapesSection_1.setForeground(Color.BLACK);
		lblShapesSection_1.setFont(new Font("Segoe UI", Font.BOLD, 14));
		buttonPanel.add(lblShapesSection_1);
		

		//SELECT BUTTON
		tglbtnSelect = new JToggleButton("Select");
		tglbtnSelect.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\selection.png"));
		tglbtnSelect.setForeground(Color.DARK_GRAY);
		tglbtnSelect.setBackground(Color.WHITE);
		tglbtnSelect.setFont(new Font("Corbel", Font.BOLD, 14));
		buttonPanel.add(tglbtnSelect);
		btngroupShape.add(tglbtnSelect);

		//DELETE BUTTON
		JButton btnDelete = new JButton("Delete");
		btnDelete.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\delete.png"));
		btnDelete.setForeground(Color.DARK_GRAY);
		btnDelete.setFont(new Font("Corbel", Font.BOLD, 14));
		btnDelete.setBackground(Color.WHITE);
		buttonPanel.add(btnDelete);

		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.delete(e);
			}
		});

		//MODIFY BUTTON
		JButton btnModify = new JButton("Modify");
		btnModify.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\software.png"));
		btnModify.setFont(new Font("Corbel", Font.BOLD, 14));
		btnModify.setForeground(Color.DARK_GRAY);
		btnModify.setBackground(Color.WHITE);
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.modify();
			}
		});
		buttonPanel.add(btnModify);
		
		lblNewLabel_2 = new JLabel("New label");
		buttonPanel.add(lblNewLabel_2);

		view.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				controller.mouseClicked(e);
			}
		});
		
		//controller = new DrawingController(new DrawingModel(), this);

	}

	public DrawingView getView() {
		return this.view;
	}

	public void setController(DrawingController controller) {
		this.controller = controller;
	}

	public Color getEdgeColor() {
		return edgeColor;
	}

	public void setEdgeColor(Color edgeColor) {
		this.edgeColor = edgeColor;
	}

	public Color getFillColor() {
		return fillColor;
	}

	public void setFillColor(Color fillColor) {
		this.fillColor = fillColor;
	}

	public JToggleButton getTglbtnSelect() {
		return tglbtnSelect;
	}

	public void setTglbtnSelect(JToggleButton tglbtnSelect) {
		this.tglbtnSelect = tglbtnSelect;
	}

	public JToggleButton getTglbtnPoint() {
		return tglbtnPoint;
	}

	public void setTglbtnPoint(JToggleButton tglbtnPoint) {
		this.tglbtnPoint = tglbtnPoint;
	}

	public Point getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}

	public JToggleButton getTglbtnLine() {
		return tglbtnLine;
	}

	public void setTglbtnLine(JToggleButton tglbtnLine) {
		this.tglbtnLine = tglbtnLine;
	}

	public JToggleButton getTglbtnRectangle() {
		return tglbtnRectangle;
	}

	public void setTglbtnRectangle(JToggleButton tglbtnRectangle) {
		this.tglbtnRectangle = tglbtnRectangle;
	}

	public JToggleButton getTglbtnCircle() {
		return tglbtnCircle;
	}

	public void setTglbtnCircle(JToggleButton tglbtnCircle) {
		this.tglbtnCircle = tglbtnCircle;
	}

	public JToggleButton getTglbtnDonut() {
		return tglbtnDonut;
	}

	public void setTglbtnDonut(JToggleButton tglbtnDonut) {
		this.tglbtnDonut = tglbtnDonut;
	}

	public JToggleButton getTglbtnHexagon() {
		return tglbtnHexagon;
	}

	public void setTglbtnHexagon(JToggleButton tglbtnHexagon) {
		this.tglbtnHexagon = tglbtnHexagon;
	}
	
	
}
