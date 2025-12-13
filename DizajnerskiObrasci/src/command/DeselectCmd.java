package command;

import java.util.List;
import geometry.Shape;

public class DeselectCmd implements Command {

    private Shape shape;
    private List<Shape> selectedShapes;

    public DeselectCmd(Shape shape, List<Shape> selectedShapes) {
        this.shape = shape;
        this.selectedShapes = selectedShapes;
    }

    @Override
    public void execute() {
        shape.setSelected(false);
        selectedShapes.remove(shape);
    }

    @Override
    public void unexecute() {
        if (!selectedShapes.contains(shape)) {
            shape.setSelected(true);
            selectedShapes.add(shape);
        }
    }

    @Override
    public String toString() {
        return "Deselected Shape: " + shape.toString();
    }
}
