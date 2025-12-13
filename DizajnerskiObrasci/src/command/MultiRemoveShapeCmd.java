package command;

import java.util.ArrayList;

import geometry.Shape;
import mvc.DrawingModel;

public class MultiRemoveShapeCmd implements Command {
	
	private ArrayList<Shape> deletedShapes;
	private DrawingModel model;
	private ArrayList<Integer> index = new ArrayList<>();
	private boolean undoMode;
	
	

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
			undoMode = false;

		}
		
	}

	@Override
	public void unexecute() {
	    for(int i = deletedShapes.size() - 1; i >= 0; i--) {
	        model.getShapes().add(index.get(i), deletedShapes.get(i));
	        undoMode = true;
	    }
	}

	
	/*
	 * @Override public String toString() { StringBuilder sb = new StringBuilder();
	 * 
	 * sb.append("Deleted Multiple Shapes: ") .append(deletedShapes.size())
	 * .append("\n");
	 * 
	 * for (int i = 0; i < deletedShapes.size(); i++) { sb.append((i + 1))
	 * .append(") ") .append(deletedShapes.get(i).toString());
	 * 
	 * if (i < deletedShapes.size() - 1) sb.append("\n"); }
	 * 
	 * return sb.toString(); }
	 */
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();

	    if (!undoMode) {
	        sb.append("Deleted Multiple Shapes: ").append(deletedShapes.size());
	    } else {
	        sb.append("Restored Multiple Shapes: ").append(deletedShapes.size());
	    }

	    for (int i = 0; i < deletedShapes.size(); i++) {
	        sb.append("\n").append(i + 1).append(") ").append(deletedShapes.get(i));
	    }

	    return sb.toString();
	}



}