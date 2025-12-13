package mvc;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import command.AddShapeCmd;
import command.Command;
import command.DeselectCmd;
import command.HistoryCommand;
import command.MultiRemoveShapeCmd;
import command.RemoveShapeCmd;
import command.SelectCmd;
import command.UpdateCircleCmd;
import command.UpdateLineCmd;
import command.UpdatePointCmd;
import command.UpdateRectCmd;
import command.UpdateShapeCmd;
import command.ZOrderAction;
import command.ZOrderCommands;
import command.UpdateDonutCmd;
import command.UpdateHexCmd;
import drawing.DlgCircle;
import drawing.DlgDonut;
import drawing.DlgHexagonAdapter;
import drawing.DlgLine;
import drawing.DlgPoint;
import drawing.DlgRectangle;
import geometry.Circle;
import geometry.Donut;
import geometry.HexagonAdapter;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import logparser.CommandFactory;
import observer.SelectionButtonsObserver;
import observer.SelectionStateConversion;
import strategy.CommandLogLoadStrategy;
import strategy.CommandLogStr;
import strategy.CommandLogTxtFileStrategy;
import strategy.DrawingSerializationStrategy;
import strategy.DrawingSaveStrategy;
import strategy.DrawingSerializationLoadStrategy;

public class DrawingController {

	DrawingModel model;
	DrawingFrame frame;
	Shape selectedShape;
	ArrayList<Shape> selectedShapes = new ArrayList<>();

	private Point startPoint;
	private Color edgeColor = Color.BLACK;
	private Color fillColor = Color.WHITE;

	private SelectionStateConversion selectionStateConversion = new SelectionStateConversion();
	private HistoryCommand history = new HistoryCommand();
	
	private CommandLogLoadStrategy logLoadStrategy;
	private StringBuilder currentCommand = new StringBuilder();
	private boolean collecting = false;
	private CommandFactory commandFactory;


	

	public DrawingController(DrawingModel model, DrawingFrame frame) {
		this.model = model;
		this.frame = frame;

		// observer
		SelectionButtonsObserver buttonObserver = new SelectionButtonsObserver(frame);
		selectionStateConversion.addListener(buttonObserver);
		commandFactory = new CommandFactory(selectedShapes);


	}

