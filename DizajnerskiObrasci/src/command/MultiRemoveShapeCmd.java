package command;

import java.util.ArrayList;

import geometry.Shape;
import mvc.DrawingModel;

public class MultiRemoveShapeCmd implements Command {
	
	private ArrayList<Shape> deletedShapes;
	private DrawingModel model;
	private ArrayList<Integer> index = new ArrayList<>();
	
	

	public MultiRemoveShapeCmd(ArrayList<Shape> deletedShapes, DrawingModel model) {
		this.deletedShapes = new ArrayList<>(deletedShapes);
		this.model = model;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		index.clear();
		for (Shape shape : deletedShapes)
		{
			index.add(model.getShapes().indexOf(shape));
			model.remove(shape);
		}
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		for(int i=0; i < deletedShapes.size(); i++)
		{
			model.getShapes().add(index.get(i), deletedShapes.get(i));
		}
		
	}

}
