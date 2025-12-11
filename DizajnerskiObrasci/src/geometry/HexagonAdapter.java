package geometry;

import java.awt.Color;
import java.awt.Graphics;

import hexagon.Hexagon;

public class HexagonAdapter extends Shape {

	private Hexagon hexagon;
	private Point hexa_center; 
	private int hexa_radius;
	
	private Color edgeColor;
	private Color fillColor;
	
	
	public HexagonAdapter(Point hexa_center, int hexa_radius)
	{
		this.hexa_center = hexa_center;
		this.hexa_radius = hexa_radius;
		this.hexagon = new Hexagon(hexa_center.getX(), hexa_center.getY(), hexa_radius);
	}
	
	
	public HexagonAdapter(Point hexa_center, int hexa_radius, Color edgeColor, Color fillColor) 
	{
		this.edgeColor = edgeColor;
		this.fillColor = fillColor;
		
		this.hexa_center = hexa_center;
		this.hexa_radius = hexa_radius;
		
		this.hexagon = new Hexagon(hexa_center.getX(), hexa_center.getY(), hexa_radius);
		this.hexagon.setBorderColor(edgeColor);
		this.hexagon.setAreaColor(fillColor);
	}
	
	
	public boolean isSelected()
	{
		return hexagon.isSelected();
	}
	
	public void setSelected(boolean selected)
	{
		hexagon.setSelected(selected);
	}


	public Hexagon getHexagon() {
		return hexagon;
	}


	public void setHexagon(Hexagon hexagon) {
		this.hexagon = hexagon;
	}


	public Point getHexa_center() {
		return hexa_center;
	}


	public void setHexa_center(Point hexa_center) {
		this.hexa_center = hexa_center;
	}


	public int getHexa_radius() {
		return hexa_radius;
	}


	public void setHexa_radius(int hexa_radius) {
		this.hexa_radius = hexa_radius;
	}


	public Color getEdgeColor() {
		return edgeColor;
	}


	public void setEdgeColor(Color edgeColor) {
		this.edgeColor = edgeColor;
	    this.hexagon.setBorderColor(edgeColor);
	}


	public Color getFillColor() {
		return fillColor;
	}


	public void setFillColor(Color fillColor) {
		this.fillColor = fillColor;
	    this.hexagon.setAreaColor(fillColor);

	}
	
//naknadno dodate metode
	public void setX(int x) {
	    hexa_center.setX(x);
	    hexagon.setX(x);
	}

	public void setY(int y) {
	    hexa_center.setY(y);
	    hexagon.setY(y);
	}

	public void setR(int r) {
	    hexa_radius = r;
	    hexagon.setR(r);
	}




	@Override
	public void moveTo(int x, int y) {
		// TODO Auto-generated method stub
		hexagon.setX(x);
		hexagon.setY(y);
	}


	@Override
	public void moveBy(int byX, int byY) {
		// TODO Auto-generated method stub
		hexagon.setX(hexagon.getX() + byX);
		hexagon.setY(hexagon.getY() + byY);
	}


	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		if (o instanceof HexagonAdapter) {
			HexagonAdapter shapeToCompare = (HexagonAdapter) o;
			return this.hexa_radius - shapeToCompare.hexa_radius;		
		}
			return 0;
	}


	@Override
	public boolean contains(int x, int y) {
		// TODO Auto-generated method stub
		return hexagon.doesContain(x, y);
	}


	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		hexagon.paint(g);
		
	}
	
	/*
	 * public boolean equals(Object obj) { if (obj instanceof HexagonAdapter) {
	 * HexagonAdapter hex = (HexagonAdapter) obj;
	 * if(hex.getHexa_center().equals(hexa_center) && hex.hexa_radius ==
	 * hexa_radius); } return false; }
	 */
	
	@Override
	public boolean equals(Object obj) {
	    if (obj instanceof HexagonAdapter) {
	        HexagonAdapter hex = (HexagonAdapter) obj;
	        return hex.getHexa_center().equals(this.hexa_center)
	            && hex.getHexa_radius() == this.hexa_radius;
	    }
	    return false;
	}
	
	public String toString()
	{
		return "Hexagon (centerX=" + hexa_center.getX() +
		           ", centerY=" + hexa_center.getY() +
		           ", radius=" + hexa_radius + ")";
	}
}