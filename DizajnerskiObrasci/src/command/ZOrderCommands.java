package command;

import geometry.Shape;
import mvc.DrawingModel;

public class ZOrderCommands implements Command{
	
	private DrawingModel model;
	private Shape shape;
	private ZOrderAction action;
	
	private int oldIndex;
	private int newIndex;
	
	public ZOrderCommands(DrawingModel model, Shape shape, ZOrderAction action)
	{
		this.model = model;
		this.shape = shape;
		this.action = action;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		oldIndex = model.getShapes().indexOf(shape);
		
		switch(action)
		{
			case TO_FRONT:
				newIndex = oldIndex + 1;
				break;
				
			case TO_BACK:
				newIndex = oldIndex - 1;
				break;
				
			case BRING_TO_FRONT:
				newIndex = model.getShapes().size() - 1;
				break;
				
			case BRING_TO_BACK:
				newIndex = 0;
				break;
		}
		
		model.getShapes().remove(shape);
		model.getShapes().add(newIndex, shape);
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		model.getShapes().remove(shape);
        model.getShapes().add(oldIndex, shape);	
		
	}
	
	public String toString()
	{
		return "ZOrder: " + action.getActionName() + " " + shape.toString();
	}

}
