package logparser;

import java.awt.Color;
import java.util.ArrayList;

import command.AddShapeCmd;
import command.Command;
import command.DeselectCmd;
import command.MultiRemoveShapeCmd;
import command.RemoveShapeCmd;
import command.SelectCmd;
import geometry.Circle;
import geometry.Donut;
import geometry.HexagonAdapter;
import geometry.Line;
import geometry.Shape;
import geometry.Point;
import geometry.Rectangle;
import command.ZOrderAction;
import command.ZOrderCommands;
import mvc.DrawingModel;

public class CommandFactory {
	
	 private ArrayList<Shape> selectedShapes;

	    public CommandFactory(ArrayList<Shape> selectedShapes) {
	        this.selectedShapes = selectedShapes;
	    }

    public Command create(String block, DrawingModel model) {
    	
    	if (block.startsWith("Selected Shape:")) {
    	    return createSelect(block, model);
    	}

    	if (block.startsWith("Deselected Shape:")) {
    	    return createDeselect(block, model);
    	}
    	
    	if (block.startsWith("Z-Order:")) {
    	    return createZOrder(block, model);
    	}

        if (block.startsWith("Added Shape: Point")) {
            return createAddPoint(block, model);
        }

        if (block.startsWith("Added Shape: Line")) {
            return createAddLine(block, model);
        }

        if (block.startsWith("Added Shape: Rectangle")) {
            return createAddRectangle(block, model);
        }

        if (block.startsWith("Added Shape: Circle")) {
            return createAddCircle(block, model);
        }

        if (block.startsWith("Added Shape: Donut")) {
            return createAddDonut(block, model);
        }

        if (block.startsWith("Added Shape: Hexagon")) {
            return createAddHexagon(block, model);
        }
        
        if (block.startsWith("Deleted Shape:")) {
            return createDelete(block, model);
        }
        
        if (block.startsWith("Deleted Multiple Shapes:")) {
            return createMultiDelete(block, model);
        }


        return null;
    }

    /* ================= POINT ================= */

    private Command createAddPoint(String block, DrawingModel model) {
        // Point (x=10, y=20)

        String params = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = params.split(",");

        int x = Integer.parseInt(parts[0].split("=")[1].trim());
        int y = Integer.parseInt(parts[1].split("=")[1].trim());

        Point p = new Point(x, y, Color.BLACK);
        return new AddShapeCmd(p, model);
    }

    /* ================= LINE ================= */

    private Command createAddLine(String block, DrawingModel model) {
        // Line (Start: x=10, y=20 | End: x=100, y=120)

        String inside = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = inside.split("\\|");

        String[] start = parts[0].split(",");
        String[] end = parts[1].split(",");

        int x1 = Integer.parseInt(start[0].split("=")[1].trim());
        int y1 = Integer.parseInt(start[1].split("=")[1].trim());
        int x2 = Integer.parseInt(end[0].split("=")[1].trim());
        int y2 = Integer.parseInt(end[1].split("=")[1].trim());

        Line line = new Line(
                new Point(x1, y1),
                new Point(x2, y2),
                Color.BLACK
        );

        return new AddShapeCmd(line, model);
    }

    /* ================= RECTANGLE ================= */

    private Command createAddRectangle(String block, DrawingModel model) {
        // Rectangle (x=121, y=83, width=100, height=100)

        String params = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = params.split(",");

        int x = Integer.parseInt(parts[0].split("=")[1].trim());
        int y = Integer.parseInt(parts[1].split("=")[1].trim());
        int width = Integer.parseInt(parts[2].split("=")[1].trim());
        int height = Integer.parseInt(parts[3].split("=")[1].trim());

        Rectangle rect = new Rectangle(
                new Point(x, y),
                width,
                height,
                Color.BLACK,
                Color.WHITE
        );

        return new AddShapeCmd(rect, model);
    }

    /* ================= CIRCLE ================= */

