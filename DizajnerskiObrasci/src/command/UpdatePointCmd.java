package command;

import geometry.Point;
import geometry.Shape;

public class UpdatePointCmd extends UpdateShapeCmd  {

//	private Point point;
//	private Point newPoint;
//	private Point tempPoint = new Point();
	
	public UpdatePointCmd(Point original, Point newState)
	{
        super(original, newState);
	}
	
	
	/*
	 * @Override public void execute() { // TODO Auto-generated method stub
	 * tempPoint.setX(point.getX()); tempPoint.setY(point.getY());
	 * tempPoint.setColor(point.getColor());
	 * 
	 * point.setX(newPoint.getX()); point.setY(newPoint.getY());
	 * point.setColor(newPoint.getColor());
	 * 
	 * 
	 * }
	 */

	@Override
	protected Shape cloneShape(Shape shape) {
		// TODO Auto-generated method stub
		 Point p = (Point) shape;
	     return new Point(p.getX(), p.getY(), p.getColor());
	}


	@Override
	protected void applyState(Shape target, Shape source) {
		 Point t = (Point) target;
	        Point s = (Point) source;

	        t.setX(s.getX());
	        t.setY(s.getY());
	        t.setColor(s.getColor());
	}

	@Override
	public String toString() {
	    return "Modified Point:\n" +
	           "OLD: " + oldState.toString() + "\n" +
	           "NEW: " + newState.toString();
	}

}
