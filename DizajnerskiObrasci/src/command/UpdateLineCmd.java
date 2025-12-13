package command;

import geometry.Line;
import geometry.Point;
import geometry.Shape;


public class UpdateLineCmd extends UpdateShapeCmd  {

	public UpdateLineCmd(Shape originalShape, Shape newState) {
		super(originalShape, newState);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected Shape cloneShape(Shape shape) {
		// TODO Auto-generated method stub
		Line l = (Line) shape;

        return new Line(
            new Point(l.getStartPoint().getX(), l.getStartPoint().getY()),
            new Point(l.getEndPoint().getX(), l.getEndPoint().getY()),
            l.getColor()
        );
	}

	/*
	 * @Override protected void applyState(Shape target, Shape source) { // TODO
	 * Auto-generated method stub Line t = (Line) target; Line s = (Line) source;
	 * 
	 * t.getStartPoint().setX(s.getStartPoint().getX());
	 * t.getStartPoint().setY(s.getStartPoint().getY());
	 * 
	 * t.getEndPoint().setX(s.getEndPoint().getX());
	 * t.getEndPoint().setY(s.getEndPoint().getY());
	 * 
	 * t.setColor(s.getColor());
	 * 
	 * }
	 */
	@Override
	protected void applyState(Shape target, Shape source) {
	    Line t = (Line) target;
	    Line s = (Line) source;

	    t.setStartPoint(new Point(
	        s.getStartPoint().getX(),
	        s.getStartPoint().getY()
	    ));

	    t.setEndPoint(new Point(
	        s.getEndPoint().getX(),
	        s.getEndPoint().getY()
	    ));

	    t.setColor(s.getColor());
	}

	
	@Override
	public String toString() {

	    if (undoMode) {
	        return "Line reverted to previous state:\n" +
	               "FROM: " + newState + "\n" +
	               "TO:   " + oldState;
	    }

	    if (redoMode) {
	        return "Line re-applied to modified state:\n" +
	               "OLD: " + oldState + "\n" +
	               "NEW: " + newState;
	    }

	    return "Modified Line:\n" +
	           "OLD: " + oldState + "\n" +
	           "NEW: " + newState;
	}



	
}

	/*private Line line;
	private Line newLine;
	private Line tempLine = new Line();
	
	
	public UpdateLineCmd(Line line, Line newLine) {
		this.line = line;
		this.newLine = newLine;
		this.tempLine = new Line(new Point(), new Point());
	}

	@Override
	public void execute() {
//		tempLine.getStartPoint().setX(line.getStartPoint().getX());
//		tempLine.getStartPoint().setY(line.getStartPoint().getY());
//		
//		tempLine.getEndPoint().setX(line.getEndPoint().getX());
//		tempLine.getEndPoint().setY(line.getEndPoint().getY());
//		
//		tempLine.setColor(line.getColor());
//		
//		line.getStartPoint().setX(newLine.getStartPoint().getX());
//		line.getStartPoint().setY(newLine.getStartPoint().getY());
//		line.getEndPoint().setX(newLine.getEndPoint().getX());
//		line.getEndPoint().setY(newLine.getEndPoint().getY());
//		line.setColor(newLine.getColor());
		if ( line.getStartPoint() != null && line.getEndPoint() != null &&
			 newLine.getStartPoint() != null && newLine.getEndPoint() != null) {
		tempLine.getStartPoint().setX(line.getStartPoint().getX());
		tempLine.getStartPoint().setY(line.getStartPoint().getY());
		tempLine.getEndPoint().setX(line.getEndPoint().getX());
		tempLine.getEndPoint().setY(line.getEndPoint().getY());
		tempLine.setColor(line.getColor());
		
		line.getStartPoint().setX(newLine.getStartPoint().getX());
		line.getStartPoint().setY(newLine.getStartPoint().getY());
		line.getEndPoint().setX(newLine.getEndPoint().getX());
		line.getEndPoint().setY(newLine.getEndPoint().getY());
		line.setColor(newLine.getColor());
		} else {
		throw new IllegalStateException("Start or End points are not properly initialized."); }
	}

	@Override
	public void unexecute() {
		if (tempLine.getStartPoint() != null && tempLine.getEndPoint() != null) {
		line.getStartPoint().setX(tempLine.getStartPoint().getX());
		line.getStartPoint().setY(tempLine.getStartPoint().getY());
		line.getEndPoint().setX(tempLine.getEndPoint().getX());
		line.getEndPoint().setY(tempLine.getEndPoint().getY());
		line.setColor(tempLine.getColor());
	} else {
		throw new IllegalStateException("Temporary Line points are not properly initialized.");
	}
	}

}
*/