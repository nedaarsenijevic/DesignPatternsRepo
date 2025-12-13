package command;

import java.util.List;
import geometry.Shape;

public class SelectCmd implements Command {

    private Shape shape;
    private List<Shape> selectedShapes;

    public SelectCmd(Shape shape, List<Shape> selectedShapes) {
        this.shape = shape;
        this.selectedShapes = selectedShapes;
    }

    @Override
    public void execute() {
        if (!selectedShapes.contains(shape)) {
            shape.setSelected(true);
            selectedShapes.add(shape);
        }
    }

    @Override
    public void unexecute() {
        shape.setSelected(false);
        selectedShapes.remove(shape);
    }

    @Override
    public String toString() {
        return "Selected Shape: " + shape.toString();
    }
}