    private Command createAddCircle(String block, DrawingModel model) {
        // Circle (centerX=100, centerY=100, radius=40)

        String params = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = params.split(",");

        int x = Integer.parseInt(parts[0].split("=")[1].trim());
        int y = Integer.parseInt(parts[1].split("=")[1].trim());
        int r = Integer.parseInt(parts[2].split("=")[1].trim());

        Circle c = new Circle(
                new Point(x, y),
                r,
                Color.BLACK,
                Color.WHITE
        );

        return new AddShapeCmd(c, model);
    }

    /* ================= DONUT ================= */

    private Command createAddDonut(String block, DrawingModel model) {
        // Donut (centerX=100, centerY=100, outerRadius=50, innerRadius=25)

        String params = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = params.split(",");

        int x = Integer.parseInt(parts[0].split("=")[1].trim());
        int y = Integer.parseInt(parts[1].split("=")[1].trim());
        int outer = Integer.parseInt(parts[2].split("=")[1].trim());
        int inner = Integer.parseInt(parts[3].split("=")[1].trim());

        Donut d = new Donut(
                new Point(x, y),
                outer,
                inner,
                Color.BLACK,
                Color.WHITE
        );

        return new AddShapeCmd(d, model);
    }

    /* ================= HEXAGON ================= */

    private Command createAddHexagon(String block, DrawingModel model) {
        // Hexagon (centerX=175, centerY=223, radius=40)

        String params = block.substring(block.indexOf("(") + 1, block.indexOf(")"));
        String[] parts = params.split(",");

        int x = Integer.parseInt(parts[0].split("=")[1].trim());
        int y = Integer.parseInt(parts[1].split("=")[1].trim());
        int r = Integer.parseInt(parts[2].split("=")[1].trim());

        Point center = new Point(x, y);
        HexagonAdapter h = new HexagonAdapter(
            center,
            r,
            Color.BLACK,
            Color.WHITE
        );


        return new AddShapeCmd(h, model);
    }
    
    private Command createSelect(String block, DrawingModel model) {

        String shapeText = block.substring("Selected Shape: ".length()).trim();
        System.out.println("CREATE SELECT CMD: " + block);

        for (Shape s : model.getShapes()) {
            if (s.toString().equals(shapeText)) {
            	return new SelectCmd(s, selectedShapes);
            }
        }
        return null;
    }

    private Command createDeselect(String block, DrawingModel model) {

        String shapeText = block.substring("Deselected Shape: ".length()).trim();
        System.out.println("CREATE DESELECT CMD: " + block);

        for (Shape s : model.getShapes()) {
            if (s.toString().equals(shapeText)) {
            	return new DeselectCmd(s, selectedShapes);
            }
        }
        return null;
    }
    
    private Command createDelete(String block, DrawingModel model) {

        String shapeText = block.substring("Deleted Shape: ".length()).trim();

        for (Shape s : model.getShapes()) {
            if (s.toString().equals(shapeText)) {
                return new RemoveShapeCmd(s, model);
            }
        }

        return null;
    }
    
    private Command createZOrder(String block, DrawingModel model) {
        // Z-Order: TO_FRONT
        String actionText = block.substring("Z-Order:".length()).trim();
        ZOrderAction action = ZOrderAction.valueOf(actionText);

        if (selectedShapes.isEmpty()) return null;

        // Z-order radi nad jednim selektovanim oblikom
        Shape s = selectedShapes.get(selectedShapes.size() - 1);

        return new ZOrderCommands(model, s, action);
    }
    
    private Command createMultiDelete(String block, DrawingModel model) {
        // block sadrži:
        // Deleted Multiple Shapes: N
        // 1) Shape...
        // 2) Shape...

        String[] lines = block.split("\\R");
        ArrayList<Shape> shapesToDelete = new ArrayList<>();

        for (int i = 1; i < lines.length; i++) {
            String shapeText = lines[i].substring(lines[i].indexOf(")") + 1).trim();

            for (Shape s : model.getShapes()) {
                if (s.toString().equals(shapeText)) {
                    shapesToDelete.add(s);
                    break;
                }
            }
        }

        if (shapesToDelete.isEmpty()) return null;
        return new MultiRemoveShapeCmd(shapesToDelete, model);
    }



}
    
    


