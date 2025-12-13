package command;

import geometry.Circle;
import geometry.Point;
import geometry.Shape;

public class UpdateCircleCmd extends UpdateShapeCmd {

	private Circle circle;
	private Circle newCircle;
	private Circle tempCircle = new Circle();
	
	 public UpdateCircleCmd(Circle original, Circle newState) 
	 {
	        super(original, newState);
	 }

	 @Override
	 protected Shape cloneShape(Shape shape) {
		 Circle c = (Circle) shape;
	        return new Circle(
	            new Point(c.getCenter().getX(), c.getCenter().getY()),
	            c.getRadius(),
	            c.getColor(),
	            c.getFillColor()
	        );
	 }

	 @Override
	 protected void applyState(Shape target, Shape source) {
		// TODO Auto-generated method stub
		 Circle t = (Circle) target;
		    Circle s = (Circle) source;

		    t.getCenter().setX(s.getCenter().getX());
		    t.getCenter().setY(s.getCenter().getY());

		    try {
		        t.setRadius(s.getRadius());
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    t.setColor(s.getColor());
		    t.setFillColor(s.getFillColor());
		
	 }
	 
	 @Override
	 public String toString() {

	     if (undoMode) {
	         return "Circle reverted to previous state:\n" +
	                "FROM: " + newState + "\n" +
	                "TO:   " + oldState;
	     }

	     if (redoMode) {
	         return "Circle re-applied to modified state:\n" +
	                "OLD: " + oldState + "\n" +
	                "NEW: " + newState;
	     }

	     return "Modified Circle:\n" +
	            "OLD: " + oldState + "\n" +
	            "NEW: " + newState;
	 }


		
		/*
		 * @Override public void execute() { try { // Sačuvaj trenutne vrednosti kruga
		 * tempCircle.getCenter().setX(circle.getCenter().getX());
		 * tempCircle.getCenter().setY(circle.getCenter().getY());
		 * 
		 * tempCircle.setRadius(circle.getRadius()); // Ova linija može da baci
		 * Exception
		 * 
		 * tempCircle.setColor(circle.getColor());
		 * tempCircle.setFillColor(circle.getFillColor());
		 * 
		 * circle.getCenter().setX(newCircle.getCenter().getX());
		 * circle.getCenter().setY(newCircle.getCenter().getY());
		 * circle.setRadius(newCircle.getRadius());
		 * circle.setColor(newCircle.getColor());
		 * circle.setFillColor(newCircle.getFillColor());
		 * 
		 * } catch (Exception e) { System.out.println("Error setting radius" +
		 * e.getMessage()); } }
		 */

		/*
		 * @Override public void unexecute() { try { // TODO Auto-generated method stub
		 * circle.getCenter().setX(tempCircle.getCenter().getX());
		 * circle.getCenter().setY(tempCircle.getCenter().getY());
		 * circle.setRadius(tempCircle.getRadius());
		 * circle.setColor(tempCircle.getColor());
		 * circle.setFillColor(tempCircle.getFillColor()); } catch (Exception e) {
		 * System.out.println("Error setting radius" + e.getMessage()); }
		 * 
		 * }
		 */
}