	public void delete(ActionEvent e) {
		if (!model.getShapes().isEmpty()) {
			if (JOptionPane.showConfirmDialog(null, "Do you really want to delete the selected object?", "Yes",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0) {

				/*
				 * ArrayList<Shape> temp = new ArrayList<>(selectedShapes);
				 * 
				 * for (Shape shape : temp) { RemoveShapeCmd removeShapeCmd = new
				 * RemoveShapeCmd(shape, model); removeShapeCmd.execute();
				 * history.push(removeShapeCmd);
				 * 
				 * }
				 */

				/*
				 * MultiRemoveShapeCmd cmd = new MultiRemoveShapeCmd(selectedShapes, model);
				 * cmd.execute(); history.push(cmd);
				 * 
				 * frame.appendLog(cmd.toString());
				 */
				if (selectedShapes.size() == 1) {
					RemoveShapeCmd cmd = new RemoveShapeCmd(selectedShapes.get(0), model);
					cmd.execute();
					history.push(cmd);
					frame.appendLog(cmd.toString());
				} else {
					MultiRemoveShapeCmd cmd = new MultiRemoveShapeCmd(selectedShapes, model);
					cmd.execute();
					history.push(cmd);
					frame.appendLog(cmd.toString());
				}

				selectedShapes.clear();
				frame.repaint();
			} else {
				JOptionPane.showMessageDialog(null, "No Shapes selected", "Error", JOptionPane.ERROR_MESSAGE);
			}
		} else {
			JOptionPane.showMessageDialog(null, "No Shapes selected", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	public void mouseClicked(MouseEvent e) {

		Point clickPosition = new Point(e.getX(), e.getY());

		if (frame.getTglbtnSelect().isSelected()) {
			boolean shapeSelected = false;

			Iterator<Shape> it = model.getShapes().iterator();
			while (it.hasNext()) {
				Shape newShape = it.next();
				if (newShape.contains(e.getX(), e.getY())) {
					shapeSelected = true;

					if (selectedShapes.contains(newShape)) {
						/*
						 * selectedShapes.remove(newShape); newShape.setSelected(false); // PROVERITI
						 * frame.appendLog("Deselected Shape: " + newShape.toString());
						 */
						 Command cmd = new DeselectCmd(newShape, selectedShapes);
						    cmd.execute();
						    history.push(cmd);
						    frame.appendLog(cmd.toString());
					} else {
						/*
						 * selectedShapes.add(newShape); newShape.setSelected(true); // log
						 * frame.appendLog("Selected Shape: " + newShape.toString());
						 */
						Command cmd = new SelectCmd(newShape, selectedShapes);
					    cmd.execute();
					    history.push(cmd);
					    frame.appendLog(cmd.toString());
					}

					System.out.println("Selected shapes are: " + selectedShapes.size());
				}
				getSelectionStateConverter().updateSelectionCount(selectedShapes.size());

			}

			if (!shapeSelected) {
				for (Shape shape : model.getShapes()) {
					shape.setSelected(false);
				}
				selectedShapes.clear();
				frame.appendLog("Selection cleared");
				System.out.println("All shapes deselected.");
			}

			// observer
			selectionStateConversion.updateSelectionCount(selectedShapes.size());
		}

		if (frame.getTglbtnCircle().isSelected()) {
			DlgCircle dlgCircle = new DlgCircle();
			dlgCircle.setPoint(clickPosition);
			dlgCircle.setColors(edgeColor, fillColor);
			dlgCircle.setVisible(true);

			if (dlgCircle.getCircle() != null) {
				Circle circle = dlgCircle.getCircle();
				AddShapeCmd addCircle = new AddShapeCmd(circle, model);
				addCircle.execute();
				// ostatak je dodat kad sam krenula da radim command sa history kalsom
				history.push(addCircle);
				frame.appendLog(addCircle.toString());
				// model.add(dlgDonut.getDonut());
				frame.getView().repaint();
			}
			return;
		}

		if (frame.getTglbtnDonut().isSelected()) {
			DlgDonut dlgDonut = new DlgDonut();
			dlgDonut.setPoint(clickPosition);
			dlgDonut.setColors(edgeColor, fillColor);

			dlgDonut.setVisible(true);

			if (dlgDonut.getDonut() != null) {
				Donut donut = dlgDonut.getDonut();
				AddShapeCmd addDonut = new AddShapeCmd(donut, model);
				addDonut.execute();
				history.push(addDonut);
				frame.appendLog(addDonut.toString());
				// model.add(dlgDonut.getDonut());
				frame.getView().repaint();

			}
			return;
		}

		if (frame.getTglbtnRectangle().isSelected()) {
			DlgRectangle dlgRectangle = new DlgRectangle();
			dlgRectangle.setPoint(clickPosition);
			dlgRectangle.setColors(edgeColor, fillColor);
			dlgRectangle.setVisible(true);

			if (dlgRectangle.getRectangle() != null) {
				Rectangle rectangle = dlgRectangle.getRectangle();
				AddShapeCmd addRect = new AddShapeCmd(rectangle, model);
				addRect.execute();
				history.push(addRect);
				frame.appendLog(addRect.toString());
				// model.add(dlgRectangle.getRectangle());
				frame.getView().repaint();
			}
			return;
		}

		if (frame.getTglbtnHexagon().isSelected()) {
			DlgHexagonAdapter dlgHexagonAdapter = new DlgHexagonAdapter();
			dlgHexagonAdapter.setHexaCenter(clickPosition);
			dlgHexagonAdapter.setColors(edgeColor, fillColor);
			dlgHexagonAdapter.setVisible(true);

			if (dlgHexagonAdapter.getHexagon() != null) {
				HexagonAdapter hexagon = dlgHexagonAdapter.getHexagon();
				AddShapeCmd addHexa = new AddShapeCmd(hexagon, model);
				addHexa.execute();
				history.push(addHexa);
				frame.appendLog(addHexa.toString());

				// model.add(dlgHexagonAdapter.getHexagon());
				frame.getView().repaint();
			}
			return;
		}

		if (frame.getTglbtnPoint().isSelected()) {
			DlgPoint dlgPoint = new DlgPoint();
			dlgPoint.setPoint(clickPosition);
			dlgPoint.setColor(edgeColor);
			dlgPoint.setVisible(true);

			if (dlgPoint.getPoint() != null) {
				Point point = dlgPoint.getPoint();
				AddShapeCmd addPoint = new AddShapeCmd(point, model);
				addPoint.execute();
				history.push(addPoint);
				frame.appendLog(addPoint.toString());
				// model.add(dlgPoint.getPoint());
				frame.repaint();
			}
			return;
		}

		if (frame.getTglbtnLine().isSelected()) {
			/*
			 * if (startPoint != null) { DlgLine dlgLine = new DlgLine();
			 * dlgLine.setLine(startPoint, clickPosition); dlgLine.setColor(edgeColor);
			 * dlgLine.setVisible(true);
			 * 
			 * if (dlgLine.getLine() != null) { model.add(dlgLine.getLine());
			 * frame.repaint(); } startPoint = null; return; } else { startPoint =
			 * clickPosition; return; }
			 */
			if (startPoint == null) {
				startPoint = clickPosition;
				return;
			}

			DlgLine dlgLine = new DlgLine();
			dlgLine.setLine(startPoint, clickPosition);
			dlgLine.setColor(edgeColor);
			dlgLine.setVisible(true);

			if (dlgLine.getLine() != null) {
				Line line = dlgLine.getLine();
				AddShapeCmd addLine = new AddShapeCmd(line, model);
				addLine.execute();
				history.push(addLine);
				frame.appendLog(addLine.toString());
				frame.repaint();
			}

			startPoint = null;
			return;
		}
		if (selectedShape != null)
			selectedShape.setSelected(true);
		frame.repaint();
	}

	/*
	 * private void select(Point e) { Iterator<Shape> it =
	 * model.getShapes().iterator(); while (it.hasNext()) { // shape = it.next(); if
	 * (it.next().contains(e.getX(), e.getY())) { selectedShape = it.next(); } } }
	 */

	public void modify() {
		int i = frame.getView().getSelected();
		if (i == -1) {
			JOptionPane.showMessageDialog(null, "Select an object first", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Shape shape = frame.getView().getShape(i);

		if (shape instanceof Point) {
			DlgPoint dlgPoint = new DlgPoint();
			dlgPoint.setPoint((Point) shape);
			dlgPoint.setVisible(true);

			if (dlgPoint.getPoint() != null) {
				Point point = (Point) shape;
				Point newPoint = new Point(dlgPoint.getPoint().getX(), dlgPoint.getPoint().getY());
				UpdatePointCmd updatePoint = new UpdatePointCmd(point, newPoint);
				updatePoint.execute();
				history.push(updatePoint);
				frame.appendLog(updatePoint.toString());
				frame.getView().repaint();
//	            ((Point) shape).setX(dlgPoint.getPoint().getX());
//	            ((Point) shape).setY(dlgPoint.getPoint().getY());
//	            shape.setColor(dlgPoint.getPoint().getColor());
			}
		} else if (shape instanceof Line) {

			DlgLine dlgLine = new DlgLine();
			// dlgLine.setLine(((Line) shape).getStartPoint(), ((Line)
			// shape).getEndPoint());
			dlgLine.setLine((Line) shape);

			dlgLine.setVisible(true);
			Line newLine = dlgLine.getLine();

			if (newLine != null) {
				if (newLine.getStartPoint() != null && newLine.getEndPoint() != null) {
					UpdateLineCmd updateLineCmd = new UpdateLineCmd((Line) shape, newLine);
					updateLineCmd.execute();
					history.push(updateLineCmd);
					frame.appendLog(updateLineCmd.toString());
					frame.getView().repaint();
				} else {
					System.err.println("New Line points are not properly initialized.");
				}
			}
		} else if (shape instanceof Rectangle) {
			DlgRectangle dlgRectangle = new DlgRectangle();
			dlgRectangle.setRectangle((Rectangle) shape);
			dlgRectangle.setVisible(true);

			Rectangle updatedRect = dlgRectangle.getRectangle();

			if (updatedRect != null) {
				UpdateRectCmd updateRectCmd = new UpdateRectCmd((Rectangle) shape, updatedRect);
				updateRectCmd.execute();
				history.push(updateRectCmd);
				frame.appendLog(updateRectCmd.toString());
				frame.getView().repaint();
			}
		}

		else if (shape instanceof HexagonAdapter) {
			DlgHexagonAdapter dlgHexa = new DlgHexagonAdapter();
			dlgHexa.setHexagon((HexagonAdapter) shape);
			dlgHexa.setVisible(true);

			HexagonAdapter updatedHexa = dlgHexa.getHexagon();

			if (updatedHexa != null) {
				UpdateHexCmd updateHexCmd = new UpdateHexCmd((HexagonAdapter) shape, updatedHexa);
				updateHexCmd.execute();
				history.push(updateHexCmd);
				frame.appendLog(updateHexCmd.toString());
				frame.getView().repaint();
			}
		}

		else if (shape instanceof Donut) {
			DlgDonut dlgDonut = new DlgDonut();
			dlgDonut.setDonut((Donut) shape);
			dlgDonut.setVisible(true);
			Donut updatedDonut = dlgDonut.getDonut();

			if (updatedDonut != null) {
				try {

					UpdateDonutCmd updateDonutCmd = new UpdateDonutCmd((Donut) shape, updatedDonut);
					updateDonutCmd.execute();
					history.push(updateDonutCmd);
					frame.appendLog(updateDonutCmd.toString());
					frame.getView().repaint();

				} catch (Exception e) {
					System.out.println("Error updating donut: " + e.getMessage());
					e.printStackTrace();
				}
			}
		} else if (shape instanceof Circle) {
			DlgCircle dlgCircle = new DlgCircle();
			dlgCircle.setCircle((Circle) shape);
			dlgCircle.setVisible(true);

			Circle updatedCircle = dlgCircle.getCircle();

			if (updatedCircle != null) {
				try {
					UpdateCircleCmd updateCircle = new UpdateCircleCmd((Circle) shape, updatedCircle);
					updateCircle.execute();
					history.push(updateCircle);
					frame.appendLog(updateCircle.toString());
					frame.getView().repaint();
				} catch (Exception e1) {
					System.out.println("Error updating circle: " + e1.getMessage());
					e1.printStackTrace();
				}
			}
		}
//}
		frame.getView().repaint();
	}

	public void undo() {
		if (history.canUndo()) {
			Command cmd = history.popUndo();
			cmd.unexecute();
			frame.appendLog("Undo: " + cmd.toString());
			history.pushRedo(cmd);
			frame.repaint();
		}
	}

	public void redo() {
		if (history.canRedo()) {

			Command cmd = history.popRedo();

			// OVO SMO DODALI ZA LOGOVANJE Z-ORDER KOMANDI
			if (cmd instanceof ZOrderCommands) {
				((ZOrderCommands) cmd).redoMode = true;
			}

			cmd.execute();
			
			if (cmd instanceof ZOrderCommands) {
			    ((ZOrderCommands) cmd).redoMode = false;
			}

			frame.appendLog("Redo: " + cmd.toString());
//			history.push(cmd);
	        history.getUndoStack().push(cmd);	
			frame.repaint();
		}
	}

	public void toFront() {
		int i = frame.getView().getSelected();
		if (i == -1)
			return;

		Shape shape = model.getShapes().get(i);

		if (i == model.getShapes().size() - 1)
			return;

		ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.TO_FRONT);
		cmd.execute();
		history.push(cmd);
		frame.appendLog(cmd.toString());
		frame.repaint();
	}

	public void toBack() {
		int i = frame.getView().getSelected();
		if (i == -1)
			return;

		Shape shape = model.getShapes().get(i);

		if (i == 0)
			return;

		ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.TO_BACK);
		cmd.execute();
		history.push(cmd);
		frame.appendLog(cmd.toString());
		frame.repaint();
	}

	public void bringToFront() {
		int i = frame.getView().getSelected();
		if (i == -1)
			return;

		Shape shape = model.getShapes().get(i);

		if (i == model.getShapes().size() - 1)
			return;

		ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.BRING_TO_FRONT);
		cmd.execute();
		history.push(cmd);
		frame.appendLog(cmd.toString());
		frame.repaint();
	}

	public void bringToBack() {
		int i = frame.getView().getSelected();
		if (i == -1)
			return;

		Shape shape = model.getShapes().get(i);

		if (i == 0)
			return;

		ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.BRING_TO_BACK);
		cmd.execute();
		history.push(cmd);
		frame.appendLog(cmd.toString());
		frame.repaint();
	}

	public Shape getSelectedShape() {
		return selectedShape;
	}

	public void setSelectedShape(Shape selectedShape) {
		this.selectedShape = selectedShape;
	}

	public ArrayList<Shape> getSelectedShapes() {
		return selectedShapes;
	}

	public void setSelectedShapes(ArrayList<Shape> selectedShapes) {
		this.selectedShapes = selectedShapes;
	}

	public void setEdgeColor(Color color) {
		this.edgeColor = color;
	}

	public void setFillColor(Color color) {
		this.fillColor = color;
	}

	public Color getEdgeColor() {
		return edgeColor;
	}

	public Color getFillColor() {
		return fillColor;
	}
	
	public void setLogLoadStrategy(CommandLogLoadStrategy strategy) {
	    this.logLoadStrategy = strategy;
	}


	// observer
	public SelectionStateConversion getSelectionStateConverter() {
		return selectionStateConversion;
	}
	
	public void saveLogToFile(String path) {
	    CommandLogStr strategy = new CommandLogTxtFileStrategy();
	    String logText = frame.getLogText();
	    strategy.saveLog(logText, path);
	}
	
	

	public void saveLogToFile() {
	    JFileChooser chooser = new JFileChooser();
	    if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
	        saveLogToFile(chooser.getSelectedFile().getAbsolutePath());
	    }
	}


		public void saveDrawing() {
	    JFileChooser chooser = new JFileChooser();
	    if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
	        DrawingSaveStrategy strategy = new DrawingSerializationStrategy();
	        strategy.save(model.getShapes(),
	                      chooser.getSelectedFile().getAbsolutePath());
	    }
	}

