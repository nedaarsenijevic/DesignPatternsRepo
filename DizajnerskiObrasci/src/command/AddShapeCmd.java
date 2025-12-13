package command;

import geometry.Shape;
import mvc.DrawingModel;

public class AddShapeCmd implements Command {

	private Shape shape;
	private DrawingModel model;
	private boolean undoMode;
	
	public AddShapeCmd(Shape shape, DrawingModel model)
	{
		this.shape = shape;
		this.model = model;	
	}
	
	@Override
	public void execute() {
		model.add(shape);
		undoMode = false;

	}

	@Override
	public void unexecute() {
		model.remove(shape);
		undoMode = true;

	}

	@Override
	public String toString() {
	    if (undoMode) {
	        return "Removed Shape: " + shape;
	    }
	    return "Added Shape: " + shape;
	}


}
