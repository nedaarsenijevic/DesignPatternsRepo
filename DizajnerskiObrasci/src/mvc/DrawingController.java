package mvc;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JOptionPane;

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

public class DrawingController {

	DrawingModel model;
	DrawingFrame frame;
	Shape selectedShape;
	ArrayList<Shape> selectedShapes = new ArrayList<>();

	private Point startPoint;
	private Color edgeColor;
	private Color fillColor;

	public DrawingController(DrawingModel model, DrawingFrame frame) {
		this.model = model;
		this.frame = frame;
	}

	public void delete(ActionEvent e) {
		if (!model.getShapes().isEmpty()) {
			if (JOptionPane.showConfirmDialog(null, "Do you really want to delete selected object?", "Yes",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0) {
				model.getShapes().removeAll(selectedShapes);
				selectedShapes.clear();
				frame.repaint();
			}
			else 
			{
				JOptionPane.showMessageDialog(null, "No Shapes selected", "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	public void mouseClicked(MouseEvent e) {
		
		Point clickPosition = new Point(e.getX(), e.getY());

		if (frame.getTglbtnSelect().isSelected()) {
		    boolean shapeSelected = false; // flag da proverimo da li je neki oblik selektovan

		    Iterator<Shape> it = model.getShapes().iterator();
		    while (it.hasNext()) {
		        Shape newShape = it.next();
		        if (newShape.contains(e.getX(), e.getY())) {
		            shapeSelected = true; // ako je klik unutar nekog oblika, postavi flag na true

		            if (selectedShapes.contains(newShape)) {
		                selectedShapes.remove(newShape);
		                newShape.setSelected(false);
		            } else {
		                selectedShapes.add(newShape);
		                newShape.setSelected(true);
		            }

		            System.out.println("Selected shapes are: " + selectedShapes.size());
		        }
		    }

		    // Ako nijedan oblik nije selektovan (kliknuto je na prazan prostor), deselektuj sve
		    if (!shapeSelected) {
		        for (Shape shape : model.getShapes()) {
		            shape.setSelected(false); // deselectuj oblik
		        }
		        selectedShapes.clear(); // očisti listu selektovanih oblika
		        System.out.println("All shapes deselected.");
		    }
		}

	   
	 		
		if (frame.getTglbtnCircle().isSelected()) {
			DlgCircle dlgCircle = new DlgCircle();
			dlgCircle.setPoint(clickPosition);
			dlgCircle.setColors(edgeColor, fillColor);
			dlgCircle.setVisible(true);

			if (dlgCircle.getCircle() != null) {
				model.add(dlgCircle.getCircle());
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
				model.add(dlgDonut.getDonut());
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
				model.add(dlgRectangle.getRectangle());
				frame.getView().repaint();
				// pnlDrawing.addShape(dlgRectangle.getRectangle());
			}
			return;
		}
		
//		if (frame.getTglbtnHexagon().isSelected()) {
//			DlgHexagon dlgHexagon = new DlgHexagon();
//			dlgHexagon.setPoint(clickPosition);
//			dlgHexagon.setColors(edgeColor, fillColor);
//			dlgHexagon.setVisible(true);
//
//			if (dlgHexagon.getHexagon() != null) {
//				model.add(dlgHexagon.getHexagon());
//				frame.getView().repaint();
//				// pnlDrawing.addShape(dlgRectangle.getRectangle());
//			}
//			return;
//		}

		if (frame.getTglbtnPoint().isSelected()) {
			DlgPoint dlgPoint = new DlgPoint();
			dlgPoint.setPoint(clickPosition);
			dlgPoint.setColor(edgeColor);
			dlgPoint.setVisible(true);

			if (dlgPoint.getPoint() != null) {
				model.add(dlgPoint.getPoint());
				frame.repaint();
			}
			return;
		}

		if (frame.getTglbtnLine().isSelected()) {
			if (startPoint != null) {
				DlgLine dlgLine = new DlgLine();
				dlgLine.setLine(startPoint, clickPosition);
				dlgLine.setColor(edgeColor);
				dlgLine.setVisible(true);

				if (dlgLine.getLine() != null) {
					model.add(dlgLine.getLine());
					frame.repaint();
				}
				startPoint = null;
				return;
			} else {
				startPoint = clickPosition;
				return;
			}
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
	            ((Point) shape).setX(dlgPoint.getPoint().getX());
	            ((Point) shape).setY(dlgPoint.getPoint().getY());
	            shape.setColor(dlgPoint.getPoint().getColor());
	        }
	    } 
	    else if (shape instanceof Line) {
	        DlgLine dlgLine = new DlgLine();
	        dlgLine.setLine(((Line) shape).getStartPoint(), ((Line) shape).getEndPoint());
	        dlgLine.setVisible(true);
	        Line line = dlgLine.getLine();

	        if (line != null) {
	            ((Line) shape).setStartPoint(line.getStartPoint());
	            ((Line) shape).setEndPoint(line.getEndPoint());
	            shape.setColor(line.getColor());
	        }
	        } else if (shape instanceof Rectangle) 
	        {
	        DlgRectangle dlgRectangle = new DlgRectangle();
	        dlgRectangle.setRectangle((Rectangle) shape);
	        dlgRectangle.setVisible(true);
	        Rectangle rect = dlgRectangle.getRectangle();

	        if (rect != null) {
	            ((Rectangle) shape).setUpperLeft(rect.getUpperLeft());
	            ((Rectangle) shape).setWidth(rect.getWidth());
	            ((Rectangle) shape).setHeight(rect.getHeight());
	            shape.setColor(rect.getColor());
	            ((Rectangle) shape).setFillColor(rect.getFillColor());
	        }
	        } else if (shape instanceof Donut) 
	        {
	        DlgDonut dlgDonut = new DlgDonut();
	        dlgDonut.setDonut((Donut) shape);
	        dlgDonut.setVisible(true);
	        Donut donut = dlgDonut.getDonut();

	        if (donut != null) 
	        {
	            ((Donut) shape).setCenter(donut.getCenter());
	            try {
	                ((Donut) shape).setRadius(donut.getRadius());
	            } catch (Exception e1) {
	                e1.printStackTrace();
	            }
	            ((Donut) shape).setInnerRadius(donut.getInnerRadius());
	            shape.setColor(donut.getColor());
	            ((Donut) shape).setFillColor(donut.getFillColor());
	        }
	        } else if (shape instanceof Circle) 
	        {
	        DlgCircle dlgCircle = new DlgCircle();
	        dlgCircle.setCircle((Circle) shape);
	        dlgCircle.setVisible(true);
	        Circle circle = dlgCircle.getCircle();

	        if (circle != null) 
	        {
	            ((Circle) shape).setCenter(circle.getCenter());
	            try {
	                ((Circle) shape).setRadius(circle.getRadius());
	            } catch (Exception e1) {
	                e1.printStackTrace();
	            }
	            shape.setColor(circle.getColor());
	            ((Circle) shape).setFillColor(circle.getFillColor());
	        }
	    }

	    frame.getView().repaint();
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
	
	

	
}
