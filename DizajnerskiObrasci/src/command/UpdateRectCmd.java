package command;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

public class UpdateRectCmd extends UpdateShapeCmd {

	public UpdateRectCmd(Shape originalShape, Shape newState) {
		super(originalShape, newState);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected Shape cloneShape(Shape shape) {
		// TODO Auto-generated method stub
		 Rectangle r = (Rectangle) shape;

	        return new Rectangle(
	            new Point(r.getUpperLeft().getX(), r.getUpperLeft().getY()),
	            r.getWidth(),
	            r.getHeight(),
	            r.getColor(),
	            r.getFillColor()
	        );
	}

	@Override
	protected void applyState(Shape target, Shape source) {
		// TODO Auto-generated method stub
		  Rectangle t = (Rectangle) target;
	        Rectangle s = (Rectangle) source;

	        t.getUpperLeft().setX(s.getUpperLeft().getX());
	        t.getUpperLeft().setY(s.getUpperLeft().getY());
	        t.setWidth(s.getWidth());
	        t.setHeight(s.getHeight());
	        t.setColor(s.getColor());
	        t.setFillColor(s.getFillColor());
		
	}
	
	
	@Override
	public String toString() {

	    if (undoMode) {
	        // UNDO
	        return "Rectangle reverted to previous state:\n" +
	               "FROM: " + newState + "\n" +
	               "TO:   " + oldState;
	    }

	    if (redoMode) {
	        // REDO
	        return "Rectangle re-applied to modified state:\n" +
	               "OLD: " + oldState + "\n" +
	               "NEW: " + newState;
	    }

	    // EXECUTE – prva modifikacija
	    return "Modified Rectangle:\n" +
	           "OLD: " + oldState + "\n" +
	           "NEW: " + newState;
	}



	
	
}
	/*private Rectangle rectangle;
	private Rectangle newRect;
	private Rectangle tempRect;
	
	
	
	public UpdateRectCmd(Rectangle rectangle, Rectangle newRect) {
		this.rectangle = rectangle;
		this.newRect = newRect;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
	tempRect = new Rectangle(
	new Point(rectangle.getUpperLeft().getX(), rectangle.getUpperLeft().getY()),
	rectangle.getWidth(), 
	rectangle.getHeight(), 
	rectangle.getColor(), 
	rectangle.getFillColor()
	);
	
	rectangle.getUpperLeft().setX(newRect.getUpperLeft().getX());
	rectangle.getUpperLeft().setY(newRect.getUpperLeft().getY());
	rectangle.setWidth(newRect.getWidth());
	rectangle.setHeight(newRect.getHeight());
	rectangle.setColor(newRect.getColor());
	rectangle.setFillColor(newRect.getFillColor());
	
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		rectangle.getUpperLeft().setX(tempRect.getUpperLeft().getX());
		rectangle.getUpperLeft().setY(tempRect.getUpperLeft().getY());
		rectangle.setHeight(tempRect.getHeight());
		rectangle.setWidth(tempRect.getWidth());
		rectangle.setColor(tempRect.getColor());
		rectangle.setFillColor(tempRect.getFillColor());
		
	}

}
*/