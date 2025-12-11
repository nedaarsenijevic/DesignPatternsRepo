package mvc;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JOptionPane;

import command.AddShapeCmd;
import command.Command;
import command.HistoryCommand;
import command.MultiRemoveShapeCmd;
import command.RemoveShapeCmd;
import command.UpdateCircleCmd;
import command.UpdateLineCmd;
import command.UpdatePointCmd;
import command.UpdateRectCmd;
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
import observer.SelectionButtonsObserver;
import observer.SelectionStateConversion;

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


	public DrawingController(DrawingModel model, DrawingFrame frame) {
		this.model = model;
		this.frame = frame;
		
		//observer
		 SelectionButtonsObserver buttonObserver = new SelectionButtonsObserver(frame);
		 selectionStateConversion.addListener(buttonObserver);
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
		                selectedShapes.remove(newShape);
		                newShape.setSelected(false);
		                //PROVERITI
		                frame.appendLog("Deselected Shape: " + newShape.toString()); 
		            } else {
		                selectedShapes.add(newShape);
		                newShape.setSelected(true);
		                //log
		                frame.appendLog("Selected Shape: " + newShape.toString());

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
		    
		    //observer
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
				//ostatak je dodat kad sam krenula da radim command sa history kalsom
				history.push(addCircle);
				frame.appendLog(addCircle.toString());
				//model.add(dlgDonut.getDonut());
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
				//model.add(dlgDonut.getDonut());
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
				//model.add(dlgRectangle.getRectangle());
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

				    //model.add(dlgHexagonAdapter.getHexagon());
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
				//model.add(dlgPoint.getPoint());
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
		if(selectedShape != null)
			selectedShape.setSelected(true);
		frame.repaint();
	}

	private void select(Point e) {
		Iterator<Shape> it = model.getShapes().iterator();
		while (it.hasNext()) {
//			shape = it.next();
			if(it.next().contains(e.getX(), e.getY())) {
				selectedShape = it.next();
			}
		}
	}

	public void modify() {
	    int i = frame.getView().getSelected();
	    if (i == -1) {
	        JOptionPane.showMessageDialog(null, "Select an object first", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    Shape shape = frame.getView().getShape(i);

	    if (shape instanceof Point) 
	    {
	        DlgPoint dlgPoint = new DlgPoint();
	        dlgPoint.setPoint((Point) shape);
	        dlgPoint.setVisible(true);

	        if (dlgPoint.getPoint() != null) 
	        {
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
	    } 
	    else if (shape instanceof Line) {
	    	
	    	DlgLine dlgLine = new DlgLine();
	        dlgLine.setLine(((Line) shape).getStartPoint(), ((Line) shape).getEndPoint());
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
	        } 
	    	else if (shape instanceof Rectangle) 
	        {
	            DlgRectangle dlgRectangle = new DlgRectangle();
	            dlgRectangle.setRectangle((Rectangle) shape);  
	            dlgRectangle.setVisible(true);
	            
	            Rectangle updatedRect = dlgRectangle.getRectangle();

	        if (updatedRect != null) {
	        	   UpdateRectCmd updateRectCmd = new UpdateRectCmd((Rectangle) shape, updatedRect);
	               updateRectCmd.execute();
	               history.push(updateRectCmd);
	               frame.appendLog(updateRectCmd.toString());  
	               frame.getView().repaint(); }	
	        } 
	    

	    	else if (shape instanceof HexagonAdapter) 
	        {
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

	        if (updatedDonut != null) 
	        {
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
	        }
	        else if (shape instanceof Circle) 
	        {
	        DlgCircle dlgCircle = new DlgCircle();
	        dlgCircle.setCircle((Circle) shape);
	        dlgCircle.setVisible(true);
	       
	        Circle updatedCircle = dlgCircle.getCircle();

	        if (updatedCircle != null) 
	        {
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
	
	public void undo()
	{
		if(history.canUndo())
		{
			Command cmd = history.popUndo();
			cmd.unexecute();
			frame.appendLog("Undo: " + cmd.toString());
			history.pushRedo(cmd);
			frame.repaint();
		}
	}
	
	public void redo()
	{
		if(history.canRedo())
		{
			Command cmd = history.popRedo();
			cmd.execute();
			frame.appendLog("Redo: " + cmd.toString());
			history.pushUndo(cmd);
			frame.repaint();
		}
	}
	
	public void toFront() {
		int i = frame.getView().getSelected();
		if (i == -1) return;
		
		Shape shape = model.getShapes().get(i);
		
		if(i == model.getShapes().size() - 1) return;
		
		ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.TO_FRONT);
		cmd.execute();
		history.push(cmd);
		frame.appendLog(cmd.toString());
		frame.repaint();
	}
	
	public void toBack()
	{
		int i = frame.getView().getSelected();
	    if (i == -1) return;

	    Shape shape = model.getShapes().get(i);

	    if (i == 0) return;

	    ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.TO_BACK);
	    cmd.execute();
	    history.push(cmd);
		frame.appendLog(cmd.toString());
	    frame.repaint();
	}

	public void bringToFront() {
	    int i = frame.getView().getSelected();
	    if (i == -1) return;

	    Shape shape = model.getShapes().get(i);

	    if (i == model.getShapes().size() - 1) return;

	    ZOrderCommands cmd = new ZOrderCommands(model, shape, ZOrderAction.BRING_TO_FRONT);
	    cmd.execute();
	    history.push(cmd);
		frame.appendLog(cmd.toString());
	    frame.repaint();
	}

	public void bringToBack() {
	    int i = frame.getView().getSelected();
	    if (i == -1) return;

	    Shape shape = model.getShapes().get(i);

	    if (i == 0) return;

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

	//observer
	public SelectionStateConversion getSelectionStateConverter() {
	    return selectionStateConversion;
	}


	
}