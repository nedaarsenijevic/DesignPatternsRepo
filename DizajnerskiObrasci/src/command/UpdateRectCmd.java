package command;

import geometry.Point;
import geometry.Rectangle;

public class UpdateRectCmd implements Command {

	private Rectangle rectangle;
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
