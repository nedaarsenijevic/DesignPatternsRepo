package command;

import geometry.Shape;
import mvc.DrawingModel;

public class RemoveShapeCmd implements Command {
	
	private Shape shape;
	private DrawingModel model;

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		model.remove(shape);
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		model.add(shape);
		
	}

}
