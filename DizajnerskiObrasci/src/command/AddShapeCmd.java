package command;

import geometry.Shape;
import mvc.DrawingModel;

public class AddShapeCmd implements Command {

	private Shape shape;
	private DrawingModel model;
	
	public AddShapeCmd(Shape shpae, DrawingModel model)
	{
		this.shape = shape;
		this.model = model;	
	}
	
	@Override
	public void execute() {
		// TODO Auto-generated method stub
		model.add(shape);	
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		model.remove(shape);
		
	}

	
	
}
