package command;

import geometry.Circle;
import geometry.Point;

public class UpdateCircleCmd implements Command{

	private Circle circle;
	private Circle newCircle;
	private Circle tempCircle = new Circle();
	
	public UpdateCircleCmd(Circle circle, Circle newCircle)
	{
		this.circle = circle;
		this.newCircle = newCircle;
	}
		
	@Override
	public void execute() {
		try {
	        // Sačuvaj trenutne vrednosti kruga
	        tempCircle.getCenter().setX(circle.getCenter().getX());
	        tempCircle.getCenter().setY(circle.getCenter().getY());
	        
	        tempCircle.setRadius(circle.getRadius()); // Ova linija može da baci Exception
	        
	        tempCircle.setColor(circle.getColor());
	        tempCircle.setFillColor(circle.getFillColor());

	        circle.getCenter().setX(newCircle.getCenter().getX());
	        circle.getCenter().setY(newCircle.getCenter().getY());
	        circle.setRadius(newCircle.getRadius()); 
	        circle.setColor(newCircle.getColor());
	        circle.setFillColor(newCircle.getFillColor());
	        
	    } catch (Exception e) {
	        System.out.println("Error setting radius" + e.getMessage());
	    }
	}

	@Override
	public void unexecute() {
		try {
		// TODO Auto-generated method stub
		circle.getCenter().setX(tempCircle.getCenter().getX());
		circle.getCenter().setY(tempCircle.getCenter().getY());
		circle.setRadius(tempCircle.getRadius());
		circle.setColor(tempCircle.getColor());
		circle.setFillColor(tempCircle.getFillColor());
	} catch (Exception e) {
		System.out.println("Error setting radius" + e.getMessage());
	}
		
	}
}