		public String loadLog(String path) {
		    return logLoadStrategy.loadLog(path);
		}
		
		public void executeLogLine(String line) {

		    if (line.trim().isEmpty()) return;
		    
		    if (line.startsWith("Deselected Shape:")) {
		        flushLastCommand(true);
		    }

		    
		    if (line.startsWith("Selected Shape:")
		    	     || line.startsWith("Deselected Shape:")
		    	     || line.startsWith("Deleted Shape:")
		    	  //   || line.startsWith("Deleted Multiple Shapes:")
		        	 || line.startsWith("Z-Order:")) {


		    	    Command cmd = commandFactory.create(line, model);
		    	    if (cmd != null) {
		    	        cmd.execute();
		    	        frame.appendLog(line);
		    	        frame.repaint();
		    	    }
		    	    return;
		    	}



		    boolean isCommandStart =
		            line.startsWith("Added Shape:")
		         || line.startsWith("Modified")
		         || line.startsWith("Z-Order:")
		         || line.startsWith("Undo:")
		    || line.startsWith("Deleted Multiple Shapes:");


		    if (isCommandStart) {
		        // ako smo skupljali prethodnu komandu – završi je
				/*
				 * if (collecting) { System.out.println("COMMAND BLOCK:\n" +
				 * currentCommand.toString()); currentCommand.setLength(0); }
				 */
		    	if (collecting) {
		    	    flushLastCommand(true);
		    	}

		        collecting = true;
		    }

		    if (collecting) {
		        currentCommand.append(line).append("\n");
		    }
		}
		public void flushLastCommand(boolean execute) {

		    if (currentCommand.length() == 0) {
		        collecting = false;
		        return;
		    }

		    if (!execute) {
		        currentCommand.setLength(0);
		        collecting = false;
		        return;
		    }

		    String commandBlock = currentCommand.toString().trim();
		    currentCommand.setLength(0);
		    collecting = false;

		    Command cmd = commandFactory.create(commandBlock, model);
		    if (cmd != null) {
		        cmd.execute();
		        frame.appendLog(commandBlock);
		        frame.repaint();
		    }
		}
		
		public void loadAndExecuteLog(String path) {
		    String text = loadLog(path);          // učita fajl
		    String[] lines = text.split("\\R");   // podeli na linije

		    for (String line : lines) {
		        executeLogLine(line);
		        flushLastCommand(true);


		        if (line.startsWith("Added Shape:")
		            || line.startsWith("Selected Shape:")
		            || line.startsWith("Deselected Shape:")) {

		            flushLastCommand(true);
		        }
		    }
		}
		
		public void loadDrawing() {

		    JFileChooser chooser = new JFileChooser();
		    chooser.setFileFilter(
		        new FileNameExtensionFilter("Serialized drawing", "ser")
		    );

		    if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION)
		        return;

		    DrawingSerializationLoadStrategy loader =
		            new DrawingSerializationLoadStrategy();

		    ArrayList<Shape> loadedShapes =
		            loader.load(chooser.getSelectedFile().getPath());

		    if (loadedShapes == null)
		        return;

		    model.getShapes().clear();
		    model.getShapes().addAll(loadedShapes);

		    frame.repaint();
		}


	public DrawingModel getModel() {
	    return this.model;
	}



}