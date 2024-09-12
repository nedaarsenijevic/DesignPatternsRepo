package command;

import geometry.Donut;
import geometry.Point;

public class UpdateDonutCmd implements Command{

	private Donut donut;
	private Donut newDonut;
	private Donut tempDonut;
	
	
	public UpdateDonutCmd(Donut donut, Donut newDonut) {
		this.donut = donut;
		this.newDonut = newDonut;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		try {
		tempDonut = new Donut(
		new Point(donut.getCenter().getX(), donut.getCenter().getY()),
		donut.getRadius(),
		donut.getInnerRadius(),
		donut.getColor(),
		donut.getFillColor()
		);
		
		donut.getCenter().setX(newDonut.getCenter().getX());
		donut.getCenter().setY(newDonut.getCenter().getY());
		donut.setRadius(newDonut.getRadius());
		donut.setInnerRadius(newDonut.getInnerRadius());
		donut.setColor(newDonut.getColor());
		donut.setFillColor(newDonut.getFillColor());
		 } catch (Exception e) {
			System.out.println("Error setting radius" + e.getMessage());
		}
		
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		try {
		donut.getCenter().setX(tempDonut.getCenter().getX());
		donut.getCenter().setY(tempDonut.getCenter().getY());
		donut.setRadius(tempDonut.getRadius());
		donut.setInnerRadius(tempDonut.getInnerRadius());
		donut.setColor(tempDonut.getColor());
		donut.setFillColor(tempDonut.getFillColor());
	} catch (Exception e) {
		System.out.println("Error setting radius" + e.getMessage());
	}
		
	}

}
