package command;

import geometry.Line;
import geometry.Point;


public class UpdateLineCmd implements Command {

	private Line line;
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
