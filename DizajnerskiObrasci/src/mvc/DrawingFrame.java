package mvc;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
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
import drawing.PnlDrawing;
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

public class DrawingFrame extends JFrame {
	
	private DrawingController controller;
	private DrawingView view = new DrawingView();
	JPanel contentPane;
	ButtonGroup btngroupShape = new ButtonGroup();
	Color edgeColor = Color.black;
	Color fillColor = Color.white;
	private JToggleButton tglbtnSelect;
	private Point startPoint = null;
	private JToggleButton tglbtnPoint;
	private JToggleButton tglbtnLine;
	private JToggleButton tglbtnRectangle;
	private JToggleButton tglbtnCircle;
	private JToggleButton tglbtnDonut;

	public DrawingFrame() {
		setBackground(Color.PINK);
		setTitle("IT33-2021-NEDA-ARSENIJEVIC");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 550);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 192, 203));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));


//		pnlDrawing.setBackground(Color.WHITE);
		contentPane.add(view, BorderLayout.CENTER);

		JPanel tlgbButtonPanel = new JPanel();
		tlgbButtonPanel.setBackground(new Color(255, 192, 203));
		contentPane.add(tlgbButtonPanel, BorderLayout.NORTH);
		tlgbButtonPanel.setLayout(new GridLayout(0, 6, 0, 0));

		//SELECT BUTTON
		tglbtnSelect = new JToggleButton("Select");
		tglbtnSelect.setForeground(new Color(255, 20, 147));
		tglbtnSelect.setBackground(new Color(192, 192, 192));
		tglbtnSelect.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/click.png")));
		tlgbButtonPanel.add(tglbtnSelect);
		btngroupShape.add(tglbtnSelect);
//--------------------------------------------------------------------------------------------
		//POINT BUTTON
		tglbtnPoint = new JToggleButton("Point");
		tglbtnPoint.setBackground(new Color(250, 235, 215));
		tglbtnPoint.setForeground(new Color(255, 20, 147));
		tglbtnPoint.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		// tglbtnPoint.setIcon(new
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/full-stop.png")));
		tglbtnPoint.setSelected(true);
		tglbtnPoint.setHorizontalAlignment(SwingConstants.LEFT);
		tlgbButtonPanel.add(tglbtnPoint);
		btngroupShape.add(tglbtnPoint);
//--------------------------------------------------------------------------------------
		//LINE BUTTON
		tglbtnLine = new JToggleButton("Line");
		tglbtnLine.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		tglbtnLine.setForeground(new Color(255, 20, 147));
		// tglbtnLine.setIcon(new
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/minus.png")));
		tlgbButtonPanel.add(tglbtnLine);
		btngroupShape.add(tglbtnLine);
//---------------------------------------------------------------------------------------
		//RECTANGLE BUTTON
		tglbtnRectangle = new JToggleButton("Rectangle");
		tglbtnRectangle.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		tglbtnRectangle.setForeground(new Color(255, 20, 147));
		// tglbtnRectangle.setIcon(new
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/rectangle.png")));
		tlgbButtonPanel.add(tglbtnRectangle);
		btngroupShape.add(tglbtnRectangle);
//----------------------------------------------------------------------------------------
		//CIRCLE BUTTON
		tglbtnCircle = new JToggleButton("Circle");
		tglbtnCircle.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		tglbtnCircle.setForeground(new Color(255, 20, 147));
		// tglbtnCircle.setIcon(new
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/full-moon.png")));
		tlgbButtonPanel.add(tglbtnCircle);
		btngroupShape.add(tglbtnCircle);
//---------------------------------------------------------------------------------------
		//DONUT BUTTON
		tglbtnDonut = new JToggleButton("Donut");
		tglbtnDonut.setForeground(new Color(255, 20, 147));
		tglbtnDonut.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		// ImageIcon(PaintDrawingApp.class.getResource("/icons/donut.png")));
		tlgbButtonPanel.add(tglbtnDonut);
		btngroupShape.add(tglbtnDonut); // ubacen oblik u grupu
//--------------------------------------------------------------------------------------
		//DELETE BUTTON
		JPanel buttonPanel = new JPanel();
		contentPane.add(buttonPanel, BorderLayout.EAST);
		buttonPanel.setLayout(new GridLayout(0, 1, 0, 0));

		JButton btnDelete = new JButton("Delete");
		btnDelete.setForeground(new Color(255, 20, 147));
		btnDelete.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		buttonPanel.add(btnDelete);
		
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.delete(e);
			}
		});
//--------------------------------------------------------------------------------------
		//MODIFY BUTTON
		JButton btnModify = new JButton("Modify");
		btnModify.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 16));
		btnModify.setForeground(new Color(255, 20, 147));
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.modify();
			}
		});
		//buttonPanel.add(btnModify); ??????


		view.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				controller.mouseClicked(e);
			}
		});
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
}

