package command;

import geometry.Donut;
import geometry.Point;
import geometry.Shape;

public class UpdateDonutCmd extends UpdateShapeCmd {

	public UpdateDonutCmd(Shape originalShape, Shape newState) {
		super(originalShape, newState);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected Shape cloneShape(Shape shape) {
		// TODO Auto-generated method stub
		 Donut d = (Donut) shape;
	        try {
	            return new Donut(
	                new Point(d.getCenter().getX(), d.getCenter().getY()),
	                d.getRadius(),
	                d.getInnerRadius(),
	                d.getColor(),
	                d.getFillColor()
	            );
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	}

	@Override
	protected void applyState(Shape target, Shape source) {
		// TODO Auto-generated method stub
		Donut t = (Donut) target;
        Donut s = (Donut) source;

        t.getCenter().setX(s.getCenter().getX());
        t.getCenter().setY(s.getCenter().getY());

        try {
            t.setRadius(s.getRadius());
            t.setInnerRadius(s.getInnerRadius());
        } catch (Exception e) {
            e.printStackTrace();
        }

        t.setColor(s.getColor());
        t.setFillColor(s.getFillColor());
    }
	
	@Override
	public String toString() {

	    if (undoMode) {
	        return "Donut reverted to previous state:\n" +
	               "FROM: " + newState + "\n" +
	               "TO:   " + oldState;
	    }

	    if (redoMode) {
	        return "Donut re-applied to modified state:\n" +
	               "OLD: " + oldState + "\n" +
	               "NEW: " + newState;
	    }

	    return "Modified Donut:\n" +
	           "OLD: " + oldState + "\n" +
	           "NEW: " + newState;
	}


		
}

	/*
	 * private Donut donut; private Donut newDonut; private Donut tempDonut;
	 * 
	 * 
	 * public UpdateDonutCmd(Donut donut, Donut newDonut) { this.donut = donut;
	 * this.newDonut = newDonut; }
	 * 
	 * @Override public void execute() { // TODO Auto-generated method stub try {
	 * tempDonut = new Donut( new Point(donut.getCenter().getX(),
	 * donut.getCenter().getY()), donut.getRadius(), donut.getInnerRadius(),
	 * donut.getColor(), donut.getFillColor() );
	 * 
	 * donut.getCenter().setX(newDonut.getCenter().getX());
	 * donut.getCenter().setY(newDonut.getCenter().getY());
	 * donut.setRadius(newDonut.getRadius());
	 * donut.setInnerRadius(newDonut.getInnerRadius());
	 * donut.setColor(newDonut.getColor());
	 * donut.setFillColor(newDonut.getFillColor()); } catch (Exception e) {
	 * System.out.println("Error setting radius" + e.getMessage()); }
	 * 
	 * 
	 * }
	 * 
	 * @Override public void unexecute() { // TODO Auto-generated method stub try {
	 * donut.getCenter().setX(tempDonut.getCenter().getX());
	 * donut.getCenter().setY(tempDonut.getCenter().getY());
	 * donut.setRadius(tempDonut.getRadius());
	 * donut.setInnerRadius(tempDonut.getInnerRadius());
	 * donut.setColor(tempDonut.getColor());
	 * donut.setFillColor(tempDonut.getFillColor()); } catch (Exception e) {
	 * System.out.println("Error setting radius" + e.getMessage()); }
	 * 
	 * }
	 */

