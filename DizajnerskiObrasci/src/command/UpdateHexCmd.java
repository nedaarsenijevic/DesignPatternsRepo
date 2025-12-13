package command;

import geometry.HexagonAdapter;
import geometry.Point;
import geometry.Shape;

public class UpdateHexCmd extends UpdateShapeCmd {

	public UpdateHexCmd(Shape originalShape, Shape newState) {
		super(originalShape, newState);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected Shape cloneShape(Shape shape) {
		// TODO Auto-generated method stub
		 HexagonAdapter h = (HexagonAdapter) shape;

	        return new HexagonAdapter(
	            new Point(h.getHexa_center().getX(), h.getHexa_center().getY()),
	            h.getHexa_radius(),
	            h.getEdgeColor(),
	            h.getFillColor()
	        );
	}

	@Override
	protected void applyState(Shape target, Shape source) {
		// TODO Auto-generated method stub
		HexagonAdapter t = (HexagonAdapter) target;
        HexagonAdapter s = (HexagonAdapter) source;

        t.getHexa_center().setX(s.getHexa_center().getX());
        t.getHexa_center().setY(s.getHexa_center().getY());

        t.setHexa_radius(s.getHexa_radius());
        t.setEdgeColor(s.getEdgeColor());
        t.setFillColor(s.getFillColor());
	}
	
	@Override
	public String toString() {

	    if (undoMode) {
	        return "Hexagon reverted to previous state:\n" +
	               "FROM: " + newState + "\n" +
	               "TO:   " + oldState;
	    }

	    if (redoMode) {
	        return "Hexagon re-applied to modified state:\n" +
	               "OLD: " + oldState + "\n" +
	               "NEW: " + newState;
	    }

	    return "Modified Hexagon:\n" +
	           "OLD: " + oldState + "\n" +
	           "NEW: " + newState;
	}



	/*
	 * private HexagonAdapter hexagon; private HexagonAdapter newHexa; private
	 * HexagonAdapter tempHexa;
	 * 
	 * 
	 * public UpdateHexCmd(HexagonAdapter hexagon, HexagonAdapter newHexa) {
	 * this.hexagon = hexagon; this.newHexa = newHexa; }
	 * 
	 * @Override public void execute() { tempHexa = new HexagonAdapter( new
	 * Point(hexagon.getHexa_center().getX(), hexagon.getHexa_center().getY()),
	 * hexagon.getHexa_radius(), hexagon.getEdgeColor(), hexagon.getFillColor() );
	 * 
	 * hexagon.getHexa_center().setX(newHexa.getHexa_center().getX());
	 * hexagon.getHexa_center().setY(newHexa.getHexa_center().getY());
	 * hexagon.setR(newHexa.getHexa_radius());
	 * hexagon.setEdgeColor(newHexa.getEdgeColor());
	 * hexagon.setFillColor(newHexa.getFillColor());
	 * 
	 * }
	 * 
	 * @Override public void unexecute() { // TODO Auto-generated method stub
	 * hexagon.getHexa_center().setX(tempHexa.getHexa_center().getX());
	 * hexagon.getHexa_center().setY(tempHexa.getHexa_center().getY());
	 * hexagon.setHexa_radius(tempHexa.getHexa_radius());
	 * hexagon.setEdgeColor(tempHexa.getEdgeColor());
	 * hexagon.setFillColor(tempHexa.getFillColor()); }
	 */
}
