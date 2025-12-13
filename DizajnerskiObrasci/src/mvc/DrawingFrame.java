package mvc;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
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
import observer.SelectionState;
import observer.SelectionStateListener;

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
import java.awt.Dimension;

public class DrawingFrame extends JFrame {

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

	private JButton btnDelete;
	private JButton btnModify;

	private JButton btnUndo;
	private JButton btnRedo;

	private JButton btnToFront;
	private JButton btnToBack;
	private JButton btnBringToBack;
	private JButton btnBringToFront;
	private JButton btnSaveLog;
	private JButton btnSaveDraw;
	
	private JTextArea logCommands;
	JPanel pnlTop = new JPanel();
	JButton btnLoadLog = new JButton("Load Log");
	JButton btnLoadDraw = new JButton("Load Draw");


	public DrawingFrame() {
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
		// ===== TOP PANEL (Load buttons) =====
		pnlTop.setLayout(new FlowLayout(FlowLayout.CENTER));

		btnLoadLog.addActionListener(e -> {
		    JFileChooser fileChooser = new JFileChooser();
		    if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

		        String path = fileChooser.getSelectedFile().getAbsolutePath();
		        String logText = controller.loadLog(path);
		        String[] lines = logText.split("\\R");

		        for (String line : lines) {
		            if (line.trim().isEmpty()) continue;

		            controller.executeLogLine(line);

		            if (line.startsWith("Added Shape:")) {
		                int option = JOptionPane.showConfirmDialog(
		                        this,
		                        "Execute this command?",
		                        "Load log",
		                        JOptionPane.YES_NO_OPTION
		                );

		                controller.flushLastCommand(option == JOptionPane.YES_OPTION);

		                if (option != JOptionPane.YES_OPTION) {
		                    break; // prekid učitavanja
		                }
		            }
		        }
		    }
		});
		
		btnLoadDraw.addActionListener(e -> {
		    controller.loadDrawing();
		});



		pnlTop.add(btnLoadLog);
		pnlTop.add(btnLoadDraw);

		contentPane.add(pnlTop, BorderLayout.NORTH);


		contentPane.add(view, BorderLayout.CENTER);

		// LEFT BUTTONS PANNEL
		JPanel tlgbButtonPanel = new JPanel();
		tlgbButtonPanel.setBackground(new Color(245, 240, 230));
		tlgbButtonPanel.setLayout(new BoxLayout(tlgbButtonPanel, BoxLayout.Y_AXIS));
		contentPane.add(tlgbButtonPanel, BorderLayout.WEST);
		tlgbButtonPanel.setPreferredSize(new java.awt.Dimension(140, getHeight()));
		JLabel lblShapesSection = new JLabel("SHAPES");

		lblShapesSection.setFont(new Font("Calibri", Font.BOLD, 18));
		lblShapesSection.setForeground(new Color(0, 0, 0));
		lblShapesSection.setHorizontalAlignment(SwingConstants.CENTER);
		tlgbButtonPanel.add(lblShapesSection);

		// POINT BUTTON
		tglbtnPoint = new CustomToggleButton("Point");
		tlgbButtonPanel.add(tglbtnPoint);
		btngroupShape.add(tglbtnPoint);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

		// LINE BUTTON
		tglbtnLine = new CustomToggleButton("Line");
		tlgbButtonPanel.add(tglbtnLine);
		btngroupShape.add(tglbtnLine);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

		// RECTANGLE BUTTON
		tglbtnRectangle = new CustomToggleButton("Rectangle");
		tlgbButtonPanel.add(tglbtnRectangle);
		btngroupShape.add(tglbtnRectangle);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

		// CIRCLE BUTTON
		tglbtnCircle = new CustomToggleButton("Circle");
		tlgbButtonPanel.add(tglbtnCircle);
		btngroupShape.add(tglbtnCircle);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

		// DONUT BUTTON
		tglbtnDonut = new CustomToggleButton("Donut");
		tlgbButtonPanel.add(tglbtnDonut);
		btngroupShape.add(tglbtnDonut);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

		// HEXAGON BUTTON
		tglbtnHexagon = new CustomToggleButton("Hexagon");
		tlgbButtonPanel.add(tglbtnHexagon);
		btngroupShape.add(tglbtnHexagon);
		tlgbButtonPanel.add(Box.createVerticalStrut(5));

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
					// edgeColor = chosenEdgeColor;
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
					// fillColor = chosenFillColor;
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

		// SELECT BUTTON
		tglbtnSelect = new JToggleButton("Select");
		tglbtnSelect.setIcon(new ImageIcon("C:\\Users\\Win10\\Downloads\\selection.png"));
		tglbtnSelect.setForeground(Color.DARK_GRAY);
		tglbtnSelect.setBackground(Color.WHITE);
		tglbtnSelect.setFont(new Font("Corbel", Font.BOLD, 14));
		buttonPanel.add(tglbtnSelect);
		btngroupShape.add(tglbtnSelect);

