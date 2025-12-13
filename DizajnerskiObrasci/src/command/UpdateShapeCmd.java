package command;

import geometry.Shape;

public abstract class UpdateShapeCmd implements Command {

	protected Shape originalShape;
	protected Shape newState;         // novo stanje (iz dijaloga)
	protected Shape oldState;   
	
	protected boolean undoMode = false;
	public boolean redoMode;

	
	public UpdateShapeCmd(Shape originalShape, Shape providedNewState) {
		
        this.originalShape = originalShape;
        this.newState = cloneShape(providedNewState);
     
    }
	
    protected abstract Shape cloneShape(Shape shape);
    protected abstract void applyState(Shape target, Shape source);


	@Override
	public void execute() {
		
		oldState = cloneShape(originalShape);  
		applyState(originalShape, newState);  
		undoMode = false;

	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
        applyState(originalShape, oldState);  
        undoMode = true;

		
	}
	
	
	
}
