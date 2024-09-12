package mvc;

import java.util.ArrayList;
import geometry.*;
import hexagon.Hexagon;

public class DrawingModel {

	public ArrayList<Shape> shapes = new ArrayList<Shape>();

	public void add(Shape p) {
		shapes.add(p);
	}

	public void remove(Shape p) {
		shapes.remove(p);
	}

	public ArrayList<Shape> getShapes() {
		return shapes;
	}

	public void setShapes(ArrayList<Shape> shapes) {
		this.shapes = shapes;
	}	
}