		// DELETE BUTTON
		// JButton btnDelete = new JButton("Delete");
		btnDelete = new JButton("Delete");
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

		// MODIFY BUTTON
		// JButton btnModify = new JButton("Modify");
		btnModify = new JButton("Modify");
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

// ...................UNDO BUTTON.....................
		btnUndo = new JButton("Undo");
		btnUndo.setBackground(Color.WHITE);
		btnUndo.setForeground(Color.DARK_GRAY);
		btnUndo.setFont(new Font("Corbel", Font.BOLD, 14));
		btnUndo.setEnabled(true);
		btnUndo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.undo();
			}
		});
		buttonPanel.add(btnUndo);

// ................ REDO BUTTON ............................
		btnRedo = new JButton("Redo");
		btnRedo.setBackground(Color.WHITE);
		btnRedo.setForeground(Color.DARK_GRAY);
		btnRedo.setFont(new Font("Corbel", Font.BOLD, 14));
		btnRedo.setEnabled(true);
		btnRedo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.redo();
			}
		});
		buttonPanel.add(btnRedo);

		// initial disable
		btnModify.setEnabled(false);
		btnDelete.setEnabled(false);

// .............. TO FRONT ......................
		btnToFront = new JButton("To Front");
		btnToFront.setBackground(Color.WHITE);
		btnToFront.setForeground(Color.DARK_GRAY);
		btnToFront.setFont(new Font("Corbel", Font.BOLD, 14));
		btnToFront.setEnabled(true);
		btnToFront.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.toFront();
			}
		});
		buttonPanel.add(btnToFront);

// .............. TO BACK ......................
		btnToBack = new JButton("To Back");
		btnToBack.setBackground(Color.WHITE);
		btnToBack.setForeground(Color.DARK_GRAY);
		btnToBack.setFont(new Font("Corbel", Font.BOLD, 14));
		btnToBack.setEnabled(true);
		btnToBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.toBack();
			}
		});
		buttonPanel.add(btnToBack);

// .............. BRING TO FRONT ......................
		btnBringToFront = new JButton("Bring To Front");
		btnBringToFront.setBackground(Color.WHITE);
		btnBringToFront.setForeground(Color.DARK_GRAY);
		btnBringToFront.setFont(new Font("Corbel", Font.BOLD, 14));
		btnBringToFront.setEnabled(true);
		btnBringToFront.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.bringToFront();
			}
		});
		buttonPanel.add(btnBringToFront);

// .............. BRING TO BACK ......................
		btnBringToBack = new JButton("Bring To Back");
		btnBringToBack.setBackground(Color.WHITE);
		btnBringToBack.setForeground(Color.DARK_GRAY);
		btnBringToBack.setFont(new Font("Corbel", Font.BOLD, 14));
		btnBringToBack.setEnabled(true);
		btnBringToBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.bringToBack();
			}
		});
		buttonPanel.add(btnBringToBack);
		
		btnSaveLog = new JButton("Save Log");
		btnSaveLog.setBackground(Color.WHITE);
		btnSaveLog.setForeground(Color.DARK_GRAY);
		btnSaveLog.setFont(new Font("Corbel", Font.BOLD, 14));
		btnSaveLog.setEnabled(true);
		btnSaveLog.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        controller.saveLogToFile();
		    }
		});
		buttonPanel.add(btnSaveLog);
		
		btnSaveDraw = new JButton("Save draw");
		btnSaveDraw.setBackground(Color.WHITE);
		btnSaveDraw.setForeground(Color.DARK_GRAY);
		btnSaveDraw.setFont(new Font("Corbel", Font.BOLD, 14));
		btnSaveDraw.setEnabled(true);
		btnSaveDraw.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        controller.saveDrawing();
		    }
		});
		buttonPanel.add(btnSaveDraw);


		
	
		 
		 
		lblNewLabel_2 = new JLabel("New label");
		buttonPanel.add(lblNewLabel_2);

		view.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				controller.mouseClicked(e);
			}
		});

		// controller = new DrawingController(new DrawingModel(), this);

// ................. LOGG COMMANDS AREA.................................
		JLabel lblLog = new JLabel("LOG:");
		logCommands = new JTextArea(8, 80);
		logCommands.setEditable(false);
		JScrollPane scrollLog = new JScrollPane(logCommands);
		contentPane.add(scrollLog, BorderLayout.SOUTH);

	}

	public DrawingView getView() {
		return this.view;
	}

	public void setController(DrawingController controller) {
		this.controller = controller;

		// controller.getSelectionStateConverter().addListener(this);

		// s onSelectionStateChanged(SelectionState.selected_zero);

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

	// delete i modfiy
	public JButton getBtnDelete() {
		return btnDelete;
	}

	public JButton getBtnModify() {
		return btnModify;
	}

	public void appendLog(String text) {
		logCommands.append(text + "\n\n");
	}

	public String getLogText() {
		return logCommands.getText();
	}

}
