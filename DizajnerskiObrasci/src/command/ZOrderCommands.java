package command;

import geometry.Shape;
import mvc.DrawingModel;

public class ZOrderCommands implements Command{
	
	private DrawingModel model;
	private Shape shape;
	private ZOrderAction action;
	
	private int oldIndex;
	private int newIndex;
	
	public boolean undoMode = false;
	public boolean redoMode = false;

	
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
		
		undoMode = false;
		redoMode = false;

		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		model.getShapes().remove(shape);
        model.getShapes().add(oldIndex, shape);	
        undoMode = true;
        redoMode = false;

	}
	
	@Override
	public String toString() {

	    String info = shape.toString();

	    // UNDO
	    if (undoMode) {
	        return "Undo Z-Order: " + action.getActionName() +
	               "\nShape: " + info +
	               "\nFROM index: " + newIndex +
	               "\nTO index: " + oldIndex;
	    }

	    // REDO
	    if (redoMode) {
	        return "Redo Z-Order: " + action.getActionName() +
	               "\nShape: " + info +
	               "\nFROM index: " + oldIndex +
	               "\nTO index: " + newIndex;
	    }

	    // NORMAL EXECUTE
	    return "Z-Order: " + action.getActionName() +
	           "\nShape: " + info +
	           "\nFROM index: " + oldIndex +
	           "\nTO index: " + newIndex;
	}


}
