package command;

import geometry.Line;


public class UpdateLineCmd implements Command {

	private Line line;
	private Line newLine;
	private Line tempLine = new Line();
	
	
	public UpdateLineCmd(Line line, Line newLine) {
		this.line = line;
		this.newLine = newLine;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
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
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		line.getStartPoint().setX(tempLine.getStartPoint().getX());
		line.getStartPoint().setY(tempLine.getStartPoint().getY());
		line.getEndPoint().setX(tempLine.getEndPoint().getX());
		line.getEndPoint().setY(tempLine.getEndPoint().getY());
		line.setColor(tempLine.getColor());
		
	}

}
