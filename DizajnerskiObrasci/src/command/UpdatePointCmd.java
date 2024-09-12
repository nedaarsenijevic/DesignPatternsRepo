package command;

import geometry.Point;

public class UpdatePointCmd implements Command {

	private Point point;
	private Point newPoint;
	private Point tempPoint = new Point();
	
	public UpdatePointCmd(Point point, Point newPoint)
	{
		this.point = point;
		this.newPoint = newPoint;
	}
	
	
	@Override
	public void execute() {
		// TODO Auto-generated method stub
		tempPoint.setX(point.getX());
		tempPoint.setY(point.getY());
		tempPoint.setColor(point.getColor());
		
		point.setX(newPoint.getX());
		point.setY(newPoint.getY());
		point.setColor(newPoint.getColor());
		
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		
		point.setX(tempPoint.getX());
		point.setY(tempPoint.getY());
		
	}

}
