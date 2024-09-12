package command;

import geometry.HexagonAdapter;
import geometry.Point;

public class UpdateHexCmd implements Command{

	private HexagonAdapter hexagon;
	private HexagonAdapter newHexa;
	private HexagonAdapter tempHexa;
	
	
	public UpdateHexCmd(HexagonAdapter hexagon, HexagonAdapter newHexa) {
		this.hexagon = hexagon;
		this.newHexa = newHexa;
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		tempHexa = new HexagonAdapter(
		new Point(hexagon.getHexa_center().getX(), hexagon.getHexa_center().getY()),
		hexagon.getHexa_radius(),
		hexagon.getEdgeColor(),
		hexagon.getFillColor()
	);
		
		hexagon.getHexa_center().setX(newHexa.getHexa_center().getX());
		hexagon.getHexa_center().setY(newHexa.getHexa_center().getY());
		hexagon.setHexa_radius(newHexa.getHexa_radius());
		hexagon.setEdgeColor(newHexa.getEdgeColor());
		hexagon.setFillColor(newHexa.getFillColor());
		
	}

	@Override
	public void unexecute() {
		// TODO Auto-generated method stub
		hexagon.getHexa_center().setX(tempHexa.getHexa_center().getX());
		hexagon.getHexa_center().setY(tempHexa.getHexa_center().getY());
		hexagon.setHexa_radius(tempHexa.getHexa_radius());
		hexagon.setEdgeColor(tempHexa.getEdgeColor());
		hexagon.setFillColor(tempHexa.getFillColor());
	}

}
